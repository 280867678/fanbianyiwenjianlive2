package cd;

import android.support.p019v4.view.ViewPropertyAnimatorUpdateListener;
import android.view.View;

/* renamed from: cd.̗̗̙̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22887 implements ViewPropertyAnimatorUpdateListener {

    /* renamed from: ̗̖̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22883 f69535;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22887(C22883 r1) {
        this.f69535 = r1;
    }

    @Override // android.support.p019v4.view.ViewPropertyAnimatorUpdateListener
    public void onAnimationUpdate(View view) {
        ((View) this.f69535.f69504.getParent()).invalidate();
    }
}
