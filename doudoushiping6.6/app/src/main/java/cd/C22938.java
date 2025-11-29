package cd;

import android.support.p019v4.view.ViewCompat;
import android.support.v7.app.AppCompatDelegateImplV9;
import android.view.Menu;
import android.view.MenuItem;

/* renamed from: cd.̗̙̖̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22938 implements AbstractC22848 {

    /* renamed from: ̖̗̗̙̖̖  reason: not valid java name and contains not printable characters */
    private AbstractC22848 f69618;

    /* renamed from: ̖̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatDelegateImplV9 f69619;

    public C22938(AppCompatDelegateImplV9 appCompatDelegateImplV9, AbstractC22848 r2) {
        this.f69619 = appCompatDelegateImplV9;
        this.f69618 = r2;
    }

    @Override // cd.AbstractC22848
    /* renamed from: ̗ */
    public boolean mo68781(AbstractC22849 r2, Menu menu) {
        return this.f69618.mo68781(r2, menu);
    }

    @Override // cd.AbstractC22848
    /* renamed from: ̖ */
    public boolean mo68782(AbstractC22849 r2, Menu menu) {
        return this.f69618.mo68782(r2, menu);
    }

    @Override // cd.AbstractC22848
    /* renamed from: ̗ */
    public boolean mo68780(AbstractC22849 r2, MenuItem menuItem) {
        return this.f69618.mo68780(r2, menuItem);
    }

    @Override // cd.AbstractC22848
    /* renamed from: ̗̙ */
    public void mo68779(AbstractC22849 r3) {
        this.f69618.mo68779(r3);
        if (this.f69619.̖̗̖̗̗̗ != null) {
            this.f69619.̙̙̗̖̗̖.getDecorView().removeCallbacks(this.f69619.̙̗̖̗̗̖);
        }
        if (this.f69619.̖̗̖̗̗̙ != null) {
            this.f69619.̖̗̖̙̙();
            AppCompatDelegateImplV9 appCompatDelegateImplV9 = this.f69619;
            appCompatDelegateImplV9.̖̗̖̗̗̖ = ViewCompat.animate(appCompatDelegateImplV9.̖̗̖̗̗̙).alpha(0.0f);
            this.f69619.̖̗̖̗̗̖.setListener(new C22937(this));
        }
        if (this.f69619.̖̗̗̙̙̙ != null) {
            this.f69619.̖̗̗̙̙̙.mo68723(this.f69619.̙̗̙̗̖̙);
        }
        this.f69619.̙̗̙̗̖̙ = null;
    }
}
