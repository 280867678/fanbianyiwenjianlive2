package cd;

import android.support.v7.app.AppCompatDelegateImplV9;
import android.view.Window;

/* renamed from: cd.̗̙̖̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22940 implements AbstractC22756 {

    /* renamed from: ̖̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatDelegateImplV9 f69620;

    public C22940(AppCompatDelegateImplV9 appCompatDelegateImplV9) {
        this.f69620 = appCompatDelegateImplV9;
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̖ */
    public void mo68778(C22807 r5, boolean z) {
        C22807 r0 = r5.mo73175();
        boolean z2 = r0 != r5;
        AppCompatDelegateImplV9 appCompatDelegateImplV9 = this.f69620;
        if (z2) {
            r5 = r0;
        }
        C22936 r52 = appCompatDelegateImplV9.̗(r5);
        if (r52 == null) {
            return;
        }
        if (z2) {
            this.f69620.̗(r52.f69603, r52, r0);
            this.f69620.̗(r52, true);
            return;
        }
        this.f69620.̗(r52, z);
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̗̙ */
    public boolean mo68777(C22807 r3) {
        Window.Callback callback;
        if (r3 != null || !this.f69620.̙̗̖̖̗̖ || (callback = this.f69620.̙̙̗̖̙()) == null || this.f69620.isDestroyed()) {
            return true;
        }
        callback.onMenuOpened(108, r3);
        return true;
    }
}
