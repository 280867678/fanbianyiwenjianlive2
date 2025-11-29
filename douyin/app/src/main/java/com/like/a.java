package com.like;

import androidx.annotation.DrawableRes;

/* compiled from: Icon.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f7810a;

    /* renamed from: b  reason: collision with root package name */
    private int f7811b;

    /* renamed from: c  reason: collision with root package name */
    private IconType f7812c;

    public a(@DrawableRes int i, @DrawableRes int i2, IconType iconType) {
        this.f7810a = i;
        this.f7811b = i2;
        this.f7812c = iconType;
    }

    public void a(@DrawableRes int i) {
        this.f7811b = i;
    }

    public int b() {
        return this.f7811b;
    }

    public int c() {
        return this.f7810a;
    }

    public IconType a() {
        return this.f7812c;
    }

    public void b(@DrawableRes int i) {
        this.f7810a = i;
    }

    public void a(IconType iconType) {
        this.f7812c = iconType;
    }
}
