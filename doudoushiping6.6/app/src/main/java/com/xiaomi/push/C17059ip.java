package com.xiaomi.push;

/* renamed from: com.xiaomi.push.ip */
/* loaded from: classes3.dex */
public final class C17059ip extends AbstractC17061ir {

    /* renamed from: a */
    private byte[] f54379a;

    /* renamed from: b */
    private int f54380b;

    /* renamed from: c */
    private int f54381c;

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: a */
    public int mo19716a(byte[] bArr, int i, int i2) {
        int c = mo19713c();
        if (i2 > c) {
            i2 = c;
        }
        if (i2 > 0) {
            System.arraycopy(this.f54379a, this.f54380b, bArr, i, i2);
            mo19717a(i2);
        }
        return i2;
    }

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: a */
    public void mo19717a(int i) {
        this.f54380b += i;
    }

    /* renamed from: a */
    public void m19722a(byte[] bArr) {
        m19721c(bArr, 0, bArr.length);
    }

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: a */
    public byte[] mo19718a() {
        return this.f54379a;
    }

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: b */
    public int mo19715b() {
        return this.f54380b;
    }

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: b */
    public void mo19714b(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: c */
    public int mo19713c() {
        return this.f54381c - this.f54380b;
    }

    /* renamed from: c */
    public void m19721c(byte[] bArr, int i, int i2) {
        this.f54379a = bArr;
        this.f54380b = i;
        this.f54381c = i + i2;
    }
}
