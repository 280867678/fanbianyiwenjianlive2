package e.t.a.i;

import android.view.View;
import android.widget.FrameLayout;
import e.b.a.b.n;

/* compiled from: ReSizeUtils.java */
/* loaded from: classes2.dex */
public class t {
    public static void a(View view, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = n.c();
        layoutParams.height = a();
        layoutParams.topMargin = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void a(View view) {
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    public static int a() {
        return (int) ((n.c() * 2) / 3.0f);
    }
}
