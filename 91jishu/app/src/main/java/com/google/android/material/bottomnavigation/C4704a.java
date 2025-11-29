package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;

/* renamed from: com.google.android.material.bottomnavigation.a */
/* loaded from: classes.dex */
public final class C4704a extends C0126g {
    public C4704a(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: a */
    public MenuItem mo10271a(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 <= 5) {
            m26161h0();
            MenuItem mo10271a = super.mo10271a(i, i2, i3, charSequence);
            if (mo10271a instanceof C0130i) {
                ((C0130i) mo10271a).m26123t(true);
            }
            m26162g0();
            return mo10271a;
        }
        throw new IllegalArgumentException("Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.C0126g, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException("BottomNavigationView does not support submenus");
    }
}
