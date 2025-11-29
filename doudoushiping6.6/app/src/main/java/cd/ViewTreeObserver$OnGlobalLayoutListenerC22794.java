package cd;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̗̖̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class ViewTreeObserver$OnGlobalLayoutListenerC22794 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: ̗̖̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View$OnKeyListenerC22795 f68954;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewTreeObserver$OnGlobalLayoutListenerC22794(View$OnKeyListenerC22795 r1) {
        this.f68954 = r1;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.f68954.isShowing() && this.f68954.f68967.size() > 0 && !this.f68954.f68967.get(0).f68999.isModal()) {
            View view = this.f68954.f68977;
            if (view == null || !view.isShown()) {
                this.f68954.dismiss();
                return;
            }
            for (C22805 r1 : this.f68954.f68967) {
                r1.f68999.show();
            }
        }
    }
}
