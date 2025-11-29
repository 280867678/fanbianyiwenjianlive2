package p477jc.imui.utils;

import android.content.Context;
import android.util.TypedValue;

/* renamed from: jc.imui.utils.DisplayUtil */
/* loaded from: classes.dex */
public class DisplayUtil {
    public static int dp2px(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
