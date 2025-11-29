package cd;

import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.view.View;

/* renamed from: cd.̗̙̖̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22934 extends ViewPropertyAnimatorListenerAdapter {

    /* renamed from: ̙̗̙̗̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ RunnableC22927 f69601;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22934(RunnableC22927 r1) {
        this.f69601 = r1;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationStart(View view) {
        this.f69601.f69596.̖̗̖̗̗̙.setVisibility(0);
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationEnd(View view) {
        this.f69601.f69596.̖̗̖̗̗̙.setAlpha(1.0f);
        this.f69601.f69596.̖̗̖̗̗̖.setListener(null);
        this.f69601.f69596.̖̗̖̗̗̖ = null;
    }
}
