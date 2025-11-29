package cd;

import android.support.p022v7.view.menu.MenuItemWrapperICS;
import android.view.MenuItem;

/* renamed from: cd.̗̗̖̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class MenuItem$OnActionExpandListenerC22821 extends C22796<MenuItem.OnActionExpandListener> implements MenuItem.OnActionExpandListener {

    /* renamed from: ̗̙̙̗̗̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ MenuItemWrapperICS f69210;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItem$OnActionExpandListenerC22821(MenuItemWrapperICS menuItemWrapperICS, MenuItem.OnActionExpandListener onActionExpandListener) {
        super(onActionExpandListener);
        this.f69210 = menuItemWrapperICS;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem menuItem) {
        return ((MenuItem.OnActionExpandListener) this.f68983).onMenuItemActionExpand(this.f69210.̖(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return ((MenuItem.OnActionExpandListener) this.f68983).onMenuItemActionCollapse(this.f69210.̖(menuItem));
    }
}
