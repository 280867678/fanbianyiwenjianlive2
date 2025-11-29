package cd;

import android.view.MenuItem;

/* renamed from: cd.̗̗̙̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
final class C22881 implements AbstractC22814 {

    /* renamed from: ̙̗̗̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22870 f69490;

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public boolean mo68812(C22807 r1, MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22881(C22870 r1) {
        this.f69490 = r1;
    }

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public void mo68813(C22807 r5) {
        if (this.f69490.f69442 == null) {
            return;
        }
        if (this.f69490.f69435.isOverflowMenuShowing()) {
            this.f69490.f69442.onPanelClosed(108, r5);
        } else if (this.f69490.f69442.onPreparePanel(0, null, r5)) {
            this.f69490.f69442.onMenuOpened(108, r5);
        }
    }
}
