package cd;

import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.view.View;

/* renamed from: cd.̗̗̙̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22889 extends ViewPropertyAnimatorListenerAdapter {

    /* renamed from: ̗̖̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22883 f69537;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22889(C22883 r1) {
        this.f69537 = r1;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationEnd(View view) {
        if (this.f69537.f69517 && this.f69537.f69498 != null) {
            this.f69537.f69498.setTranslationY(0.0f);
            this.f69537.f69504.setTranslationY(0.0f);
        }
        this.f69537.f69504.setVisibility(8);
        this.f69537.f69504.setTransitioning(false);
        C22883 r2 = this.f69537;
        r2.f69508 = null;
        r2.m73360();
        if (this.f69537.f69523 != null) {
            ViewCompat.requestApplyInsets(this.f69537.f69523);
        }
    }
}
