package cd;

import android.support.v7.app.AppCompatDelegateImplV9;
import android.view.Window;

/* renamed from: cd.̗̙̖̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22932 implements AbstractC22756 {

    /* renamed from: ̖̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatDelegateImplV9 f69599;

    public C22932(AppCompatDelegateImplV9 appCompatDelegateImplV9) {
        this.f69599 = appCompatDelegateImplV9;
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̗̙ */
    public boolean mo68777(C22807 r3) {
        Window.Callback callback = this.f69599.̙̙̗̖̙();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, r3);
        return true;
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̖ */
    public void mo68778(C22807 r1, boolean z) {
        this.f69599.̖(r1);
    }
}
