package cd;

import android.widget.PopupWindow;

/* renamed from: cd.̖̙̙̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22653 implements PopupWindow.OnDismissListener {

    /* renamed from: ̗̗̗̙̙̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22647 f68562;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22653(C22647 r1) {
        this.f68562 = r1;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        if (this.f68562.f68557 != null) {
            this.f68562.f68557.m69259(this.f68562);
        }
    }
}
