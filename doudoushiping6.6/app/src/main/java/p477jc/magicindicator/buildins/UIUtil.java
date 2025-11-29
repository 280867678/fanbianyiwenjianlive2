package p477jc.magicindicator.buildins;

import android.content.Context;

/* renamed from: jc.magicindicator.buildins.UIUtil */
/* loaded from: classes.dex */
public final class UIUtil {
    public static int dip2px(Context context, double d) {
        double d2 = context.getResources().getDisplayMetrics().density;
        Double.isNaN(d2);
        return (int) ((d * d2) + 0.5d);
    }

    public static int getScreenWidth(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }
}
