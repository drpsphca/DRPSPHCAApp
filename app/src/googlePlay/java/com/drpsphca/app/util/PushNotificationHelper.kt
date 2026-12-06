package com.drpsphca.app.util

import android.content.Context
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.messaging.FirebaseMessaging

object PushNotificationHelper {
    fun ensureInitialized(context: Context) {
        try {
            if (FirebaseApp.getApps(context).isEmpty()) {
                val options = FirebaseOptions.Builder()
                    .setProjectId("device-streaming-bafa1723")
                    .setApplicationId("1:210376071919:android:1cf1a5c506cd78d6a8191a")
                    .setApiKey("AIzaSyAFe5bXbQMeDVnNqnUjS6h1dyaAvedc0Bk")
                    .setStorageBucket("device-streaming-bafa1723.firebasestorage.app")
                    .build()
                FirebaseApp.initializeApp(context, options)
            }
        } catch (e: Exception) {
            Log.e("PushNotificationHelper", "Failed to initialize FirebaseApp", e)
        }
    }

    fun subscribeToTopic(context: Context, topic: String) {
        ensureInitialized(context)
        try {
            FirebaseMessaging.getInstance().subscribeToTopic(topic)
        } catch (e: Exception) {
            Log.e("PushNotificationHelper", "Error subscribing to topic $topic", e)
        }
    }

    fun unsubscribeFromTopic(context: Context, topic: String) {
        ensureInitialized(context)
        try {
            FirebaseMessaging.getInstance().unsubscribeFromTopic(topic)
        } catch (e: Exception) {
            Log.e("PushNotificationHelper", "Error unsubscribing from topic $topic", e)
        }
    }

    fun subscribeToTopics(context: Context, topics: List<String>) {
        topics.forEach { subscribeToTopic(context, it) }
    }

    fun unsubscribeFromTopics(context: Context, topics: List<String>) {
        topics.forEach { unsubscribeFromTopic(context, it) }
    }
}
