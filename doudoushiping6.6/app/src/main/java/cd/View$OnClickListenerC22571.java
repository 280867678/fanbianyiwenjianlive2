package cd;

import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̙̖̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22571 implements View.OnClickListener {

    /* renamed from: ̖̙̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    final C22787 f68432;

    /* renamed from: ̙̙̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22565 f68433;

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnClickListenerC22571(C22565 r8) {
        this.f68433 = r8;
        this.f68432 = new C22787(this.f68433.f68419.getContext(), 0, 16908332, 0, 0, this.f68433.mTitle);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f68433.f68420 != null && this.f68433.f68414) {
            this.f68433.f68420.onMenuItemSelected(0, this.f68432);
        }
    }
}
