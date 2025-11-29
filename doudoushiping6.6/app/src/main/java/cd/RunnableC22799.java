package cd;

import android.view.MenuItem;

/* renamed from: cd.̗̗̖̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class RunnableC22799 implements Runnable {

    /* renamed from: ̗̖̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22800 f68984;

    /* renamed from: ̗̖̖̗̙̖̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22807 f68985;

    /* renamed from: ̗̙̖̗̖̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22805 f68986;

    /* renamed from: ̗̙̙̗̙̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ MenuItem f68987;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC22799(C22800 r1, C22805 r2, MenuItem menuItem, C22807 r4) {
        this.f68984 = r1;
        this.f68986 = r2;
        this.f68987 = menuItem;
        this.f68985 = r4;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f68986 != null) {
            this.f68984.f68988.f68963 = true;
            this.f68986.f68998.m73214(false);
            this.f68984.f68988.f68963 = false;
        }
        if (this.f68987.isEnabled() && this.f68987.hasSubMenu()) {
            this.f68985.m69064(this.f68987, 4);
        }
    }
}
