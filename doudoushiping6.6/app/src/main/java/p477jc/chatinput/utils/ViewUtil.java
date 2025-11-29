package p477jc.chatinput.utils;

import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;

/* renamed from: jc.chatinput.utils.ViewUtil */
/* loaded from: classes.dex */
public final class ViewUtil {
    public static float pxToDp(float f) {
        return f / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static int dpToPx(int i) {
        return Math.round(i * Resources.getSystem().getDisplayMetrics().density);
    }

    public static View formatViewWeight(View view, float f) {
        if (view != null) {
            view.setLayoutParams(new LinearLayout.LayoutParams(0, -1, f));
        }
        return view;
    }
}
