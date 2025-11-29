package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.view.menu.C0120i;

/* renamed from: com.google.android.material.internal.e */
/* loaded from: classes.dex */
public class C4831e extends C0116g {
    public C4831e(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.C0116g, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0120i c0120i = (C0120i) mo628a(i, i2, i3, charSequence);
        C4845g c4845g = new C4845g(mo676w(), this, c0120i);
        c0120i.mo740x(c4845g);
        return c4845g;
    }
}
