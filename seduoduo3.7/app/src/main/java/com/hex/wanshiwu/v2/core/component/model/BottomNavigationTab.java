package com.hex.wanshiwu.v2.core.component.model;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: BottomNavigationTab.kt */
/* renamed from: com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab */
/* loaded from: classes2.dex */
public abstract class BottomNavigationTab {

    /* renamed from: a */
    public final int f29029a;

    /* renamed from: b */
    public final int f29030b;

    public BottomNavigationTab(@StringRes int i, @DrawableRes int i2) {
        this.f29029a = i;
        this.f29030b = i2;
    }

    /* renamed from: a */
    public final int m14630a() {
        return this.f29030b;
    }

    /* renamed from: b */
    public final int m14629b() {
        return this.f29029a;
    }

    @NotNull
    /* renamed from: c */
    public abstract Fragment mo9278c();
}
