package p067e.p103c.p104a.p113k;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.LayoutParamsUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;

/* renamed from: e.c.a.k.l */
/* loaded from: classes.dex */
public class CustomLayoutParamsUtil {
    /* renamed from: a */
    public static void m9473a(Context context, ImageView imageView) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((ScreenUtil.m9202b(context) - (DpUtil.m9101a(context, 12) * 2)) * 9) / 16;
        imageView.setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    public static void m9472b(Context context, ImageView imageView) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((ScreenUtil.m9202b(context) - (DpUtil.m9101a(context, 10) * 3)) / 2) * 10) / 16;
        imageView.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    public static void m9471c(Context context, ImageView imageView) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((ScreenUtil.m9202b(context) - (DpUtil.m9101a(context, 8) * 3)) / 3) * 4) / 3;
        imageView.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public static void m9474a(Context context, View view) {
        LayoutParamsUtil.m9077a(view, ScreenUtil.m9202b(context), 800, 451);
    }
}
