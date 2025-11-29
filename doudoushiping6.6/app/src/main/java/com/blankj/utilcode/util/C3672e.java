package com.blankj.utilcode.util;

import android.content.ContentResolver;
import android.provider.Settings;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0250x;
import android.view.Window;
import android.view.WindowManager;

/* renamed from: com.blankj.utilcode.util.e */
/* loaded from: classes2.dex */
public final class C3672e {
    private C3672e() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m58671a() {
        try {
            return Settings.System.getInt(Utils.m59791a().getContentResolver(), "screen_brightness_mode") == 1;
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m58667a(boolean z) {
        return Settings.System.putInt(Utils.m59791a().getContentResolver(), "screen_brightness_mode", z ? 1 : 0);
    }

    /* renamed from: b */
    public static int m58666b() {
        try {
            return Settings.System.getInt(Utils.m59791a().getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static boolean m58670a(@AbstractC0250x(m72204a = 0, m72203b = 255) int i) {
        ContentResolver contentResolver = Utils.m59791a().getContentResolver();
        boolean putInt = Settings.System.putInt(contentResolver, "screen_brightness", i);
        contentResolver.notifyChange(Settings.System.getUriFor("screen_brightness"), null);
        return putInt;
    }

    /* renamed from: a */
    public static void m58668a(@AbstractC0208af Window window, @AbstractC0250x(m72204a = 0, m72203b = 255) int i) {
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = i / 255.0f;
            window.setAttributes(attributes);
            return;
        }
        throw new NullPointerException("Argument 'window' of type Window (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static int m58669a(Window window) {
        float f = window.getAttributes().screenBrightness;
        return f < 0.0f ? m58666b() : (int) (f * 255.0f);
    }
}
