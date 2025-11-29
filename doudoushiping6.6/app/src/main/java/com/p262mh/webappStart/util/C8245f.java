package com.p262mh.webappStart.util;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.view.WindowManager;

/* renamed from: com.mh.webappStart.util.f */
/* loaded from: classes3.dex */
public class C8245f {

    /* renamed from: a */
    private static Context f26491a;

    /* renamed from: a */
    public static void m43353a(Context context) {
        f26491a = context;
    }

    /* renamed from: a */
    public static int m43356a() {
        try {
            return Settings.System.getInt(f26491a.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static void m43354a(Activity activity, float f) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.screenBrightness = f;
        activity.getWindow().setAttributes(attributes);
    }

    /* renamed from: a */
    public static float m43355a(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        if (attributes.screenBrightness <= -1.0f) {
            return m43356a() / 255.0f;
        }
        return attributes.screenBrightness;
    }
}
