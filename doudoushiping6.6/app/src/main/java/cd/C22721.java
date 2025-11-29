package cd;

import android.support.p022v7.widget.ActionMenuView;
import android.view.MenuItem;

/* renamed from: cd.̗̖̗̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22721 implements AbstractC22814 {

    /* renamed from: ̗̙̗̗̙̖̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionMenuView f68802;

    public C22721(ActionMenuView actionMenuView) {
        this.f68802 = actionMenuView;
    }

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public boolean mo68812(C22807 r1, MenuItem menuItem) {
        return this.f68802.̗̖̗̙̗̙̙ != null && this.f68802.̗̖̗̙̗̙̙.onMenuItemClick(menuItem);
    }

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public void mo68813(C22807 r2) {
        if (this.f68802.̗̖̗̖̙̙̗ != null) {
            this.f68802.̗̖̗̖̙̙̗.mo68813(r2);
        }
    }
}
