package e.f.a.e.b;

import android.content.Context;
import android.util.TypedValue;

/* compiled from: XBannerUtils.java */
/* loaded from: classes.dex */
public class e {
    public static int a(Context context, float f2) {
        return (int) TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    public static int b(Context context, float f2) {
        return (int) TypedValue.applyDimension(2, f2, context.getResources().getDisplayMetrics());
    }

    public static int a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }
}
