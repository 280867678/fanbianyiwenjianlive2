package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.bottomnavigation.a */
/* loaded from: classes.dex */
public final class BottomNavigationMenu extends MenuBuilder {

    /* renamed from: j */
    public static final int f23955j = 5;

    public BottomNavigationMenu(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException("BottomNavigationView does not support submenus");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public MenuItem mo17869a(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 <= 5) {
            m43193i();
            MenuItem a = super.mo17869a(i, i2, i3, charSequence);
            if (a instanceof MenuItemImpl) {
                ((MenuItemImpl) a).m43170a(true);
            }
            m43192j();
            return a;
        }
        throw new IllegalArgumentException("Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()");
    }
}
