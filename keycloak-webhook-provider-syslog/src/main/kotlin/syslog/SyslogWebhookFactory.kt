package com.vymalo.keycloak.webhook.syslog

import com.vymalo.keycloak.webhook.AbstractWebhookEventListenerFactory


open class SyslogWebhookFactory : AbstractWebhookEventListenerFactory(SyslogWebhookHandler())