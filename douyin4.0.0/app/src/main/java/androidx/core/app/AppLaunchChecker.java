package androidx.core.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.core.content.IntentCompat;

/* renamed from: androidx.core.app.g */
/* loaded from: classes.dex */
public class AppLaunchChecker {

    /* renamed from: a */
    private static final String f4482a = "android.support.AppLaunchChecker";

    /* renamed from: b */
    private static final String f4483b = "startedFromLauncher";

    /* renamed from: a */
    public static boolean m39945a(@NonNull Context context) {
        return context.getSharedPreferences(f4482a, 0).getBoolean(f4483b, false);
    }

    /* renamed from: a */
    public static void m39946a(@NonNull Activity activity) {
        Intent intent;
        SharedPreferences sharedPreferences = activity.getSharedPreferences(f4482a, 0);
        if (sharedPreferences.getBoolean(f4483b, false) || (intent = activity.getIntent()) == null || !"android.intent.action.MAIN".equals(intent.getAction())) {
            return;
        }
        if (intent.hasCategory("android.intent.category.LAUNCHER") || intent.hasCategory(IntentCompat.f4660c)) {
            sharedPreferences.edit().putBoolean(f4483b, true).apply();
        }
    }
}
