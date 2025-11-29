package p067e.slzhibo.library.utils;

import android.view.View;
import android.widget.FrameLayout;
import p067e.blankj.utilcode.util.ScreenUtils;

/* renamed from: e.t.a.i.t */
/* loaded from: classes2.dex */
public class ReSizeUtils {
    /* renamed from: a */
    public static void m1130a(View view, int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = ScreenUtils.m10230c();
        layoutParams.height = m1132a();
        layoutParams.topMargin = i;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public static void m1131a(View view) {
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: a */
    public static int m1132a() {
        return (int) ((ScreenUtils.m10230c() * 2) / 3.0f);
    }
}
