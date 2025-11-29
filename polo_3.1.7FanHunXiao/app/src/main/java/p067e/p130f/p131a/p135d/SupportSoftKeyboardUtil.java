package p067e.p130f.p131a.p135d;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;

/* renamed from: e.f.a.d.i0 */
/* loaded from: classes.dex */
public class SupportSoftKeyboardUtil {

    /* renamed from: a */
    public static final String f13201a = "i0";

    @TargetApi(17)
    /* renamed from: a */
    public static int m9129a(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics2);
        int i2 = displayMetrics2.heightPixels;
        if (i2 > i) {
            return i2 - i;
        }
        return 0;
    }

    /* renamed from: b */
    public static int m9128b(Activity activity) {
        int a = m9130a(activity);
        if (a > 0) {
            activity.getSharedPreferences("name_pref_soft_keyboard", 0).edit().putInt("key_pref_soft_keyboard_height", a).apply();
        }
        return a == 0 ? activity.getSharedPreferences("name_pref_soft_keyboard", 0).getInt("key_pref_soft_keyboard_height", DensityUtil.m9113a(activity, 300.0f)) : a;
    }

    /* renamed from: c */
    public static boolean m9127c(Activity activity) {
        return m9130a(activity) != 0;
    }

    /* renamed from: a */
    public static int m9130a(Activity activity) {
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int height = activity.getWindow().getDecorView().getRootView().getHeight() - rect.bottom;
        if (Build.VERSION.SDK_INT >= 21) {
            height -= m9129a((Context) activity);
        }
        if (height < 0) {
            Log.e(f13201a, "excuse me，键盘高度小于0？");
        }
        return height;
    }
}
