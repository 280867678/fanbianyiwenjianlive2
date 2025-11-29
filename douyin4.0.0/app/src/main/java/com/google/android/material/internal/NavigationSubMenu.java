package com.google.android.material.internal;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.SubMenuBuilder;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.h */
/* loaded from: classes.dex */
public class NavigationSubMenu extends SubMenuBuilder {
    public NavigationSubMenu(Context context, NavigationMenu fVar, MenuItemImpl iVar) {
        super(context, fVar, iVar);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: c */
    public void mo17232c(boolean z) {
        super.mo17232c(z);
        ((MenuBuilder) m43109u()).mo17232c(z);
    }
}
