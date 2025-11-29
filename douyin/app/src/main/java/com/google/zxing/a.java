package com.google.zxing;

import com.google.zxing.common.b;

/* compiled from: Binarizer.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private final e f7305a;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(e eVar) {
        this.f7305a = eVar;
    }

    public abstract a a(e eVar);

    public abstract com.google.zxing.common.a a(int i, com.google.zxing.common.a aVar) throws NotFoundException;

    public abstract b a() throws NotFoundException;

    public final int b() {
        return this.f7305a.a();
    }

    public final e c() {
        return this.f7305a;
    }

    public final int d() {
        return this.f7305a.c();
    }
}
