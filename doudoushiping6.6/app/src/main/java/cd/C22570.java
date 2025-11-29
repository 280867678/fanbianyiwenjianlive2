package cd;

import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̙̖̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22570 extends ViewPropertyAnimatorListenerAdapter {

    /* renamed from: ̗̖̗̖̖̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68429 = false;

    /* renamed from: ̙̙̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22565 f68430;

    /* renamed from: ̙̙̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ int f68431;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22570(C22565 r1, int i) {
        this.f68430 = r1;
        this.f68431 = i;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationStart(View view) {
        this.f68430.f68419.setVisibility(0);
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationEnd(View view) {
        if (!this.f68429) {
            this.f68430.f68419.setVisibility(this.f68431);
        }
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationCancel(View view) {
        this.f68429 = true;
    }
}
