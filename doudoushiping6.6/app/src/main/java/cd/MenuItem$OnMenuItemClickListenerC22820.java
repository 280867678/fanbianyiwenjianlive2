package cd;

import android.support.p022v7.view.menu.MenuItemWrapperICS;
import android.view.MenuItem;

/* renamed from: cd.̗̗̖̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class MenuItem$OnMenuItemClickListenerC22820 extends C22796<MenuItem.OnMenuItemClickListener> implements MenuItem.OnMenuItemClickListener {

    /* renamed from: ̗̙̙̗̗̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ MenuItemWrapperICS f69209;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItem$OnMenuItemClickListenerC22820(MenuItemWrapperICS menuItemWrapperICS, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        super(onMenuItemClickListener);
        this.f69209 = menuItemWrapperICS;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        return ((MenuItem.OnMenuItemClickListener) this.f68983).onMenuItemClick(this.f69209.̖(menuItem));
    }
}
