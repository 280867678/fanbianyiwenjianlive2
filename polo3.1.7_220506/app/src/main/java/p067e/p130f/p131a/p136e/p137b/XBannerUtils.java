package p067e.p130f.p131a.p136e.p137b;

import android.content.Context;
import android.util.TypedValue;

/* renamed from: e.f.a.e.b.e */
/* loaded from: classes.dex */
public class XBannerUtils {
    /* renamed from: a */
    public static int m9061a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public static int m9060b(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    public static int m9062a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }
}
