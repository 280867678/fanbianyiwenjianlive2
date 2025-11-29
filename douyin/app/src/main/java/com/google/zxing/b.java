package com.google.zxing;

import com.google.zxing.common.a;

/* compiled from: BinaryBitmap.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final a f7306a;

    /* renamed from: b  reason: collision with root package name */
    private com.google.zxing.common.b f7307b;

    public b(a aVar) {
        if (aVar != null) {
            this.f7306a = aVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    public a a(int i, a aVar) throws NotFoundException {
        return this.f7306a.a(i, aVar);
    }

    public int b() {
        return this.f7306a.b();
    }

    public int c() {
        return this.f7306a.d();
    }

    public boolean d() {
        return this.f7306a.c().e();
    }

    public boolean e() {
        return this.f7306a.c().f();
    }

    public b f() {
        return new b(this.f7306a.a(this.f7306a.c().g()));
    }

    public b g() {
        return new b(this.f7306a.a(this.f7306a.c().h()));
    }

    public String toString() {
        try {
            return a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }

    public com.google.zxing.common.b a() throws NotFoundException {
        if (this.f7307b == null) {
            this.f7307b = this.f7306a.a();
        }
        return this.f7307b;
    }

    public b a(int i, int i2, int i3, int i4) {
        return new b(this.f7306a.a(this.f7306a.c().a(i, i2, i3, i4)));
    }
}
