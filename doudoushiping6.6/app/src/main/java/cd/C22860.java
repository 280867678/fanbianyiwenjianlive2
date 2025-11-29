package cd;

import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.view.View;

/* renamed from: cd.̗̗̗̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22860 extends ViewPropertyAnimatorListenerAdapter {

    /* renamed from: ̗̖̙̖̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22861 f69353;

    /* renamed from: ̗̖̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    private boolean f69352 = false;

    /* renamed from: ̗̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    private int f69354 = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22860(C22861 r1) {
        this.f69353 = r1;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationStart(View view) {
        if (!this.f69352) {
            this.f69352 = true;
            if (this.f69353.f69355 != null) {
                this.f69353.f69355.onAnimationStart(null);
            }
        }
    }

    /* renamed from: ̙̖̗̙̖  reason: not valid java name and contains not printable characters */
    void m73303() {
        this.f69354 = 0;
        this.f69352 = false;
        this.f69353.m73304();
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationEnd(View view) {
        int i = this.f69354 + 1;
        this.f69354 = i;
        if (i == this.f69353.f69358.size()) {
            if (this.f69353.f69355 != null) {
                this.f69353.f69355.onAnimationEnd(null);
            }
            m73303();
        }
    }
}
