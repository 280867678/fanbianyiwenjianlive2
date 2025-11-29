package cd;

import android.view.View;

/* renamed from: cd.̗̙̗̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class View$OnClickListenerC22948 implements View.OnClickListener {

    /* renamed from: ̖̙̗̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C23038 f69623;

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnClickListenerC22948(C23038 r1) {
        this.f69623 = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f69623.mDrawerIndicatorEnabled) {
            this.f69623.toggle();
        } else if (this.f69623.f69744 != null) {
            this.f69623.f69744.onClick(view);
        }
    }
}
