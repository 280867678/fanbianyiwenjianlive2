package defpackage;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.view.WindowManager;

/* renamed from: q8  reason: default package */
/* loaded from: classes.dex */
public class q8 {
    private static Context a;

    public static float a(Activity activity) {
        float f = activity.getWindow().getAttributes().screenBrightness;
        return f <= -1.0f ? a() / 255.0f : f;
    }

    public static int a() {
        try {
            return Settings.System.getInt(a.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static void a(Activity activity, float f) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.screenBrightness = f;
        activity.getWindow().setAttributes(attributes);
    }

    public static void a(Context context) {
        a = context;
    }
}
