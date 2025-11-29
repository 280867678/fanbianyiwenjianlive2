package com.google.zxing;

import com.google.zxing.common.C7057a;
import com.google.zxing.common.C7061b;

/* renamed from: com.google.zxing.b */
/* loaded from: classes4.dex */
public final class C7019b {

    /* renamed from: a */
    private final AbstractC7000a f23087a;

    /* renamed from: b */
    private C7061b f23088b;

    public C7019b(AbstractC7000a aVar) {
        if (aVar != null) {
            this.f23087a = aVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    /* renamed from: a */
    public int m47003a() {
        return this.f23087a.m47099c();
    }

    /* renamed from: b */
    public int m47000b() {
        return this.f23087a.m47098d();
    }

    /* renamed from: a */
    public C7057a m47001a(int i, C7057a aVar) throws NotFoundException {
        return this.f23087a.mo46750a(i, aVar);
    }

    /* renamed from: c */
    public C7061b m46999c() throws NotFoundException {
        if (this.f23088b == null) {
            this.f23088b = this.f23087a.mo46738b();
        }
        return this.f23088b;
    }

    /* renamed from: d */
    public boolean m46998d() {
        return this.f23087a.m47100a().mo22355b();
    }

    /* renamed from: a */
    public C7019b m47002a(int i, int i2, int i3, int i4) {
        return new C7019b(this.f23087a.mo46742a(this.f23087a.m47100a().mo46556a(i, i2, i3, i4)));
    }

    /* renamed from: e */
    public boolean m46997e() {
        return this.f23087a.m47100a().mo46569c();
    }

    /* renamed from: f */
    public C7019b m46996f() {
        return new C7019b(this.f23087a.mo46742a(this.f23087a.m47100a().mo46567e()));
    }

    /* renamed from: g */
    public C7019b m46995g() {
        return new C7019b(this.f23087a.mo46742a(this.f23087a.m47100a().mo46566f()));
    }

    public String toString() {
        try {
            return m46999c().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
