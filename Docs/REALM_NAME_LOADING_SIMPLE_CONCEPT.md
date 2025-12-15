# REALM_NAME_LOADING_SIMPLE_CONCEPT.md

## Purpose

This file introduces a **simple method** to load the `realmName` for Keycloak **Admin Events**, while also explaining **why `realmId` must remain the primary identifier** for all filtering, indexing, and backend logic.

---

## Why Admin Events Don’t Include realmName

Keycloak does **not** automatically include `realmName` for Admin Events because:

1. Admin events come from REST calls (e.g., `/admin/realms/{realmId}/users`)
2. Only the **realmId** is in the URL
3. Loading the **realmName** requires a database lookup
4. Keycloak avoids this for performance

---

## Concept: Manually Loading Realm Name

### Our event listener loads the realm name using the `KeycloakSession` stored in the factory:

```kotlin
private fun loadRealmNameFromSession(realmId: String?): String? {
    if (realmId == null) return null
    val session = currentSession ?: return null   // no session → no lookup

    return try {
        val model = session.realms().getRealm(realmId)
        model?.name ?: realmId    // fallback if realm is missing
    } catch (e: Exception) {
        realmId                   // fallback on errors
    }
}
```

**What this does:**

* Looks up the RealmModel when needed (admin events only)
* Returns the actual `realmName`
* Falls back to `realmId` for safety
* Avoids disrupting Keycloak’s performance model

---

## Why Developers MUST Continue Using realmId

Even if realmName is loaded, **realmId remains the correct identifier**.

### 1. realmId is Always Present

Admin events sometimes have no realmName. realmId is guaranteed.

### 2. realmId Never Changes

realmName can be renamed. realmId is permanent.

### 3. Keycloak Internally Filters by realmId

Keycloak’s own APIs use realmId.

### 4. realmId Is Indexed and Fast

Filtering by realmName can be slower.

---

## Best Practice

* **Use realmId for filtering, indexing, analytics, and backend logic**
* **Use realmName only for user-friendly display** (UI, logs, dashboards)

Example:

```javascript
// Correct
query.events({ realmId: "my-realm" });

// For UI
displayName = event.realmName || event.realmId;
```

---

