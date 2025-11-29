package cd;

import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.view.View;

/* renamed from: cd.̗̗̙̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22888 extends ViewPropertyAnimatorListenerAdapter {

    /* renamed from: ̗̖̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22883 f69536;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22888(C22883 r1) {
        this.f69536 = r1;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationEnd(View view) {
        C22883 r2 = this.f69536;
        r2.f69508 = null;
        r2.f69504.requestLayout();
    }
}
