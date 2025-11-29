package com.one.cucumber.widget;

import com.chad.library.adapter.base.entity.MultiItemEntity;

/* renamed from: com.one.cucumber.widget.k */
/* loaded from: classes4.dex */
public class C11060k<T> implements MultiItemEntity {

    /* renamed from: a */
    public static final int f37861a = 1;

    /* renamed from: b */
    public static final int f37862b = 2;

    /* renamed from: c */
    private int f37863c;

    /* renamed from: d */
    private T f37864d;

    /* renamed from: a */
    public T m34824a() {
        return this.f37864d;
    }

    /* renamed from: a */
    public void m34822a(T t) {
        this.f37864d = t;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.f37863c;
    }

    /* renamed from: a */
    public void m34823a(int i) {
        this.f37863c = i;
    }
}
