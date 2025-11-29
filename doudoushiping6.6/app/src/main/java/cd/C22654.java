package cd;

import android.view.MenuItem;

/* renamed from: cd.̖̙̙̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22654 implements AbstractC22814 {

    /* renamed from: ̗̗̗̙̙̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22647 f68563;

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public void mo68813(C22807 r1) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22654(C22647 r1) {
        this.f68563 = r1;
    }

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public boolean mo68812(C22807 r1, MenuItem menuItem) {
        if (this.f68563.f68555 != null) {
            return this.f68563.f68555.onMenuItemClick(menuItem);
        }
        return false;
    }
}
