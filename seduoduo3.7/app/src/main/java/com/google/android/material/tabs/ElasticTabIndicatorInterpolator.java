package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.animation.AnimationUtils;

/* loaded from: classes.dex */
public class ElasticTabIndicatorInterpolator extends TabIndicatorInterpolator {
    /* renamed from: a */
    public static float m19831a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (float) (1.0d - Math.cos((f * 3.141592653589793d) / 2.0d));
    }

    /* renamed from: b */
    public static float m19830b(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (float) Math.sin((f * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.TabIndicatorInterpolator
    /* renamed from: a */
    public void mo19826a(TabLayout tabLayout, View view, View view2, float f, @NonNull Drawable drawable) {
        float f2;
        float f3;
        RectF a = TabIndicatorInterpolator.m19828a(tabLayout, view);
        RectF a2 = TabIndicatorInterpolator.m19828a(tabLayout, view2);
        if (a.left < a2.left) {
            f3 = m19831a(f);
            f2 = m19830b(f);
        } else {
            f3 = m19830b(f);
            f2 = m19831a(f);
        }
        drawable.setBounds(AnimationUtils.m21828a((int) a.left, (int) a2.left, f3), drawable.getBounds().top, AnimationUtils.m21828a((int) a.right, (int) a2.right, f2), drawable.getBounds().bottom);
    }
}
