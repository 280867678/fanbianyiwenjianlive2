package cd;

import android.view.ViewTreeObserver;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̖̖̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class ViewTreeObserver$OnGlobalLayoutListenerC22689 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: ̗̗̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22684 f68671;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewTreeObserver$OnGlobalLayoutListenerC22689(C22684 r1) {
        this.f68671 = r1;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        C22684 r0 = this.f68671;
        if (!r0.m73024(r0.f68643)) {
            this.f68671.dismiss();
            return;
        }
        this.f68671.m73025();
        ViewTreeObserver$OnGlobalLayoutListenerC22689.super.show();
    }
}
