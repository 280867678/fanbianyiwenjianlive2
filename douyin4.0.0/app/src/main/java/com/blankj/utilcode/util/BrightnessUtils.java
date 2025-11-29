package com.blankj.utilcode.util;

import android.content.ContentResolver;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;

/* renamed from: com.blankj.utilcode.util.f */
/* loaded from: classes.dex */
public final class BrightnessUtils {
    private BrightnessUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m29504a() {
        try {
            return Settings.System.getInt(C1973bg.m29992a().getContentResolver(), "screen_brightness_mode") == 1;
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m29500a(boolean z) {
        return Settings.System.putInt(C1973bg.m29992a().getContentResolver(), "screen_brightness_mode", z ? 1 : 0);
    }

    /* renamed from: b */
    public static int m29499b() {
        try {
            return Settings.System.getInt(C1973bg.m29992a().getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static boolean m29503a(@IntRange(from = 0, m43838to = 255) int i) {
        ContentResolver contentResolver = C1973bg.m29992a().getContentResolver();
        boolean putInt = Settings.System.putInt(contentResolver, "screen_brightness", i);
        contentResolver.notifyChange(Settings.System.getUriFor("screen_brightness"), null);
        return putInt;
    }

    /* renamed from: a */
    public static void m29501a(@NonNull Window window, @IntRange(from = 0, m43838to = 255) int i) {
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = i / 255.0f;
            window.setAttributes(attributes);
            return;
        }
        throw new NullPointerException("Argument 'window' of type Window (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static int m29502a(Window window) {
        float f = window.getAttributes().screenBrightness;
        return f < 0.0f ? m29499b() : (int) (f * 255.0f);
    }
}
