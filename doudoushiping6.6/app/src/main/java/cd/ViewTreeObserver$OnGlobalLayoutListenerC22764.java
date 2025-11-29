package cd;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: cd.̗̖̙̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class ViewTreeObserver$OnGlobalLayoutListenerC22764 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: ̗̖̙̗̗̖̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View$OnKeyListenerC22765 f68881;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewTreeObserver$OnGlobalLayoutListenerC22764(View$OnKeyListenerC22765 r1) {
        this.f68881 = r1;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.f68881.isShowing() && !this.f68881.f68889.isModal()) {
            View view = this.f68881.f68896;
            if (view == null || !view.isShown()) {
                this.f68881.dismiss();
            } else {
                this.f68881.f68889.show();
            }
        }
    }
}
