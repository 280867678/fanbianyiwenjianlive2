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
    private static final String f3125a = "android.support.AppLaunchChecker";

    /* renamed from: b */
    private static final String f3126b = "startedFromLauncher";

    /* renamed from: a */
    public static boolean m36144a(@NonNull Context context) {
        return context.getSharedPreferences(f3125a, 0).getBoolean(f3126b, false);
    }

    /* renamed from: a */
    public static void m36145a(@NonNull Activity activity) {
        Intent intent;
        SharedPreferences sharedPreferences = activity.getSharedPreferences(f3125a, 0);
        if (sharedPreferences.getBoolean(f3126b, false) || (intent = activity.getIntent()) == null || !"android.intent.action.MAIN".equals(intent.getAction())) {
            return;
        }
        if (intent.hasCategory("android.intent.category.LAUNCHER") || intent.hasCategory(IntentCompat.f3303c)) {
            sharedPreferences.edit().putBoolean(f3126b, true).apply();
        }
    }
}
