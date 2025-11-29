package androidx.core.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.core.content.d;

/* compiled from: AppLaunchChecker.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final String f749a = "android.support.AppLaunchChecker";

    /* renamed from: b  reason: collision with root package name */
    private static final String f750b = "startedFromLauncher";

    public static boolean a(@NonNull Context context) {
        return context.getSharedPreferences(f749a, 0).getBoolean(f750b, false);
    }

    public static void a(@NonNull Activity activity) {
        Intent intent;
        SharedPreferences sharedPreferences = activity.getSharedPreferences(f749a, 0);
        if (sharedPreferences.getBoolean(f750b, false) || (intent = activity.getIntent()) == null || !"android.intent.action.MAIN".equals(intent.getAction())) {
            return;
        }
        if (intent.hasCategory("android.intent.category.LAUNCHER") || intent.hasCategory(d.f835c)) {
            sharedPreferences.edit().putBoolean(f750b, true).apply();
        }
    }
}
