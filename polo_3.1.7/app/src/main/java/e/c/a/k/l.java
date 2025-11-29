package e.c.a.k;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import e.f.a.d.e0;
import e.f.a.d.n;
import e.f.a.d.u;

/* compiled from: CustomLayoutParamsUtil.java */
/* loaded from: classes.dex */
public class l {
    public static void a(Context context, ImageView imageView) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((e0.b(context) - (n.a(context, 12) * 2)) * 9) / 16;
        imageView.setLayoutParams(layoutParams);
    }

    public static void b(Context context, ImageView imageView) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((e0.b(context) - (n.a(context, 10) * 3)) / 2) * 10) / 16;
        imageView.setLayoutParams(layoutParams);
    }

    public static void c(Context context, ImageView imageView) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((e0.b(context) - (n.a(context, 8) * 3)) / 3) * 4) / 3;
        imageView.setLayoutParams(layoutParams);
    }

    public static void a(Context context, View view) {
        u.a(view, e0.b(context), 800, 451);
    }
}
