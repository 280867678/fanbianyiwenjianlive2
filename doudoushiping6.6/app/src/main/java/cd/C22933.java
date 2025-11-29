package cd;

import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.support.v7.app.AppCompatDelegateImplV9;
import android.view.View;

/* renamed from: cd.̗̙̖̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22933 extends ViewPropertyAnimatorListenerAdapter {

    /* renamed from: ̖̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatDelegateImplV9 f69600;

    public C22933(AppCompatDelegateImplV9 appCompatDelegateImplV9) {
        this.f69600 = appCompatDelegateImplV9;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationStart(View view) {
        this.f69600.̖̗̖̗̗̙.setVisibility(0);
        this.f69600.̖̗̖̗̗̙.sendAccessibilityEvent(32);
        if (this.f69600.̖̗̖̗̗̙.getParent() instanceof View) {
            ViewCompat.requestApplyInsets((View) this.f69600.̖̗̖̗̗̙.getParent());
        }
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationEnd(View view) {
        this.f69600.̖̗̖̗̗̙.setAlpha(1.0f);
        this.f69600.̖̗̖̗̗̖.setListener(null);
        this.f69600.̖̗̖̗̗̖ = null;
    }
}
