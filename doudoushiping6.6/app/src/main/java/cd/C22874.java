package cd;

/* renamed from: cd.̗̗̙̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
final class C22874 implements AbstractC22756 {

    /* renamed from: ̙̗̗̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22870 f69471;

    /* renamed from: ̙̗̗̙̙̙  reason: not valid java name and contains not printable characters */
    private boolean f69472;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22874(C22870 r1) {
        this.f69471 = r1;
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̗̙ */
    public boolean mo68777(C22807 r3) {
        if (this.f69471.f69442 == null) {
            return false;
        }
        this.f69471.f69442.onMenuOpened(108, r3);
        return true;
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̖ */
    public void mo68778(C22807 r2, boolean z) {
        if (!this.f69472) {
            this.f69472 = true;
            this.f69471.f69435.dismissPopupMenus();
            if (this.f69471.f69442 != null) {
                this.f69471.f69442.onPanelClosed(108, r2);
            }
            this.f69472 = false;
        }
    }
}
