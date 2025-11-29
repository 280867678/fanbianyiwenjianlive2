package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

/* loaded from: classes.dex */
public final class NavigationBarMenu extends MenuBuilder {
    @NonNull

    /* renamed from: B */
    public final Class<?> f23142B;

    /* renamed from: C */
    public final int f23143C;

    public NavigationBarMenu(@NonNull Context context, @NonNull Class<?> cls, int i) {
        super(context);
        this.f23142B = cls;
        this.f23143C = i;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    @NonNull
    /* renamed from: a */
    public MenuItem mo20450a(int i, int i2, int i3, @NonNull CharSequence charSequence) {
        if (size() + 1 <= this.f23143C) {
            m42261s();
            MenuItem a = super.mo20450a(i, i2, i3, charSequence);
            if (a instanceof MenuItemImpl) {
                ((MenuItemImpl) a).m42249c(true);
            }
            m42262r();
            return a;
        }
        String simpleName = this.f23142B.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.f23143C + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    @NonNull
    public SubMenu addSubMenu(int i, int i2, int i3, @NonNull CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f23142B.getSimpleName() + " does not support submenus");
    }
}
