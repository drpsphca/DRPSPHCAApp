package com.drpsphca.app.util

import android.content.Context
import android.content.Intent
import android.net.Uri

fun requestReview(context: Context) {
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("appmarket://details?id=${context.packageName}"))
        context.startActivity(intent)
    } catch (e: Exception) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://appgallery.huawei.com/app/C${context.packageName}"))
        context.startActivity(intent)
    }
}
