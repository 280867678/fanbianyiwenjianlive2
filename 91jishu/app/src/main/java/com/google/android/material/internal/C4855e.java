package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;

/* renamed from: com.google.android.material.internal.e */
/* loaded from: classes.dex */
public class C4855e extends C0126g {
    public C4855e(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.C0126g, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0130i c0130i = (C0130i) mo10271a(i, i2, i3, charSequence);
        C4869g c4869g = new C4869g(m26148w(), this, c0130i);
        c0130i.m26119x(c4869g);
        return c4869g;
    }
}
