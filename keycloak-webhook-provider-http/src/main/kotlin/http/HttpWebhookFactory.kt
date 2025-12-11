package com.vymalo.keycloak.webhook.http

import com.vymalo.keycloak.webhook.AbstractWebhookEventListenerFactory


open class HttpWebhookFactory : AbstractWebhookEventListenerFactory(HttpWebhookHandler())
