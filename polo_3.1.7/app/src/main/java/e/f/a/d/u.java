package e.f.a.d;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: LayoutParamsUtil.java */
/* loaded from: classes.dex */
public class u {
    public static void a(View view, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = (i2 * i4) / i3;
    }
}
