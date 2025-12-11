package com.vymalo.keycloak.webhook.amqp

import com.vymalo.keycloak.webhook.AbstractWebhookEventListenerFactory


open class AmqpWebhookFactory : AbstractWebhookEventListenerFactory(AmqpWebhookHandler())