package app.grapheneos.apps.util

import android.content.ComponentName
import android.content.Intent
import android.os.Build
import android.os.Parcelable
import app.grapheneos.apps.core.appContext

inline fun <reified T : Parcelable> getParcelableExtra(intent: Intent, name: String): T? {
    return if (Build.VERSION.SDK_INT >= 34) {
        intent.getParcelableExtra(name, T::class.java)
    } else {
        @Suppress("DEPRECATION")
        intent.getParcelableExtra(name) as T?
    }
}

inline fun <reified T> intent() = Intent(appContext, T::class.java)

inline fun <reified T> componentName() = ComponentName(appContext, T::class.java)

