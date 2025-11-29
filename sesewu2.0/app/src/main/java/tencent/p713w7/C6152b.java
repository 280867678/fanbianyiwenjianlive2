package tencent.p713w7;

import android.animation.ValueAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: AppBarLayout.java */
/* renamed from: tencent.w7.b */
/* loaded from: classes.dex */
public class C6152b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ CoordinatorLayout f23576a;

    /* renamed from: b */
    public final /* synthetic */ AppBarLayout f23577b;
    public final /* synthetic */ AppBarLayout.BaseBehavior this$0;

    public C6152b(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
        this.this$0 = baseBehavior;
        this.f23576a = coordinatorLayout;
        this.f23577b = appBarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.m1839F(this.f23576a, this.f23577b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
