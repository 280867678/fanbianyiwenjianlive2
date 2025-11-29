package com.google.zxing;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;

/* renamed from: com.google.zxing.b */
/* loaded from: classes2.dex */
public final class BinaryBitmap {

    /* renamed from: a */
    private final Binarizer f25722a;

    /* renamed from: b */
    private BitMatrix f25723b;

    public BinaryBitmap(Binarizer aVar) {
        if (aVar != null) {
            this.f25722a = aVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    /* renamed from: a */
    public int m15923a() {
        return this.f25722a.m16004c();
    }

    /* renamed from: b */
    public int m15920b() {
        return this.f25722a.m16003d();
    }

    /* renamed from: a */
    public BitArray m15921a(int i, BitArray aVar) throws NotFoundException {
        return this.f25722a.mo15646a(i, aVar);
    }

    /* renamed from: c */
    public BitMatrix m15919c() throws NotFoundException {
        if (this.f25723b == null) {
            this.f25723b = this.f25722a.mo15634b();
        }
        return this.f25723b;
    }

    /* renamed from: d */
    public boolean m15918d() {
        return this.f25722a.m16005a().mo15264b();
    }

    /* renamed from: a */
    public BinaryBitmap m15922a(int i, int i2, int i3, int i4) {
        return new BinaryBitmap(this.f25722a.mo15638a(this.f25722a.m16005a().mo15266a(i, i2, i3, i4)));
    }

    /* renamed from: e */
    public boolean m15917e() {
        return this.f25722a.m16005a().mo15280c();
    }

    /* renamed from: f */
    public BinaryBitmap m15916f() {
        return new BinaryBitmap(this.f25722a.mo15638a(this.f25722a.m16005a().mo15278e()));
    }

    /* renamed from: g */
    public BinaryBitmap m15915g() {
        return new BinaryBitmap(this.f25722a.mo15638a(this.f25722a.m16005a().mo15277f()));
    }

    public String toString() {
        try {
            return m15919c().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
