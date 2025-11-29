package com;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: ۢۢۖۖۖۢۢۢۢۢۖۖۢۢۖۖۢۢۖۖۖۖۖۢۖۖۢۖۢۢ */
/* renamed from: com.qo */
/* loaded from: classes6.dex */
public class C11408qo extends Animation {

    /* renamed from: a */
    public final /* synthetic */ SwipeRefreshLayout f39061a;

    public C11408qo(SwipeRefreshLayout swipeRefreshLayout) {
        this.f39061a = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        this.f39061a.setAnimationProgress(f);
    }
}
