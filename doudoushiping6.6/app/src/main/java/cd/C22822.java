package cd;

import android.content.Context;
import android.support.p019v4.view.ActionProvider;
import android.support.p022v7.view.menu.MenuItemWrapperICS;
import android.view.SubMenu;
import android.view.View;

/* renamed from: cd.̗̗̖̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22822 extends ActionProvider {

    /* renamed from: ̗̖̙̗̖̗̗  reason: not valid java name and contains not printable characters */
    public final android.view.ActionProvider f69211;

    /* renamed from: ̗̙̙̗̗̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ MenuItemWrapperICS f69212;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22822(MenuItemWrapperICS menuItemWrapperICS, Context context, android.view.ActionProvider actionProvider) {
        super(context);
        this.f69212 = menuItemWrapperICS;
        this.f69211 = actionProvider;
    }

    @Override // android.support.p019v4.view.ActionProvider
    public View onCreateActionView() {
        return this.f69211.onCreateActionView();
    }

    @Override // android.support.p019v4.view.ActionProvider
    public boolean onPerformDefaultAction() {
        return this.f69211.onPerformDefaultAction();
    }

    @Override // android.support.p019v4.view.ActionProvider
    public boolean hasSubMenu() {
        return this.f69211.hasSubMenu();
    }

    @Override // android.support.p019v4.view.ActionProvider
    public void onPrepareSubMenu(SubMenu subMenu) {
        this.f69211.onPrepareSubMenu(this.f69212.̗(subMenu));
    }
}
