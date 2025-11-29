package cd;

import android.support.p019v4.view.ViewPropertyAnimatorCompat;
import android.support.p019v4.view.ViewPropertyAnimatorListener;
import android.support.p022v7.widget.AbsActionBarView;
import android.view.View;

/* renamed from: cd.̗̖̙̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22774 implements ViewPropertyAnimatorListener {

    /* renamed from: ̗̖̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbsActionBarView f68909;

    /* renamed from: ̗̖̗̖̖̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68910 = false;

    /* renamed from: ̗̙̗̖̖̖̙  reason: not valid java name and contains not printable characters */
    public int f68911;

    public C22774(AbsActionBarView absActionBarView) {
        this.f68909 = absActionBarView;
    }

    /* renamed from: ̗ */
    public C22774 m69100(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, int i) {
        this.f68909.̗̖̖̗̗̙̗ = viewPropertyAnimatorCompat;
        this.f68911 = i;
        return this;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationStart(View view) {
        AbsActionBarView.̗(this.f68909, 0);
        this.f68910 = false;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationEnd(View view) {
        if (!this.f68910) {
            AbsActionBarView absActionBarView = this.f68909;
            absActionBarView.̗̖̖̗̗̙̗ = null;
            AbsActionBarView.̖(absActionBarView, this.f68911);
        }
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationCancel(View view) {
        this.f68910 = true;
    }
}
