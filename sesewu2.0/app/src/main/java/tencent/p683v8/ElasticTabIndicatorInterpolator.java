package tencent.p683v8;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import tencent.p682v7.AnimationUtils;

/* renamed from: tencent.v8.a */
/* loaded from: classes.dex */
public class ElasticTabIndicatorInterpolator extends TabIndicatorInterpolator {
    /* renamed from: c */
    public static float m2293c(float f) {
        return (float) (1.0d - Math.cos((f * 3.141592653589793d) / 2.0d));
    }

    @Override // tencent.p683v8.TabIndicatorInterpolator
    /* renamed from: b */
    public void mo2291b(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        float f2;
        float f3;
        RectF a = TabIndicatorInterpolator.m2292a(tabLayout, view);
        RectF a2 = TabIndicatorInterpolator.m2292a(tabLayout, view2);
        if (a.left < a2.left) {
            f3 = m2293c(f);
            f2 = (float) Math.sin((f * 3.141592653589793d) / 2.0d);
        } else {
            f3 = (float) Math.sin((f * 3.141592653589793d) / 2.0d);
            f2 = m2293c(f);
        }
        drawable.setBounds(AnimationUtils.m2381c((int) a.left, (int) a2.left, f3), drawable.getBounds().top, AnimationUtils.m2381c((int) a.right, (int) a2.right, f2), drawable.getBounds().bottom);
    }
}
