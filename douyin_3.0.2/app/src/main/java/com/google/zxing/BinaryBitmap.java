package com.google.zxing;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;

/* renamed from: com.google.zxing.b */
/* loaded from: classes.dex */
public final class BinaryBitmap {

    /* renamed from: a */
    private final Binarizer f23696a;

    /* renamed from: b */
    private BitMatrix f23697b;

    public BinaryBitmap(Binarizer aVar) {
        if (aVar != null) {
            this.f23696a = aVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    /* renamed from: a */
    public int m13338a() {
        return this.f23696a.m13419c();
    }

    /* renamed from: b */
    public int m13335b() {
        return this.f23696a.m13418d();
    }

    /* renamed from: a */
    public BitArray m13336a(int i, BitArray aVar) throws NotFoundException {
        return this.f23696a.mo13061a(i, aVar);
    }

    /* renamed from: c */
    public BitMatrix m13334c() throws NotFoundException {
        if (this.f23697b == null) {
            this.f23697b = this.f23696a.mo13049b();
        }
        return this.f23697b;
    }

    /* renamed from: d */
    public boolean m13333d() {
        return this.f23696a.m13420a().mo12679b();
    }

    /* renamed from: a */
    public BinaryBitmap m13337a(int i, int i2, int i3, int i4) {
        return new BinaryBitmap(this.f23696a.mo13053a(this.f23696a.m13420a().mo12681a(i, i2, i3, i4)));
    }

    /* renamed from: e */
    public boolean m13332e() {
        return this.f23696a.m13420a().mo12695c();
    }

    /* renamed from: f */
    public BinaryBitmap m13331f() {
        return new BinaryBitmap(this.f23696a.mo13053a(this.f23696a.m13420a().mo12693e()));
    }

    /* renamed from: g */
    public BinaryBitmap m13330g() {
        return new BinaryBitmap(this.f23696a.mo13053a(this.f23696a.m13420a().mo12692f()));
    }

    public String toString() {
        try {
            return m13334c().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
