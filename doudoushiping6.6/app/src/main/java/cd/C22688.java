package cd;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* renamed from: cd.̗̖̖̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22688 implements PopupWindow.OnDismissListener {

    /* renamed from: ̗̗̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22684 f68669;

    /* renamed from: ̗̗̙̙̙̖̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f68670;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22688(C22684 r1, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.f68669 = r1;
        this.f68670 = onGlobalLayoutListener;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f68669.f68643.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f68670);
        }
    }
}
