package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.view.menu.C0120i;

/* renamed from: com.google.android.material.bottomnavigation.a */
/* loaded from: classes.dex */
public final class C4682a extends C0116g {
    public C4682a(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: a */
    public MenuItem mo628a(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 <= 5) {
            mo654h0();
            MenuItem mo628a = super.mo628a(i, i2, i3, charSequence);
            if (mo628a instanceof C0120i) {
                ((C0120i) mo628a).mo735t(true);
            }
            mo651g0();
            return mo628a;
        }
        throw new IllegalArgumentException("Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.C0116g, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException("BottomNavigationView does not support submenus");
    }
}
