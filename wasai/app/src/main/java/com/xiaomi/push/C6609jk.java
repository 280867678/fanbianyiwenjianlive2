package com.xiaomi.push;

/* renamed from: com.xiaomi.push.jk */
/* loaded from: classes2.dex */
public final class C6609jk extends AbstractC6610jl {

    /* renamed from: a */
    private int f25729a;

    /* renamed from: a */
    private byte[] f25730a;

    /* renamed from: b */
    private int f25731b;

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: a */
    public int mo26358a() {
        return this.f25729a;
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: a */
    public int mo26357a(byte[] bArr, int i, int i2) {
        int b = mo940b();
        if (i2 > b) {
            i2 = b;
        }
        if (i2 > 0) {
            System.arraycopy(this.f25730a, this.f25729a, bArr, i, i2);
            mo943a(i2);
        }
        return i2;
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: a */
    public void mo943a(int i) {
        this.f25729a += i;
    }

    /* renamed from: a */
    public void m946a(byte[] bArr) {
        mo939b(bArr, 0, bArr.length);
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: a  reason: collision with other method in class */
    public void mo26357a(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: a  reason: collision with other method in class */
    public byte[] mo26358a() {
        return this.f25730a;
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: b */
    public int mo940b() {
        return this.f25731b - this.f25729a;
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: b */
    public void mo939b(byte[] bArr, int i, int i2) {
        this.f25730a = bArr;
        this.f25729a = i;
        this.f25731b = i + i2;
    }
}
