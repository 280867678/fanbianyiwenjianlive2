package cd;

import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.view.View;

/* renamed from: cd.̗̙̖̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22937 extends ViewPropertyAnimatorListenerAdapter {

    /* renamed from: ̙̗̙̗̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22938 f69617;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22937(C22938 r1) {
        this.f69617 = r1;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
    public void onAnimationEnd(View view) {
        this.f69617.f69619.̖̗̖̗̗̙.setVisibility(8);
        if (this.f69617.f69619.̖̗̖̗̗̗ != null) {
            this.f69617.f69619.̖̗̖̗̗̗.dismiss();
        } else if (this.f69617.f69619.̖̗̖̗̗̙.getParent() instanceof View) {
            ViewCompat.requestApplyInsets((View) this.f69617.f69619.̖̗̖̗̗̙.getParent());
        }
        this.f69617.f69619.̖̗̖̗̗̙.removeAllViews();
        this.f69617.f69619.̖̗̖̗̗̖.setListener(null);
        this.f69617.f69619.̖̗̖̗̗̖ = null;
    }
}
