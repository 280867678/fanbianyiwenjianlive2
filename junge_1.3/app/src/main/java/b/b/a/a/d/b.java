package b.b.a.a.d;

import android.animation.ValueAnimator;
import b.b.a.a.x.g;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f2052a;

    public b(AppBarLayout appBarLayout, g gVar) {
        this.f2052a = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f2052a.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
