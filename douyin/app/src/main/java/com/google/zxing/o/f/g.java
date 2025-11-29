package com.google.zxing.o.f;

import com.google.zxing.common.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Token.java */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: b  reason: collision with root package name */
    static final g f7455b = new e(null, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    private final g f7456a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(g gVar) {
        this.f7456a = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final g a() {
        return this.f7456a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(a aVar, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final g b(int i, int i2) {
        return new b(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final g a(int i, int i2) {
        return new e(this, i, i2);
    }
}
