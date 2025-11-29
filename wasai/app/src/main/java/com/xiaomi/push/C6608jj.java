package com.xiaomi.push;

/* renamed from: com.xiaomi.push.jj */
/* loaded from: classes2.dex */
public class C6608jj extends AbstractC6610jl {

    /* renamed from: a */
    private int f25727a;

    /* renamed from: a */
    private C6586it f25728a;

    public C6608jj(int i) {
        this.f25728a = new C6586it(i);
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: a */
    public int mo26357a(byte[] bArr, int i, int i2) {
        byte[] a = this.f25728a.m995a();
        if (i2 > this.f25728a.m996a() - this.f25727a) {
            i2 = this.f25728a.m996a() - this.f25727a;
        }
        if (i2 > 0) {
            System.arraycopy(a, this.f25727a, bArr, i, i2);
            this.f25727a += i2;
        }
        return i2;
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: a  reason: collision with other method in class */
    public void mo26357a(byte[] bArr, int i, int i2) {
        this.f25728a.write(bArr, i, i2);
    }

    /* renamed from: a_ */
    public int m947a_() {
        return this.f25728a.size();
    }
}
