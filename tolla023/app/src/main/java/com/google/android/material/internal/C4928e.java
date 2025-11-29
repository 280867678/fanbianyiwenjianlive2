package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;

/* renamed from: com.google.android.material.internal.e */
/* loaded from: classes.dex */
public class C4928e extends C0126g {
    public C4928e(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.C0126g, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0130i c0130i = (C0130i) mo11181a(i, i2, i3, charSequence);
        C4942g c4942g = new C4942g(m27183w(), this, c0130i);
        c0130i.m27154x(c4942g);
        return c4942g;
    }
}
