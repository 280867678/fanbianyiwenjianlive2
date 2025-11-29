package android.support.design.internal;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.support.p022v7.view.menu.MenuBuilder;
import android.support.p022v7.view.menu.MenuItemImpl;
import android.view.MenuItem;
import android.view.SubMenu;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public final class BottomNavigationMenu extends MenuBuilder {

    /* renamed from: a */
    public static final int f977a = 5;

    public BottomNavigationMenu(Context context) {
        super(context);
    }

    @Override // android.support.p022v7.view.menu.MenuBuilder, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException("BottomNavigationView does not support submenus");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.view.menu.MenuBuilder
    public MenuItem addInternal(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 <= 5) {
            stopDispatchingItemsChanged();
            MenuItem addInternal = super.addInternal(i, i2, i3, charSequence);
            if (addInternal instanceof MenuItemImpl) {
                ((MenuItemImpl) addInternal).setExclusiveCheckable(true);
            }
            startDispatchingItemsChanged();
            return addInternal;
        }
        throw new IllegalArgumentException("Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()");
    }
}
