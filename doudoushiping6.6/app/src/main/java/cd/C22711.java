package cd;

import android.support.p022v7.widget.ActionMenuPresenter;

/* renamed from: cd.̗̖̗̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22711 implements AbstractC22756 {

    /* renamed from: ̗̖̗̙̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionMenuPresenter f68746;

    public C22711(ActionMenuPresenter actionMenuPresenter) {
        this.f68746 = actionMenuPresenter;
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̗̙ */
    public boolean mo68777(C22807 r4) {
        if (r4 == null) {
            return false;
        }
        this.f68746.̗̖̗̙̖̗̙ = ((SubMenuC22769) r4).getItem().getItemId();
        AbstractC22756 r1 = this.f68746.̙̗̙̙̗();
        if (r1 != null) {
            return r1.mo68777(r4);
        }
        return false;
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̖ */
    public void mo68778(C22807 r3, boolean z) {
        if (r3 instanceof SubMenuC22769) {
            r3.mo73175().m73214(false);
        }
        AbstractC22756 r0 = this.f68746.̙̗̙̙̗();
        if (r0 != null) {
            r0.mo68778(r3, z);
        }
    }
}
