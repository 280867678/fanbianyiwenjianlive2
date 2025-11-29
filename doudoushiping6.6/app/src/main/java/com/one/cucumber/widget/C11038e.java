package com.one.cucumber.widget;

import com.chad.library.adapter.base.entity.MultiItemEntity;

/* renamed from: com.one.cucumber.widget.e */
/* loaded from: classes4.dex */
public class C11038e<T> implements MultiItemEntity {

    /* renamed from: a */
    public static final int f37794a = 2;

    /* renamed from: b */
    public static final int f37795b = 3;

    /* renamed from: c */
    public static final int f37796c = 4;

    /* renamed from: d */
    public static final int f37797d = 5;

    /* renamed from: e */
    public static final int f37798e = 6;

    /* renamed from: f */
    public static final int f37799f = 7;

    /* renamed from: g */
    private int f37800g;

    /* renamed from: h */
    private T f37801h;

    /* renamed from: a */
    public T m34901a() {
        return this.f37801h;
    }

    /* renamed from: a */
    public void m34899a(T t) {
        this.f37801h = t;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.f37800g;
    }

    /* renamed from: a */
    public void m34900a(int i) {
        this.f37800g = i;
    }
}
