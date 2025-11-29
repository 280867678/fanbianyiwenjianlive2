package com.like;

import androidx.annotation.DrawableRes;

/* renamed from: com.like.a */
/* loaded from: classes2.dex */
public class Icon {

    /* renamed from: a */
    private int f27120a;

    /* renamed from: b */
    private int f27121b;

    /* renamed from: c */
    private IconType f27122c;

    public Icon(@DrawableRes int i, @DrawableRes int i2, IconType iconType) {
        this.f27120a = i;
        this.f27121b = i2;
        this.f27122c = iconType;
    }

    /* renamed from: a */
    public int m14165a() {
        return this.f27121b;
    }

    /* renamed from: a */
    public void m14164a(@DrawableRes int i) {
        this.f27121b = i;
    }

    /* renamed from: b */
    public int m14162b() {
        return this.f27120a;
    }

    /* renamed from: b */
    public void m14161b(@DrawableRes int i) {
        this.f27120a = i;
    }

    /* renamed from: c */
    public IconType m14160c() {
        return this.f27122c;
    }

    /* renamed from: a */
    public void m14163a(IconType iconType) {
        this.f27122c = iconType;
    }
}
