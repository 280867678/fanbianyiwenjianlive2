package com.like;

import androidx.annotation.DrawableRes;

/* renamed from: com.like.a */
/* loaded from: classes.dex */
public class Icon {

    /* renamed from: a */
    private int f24936a;

    /* renamed from: b */
    private int f24937b;

    /* renamed from: c */
    private IconType f24938c;

    public Icon(@DrawableRes int i, @DrawableRes int i2, IconType iconType) {
        this.f24936a = i;
        this.f24937b = i2;
        this.f24938c = iconType;
    }

    /* renamed from: a */
    public int m11763a() {
        return this.f24937b;
    }

    /* renamed from: a */
    public void m11762a(@DrawableRes int i) {
        this.f24937b = i;
    }

    /* renamed from: b */
    public int m11760b() {
        return this.f24936a;
    }

    /* renamed from: b */
    public void m11759b(@DrawableRes int i) {
        this.f24936a = i;
    }

    /* renamed from: c */
    public IconType m11758c() {
        return this.f24938c;
    }

    /* renamed from: a */
    public void m11761a(IconType iconType) {
        this.f24938c = iconType;
    }
}
