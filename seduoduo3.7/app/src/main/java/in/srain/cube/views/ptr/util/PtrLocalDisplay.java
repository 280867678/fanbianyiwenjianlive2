package in.srain.cube.views.ptr.util;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* loaded from: classes2.dex */
public class PtrLocalDisplay {

    /* renamed from: a */
    public static int f35503a;

    /* renamed from: b */
    public static int f35504b;

    /* renamed from: c */
    public static float f35505c;

    /* renamed from: d */
    public static int f35506d;

    /* renamed from: e */
    public static int f35507e;

    /* renamed from: a */
    public static void m5759a(Context context) {
        if (context != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f35503a = displayMetrics.widthPixels;
            f35504b = displayMetrics.heightPixels;
            float f = displayMetrics.density;
            f35505c = f;
            f35506d = (int) (f35503a / f);
            f35507e = (int) (f35504b / f);
        }
    }

    /* renamed from: a */
    public static int m5760a(float f) {
        return (int) ((f * f35505c) + 0.5f);
    }
}
