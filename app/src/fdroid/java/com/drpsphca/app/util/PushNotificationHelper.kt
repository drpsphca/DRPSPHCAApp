package com.drpsphca.app.util

import android.content.Context

object PushNotificationHelper {
    fun ensureInitialized(context: Context) {
        // No-op for F-Droid (no proprietary push SDKs)
    }

    fun subscribeToTopic(context: Context, topic: String) {
        // No-op for F-Droid
    }

    fun unsubscribeFromTopic(context: Context, topic: String) {
        // No-op for F-Droid
    }

    fun subscribeToTopics(context: Context, topics: List<String>) {
        // No-op for F-Droid
    }

    fun unsubscribeFromTopics(context: Context, topics: List<String>) {
        // No-op for F-Droid
    }
}
