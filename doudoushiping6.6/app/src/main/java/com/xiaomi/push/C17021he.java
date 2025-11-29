package com.xiaomi.push;

/* renamed from: com.xiaomi.push.he */
/* loaded from: classes5.dex */
public class C17021he extends AbstractC17061ir {

    /* renamed from: a */
    private C17005gs f53546a;

    /* renamed from: b */
    private int f53547b;

    public C17021he(int i) {
        this.f53546a = new C17005gs(i);
    }

    /* renamed from: G_ */
    public int m20310G_() {
        return this.f53546a.size();
    }

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: a */
    public int mo19716a(byte[] bArr, int i, int i2) {
        byte[] a = this.f53546a.m20322a();
        if (i2 > this.f53546a.m20321b() - this.f53547b) {
            i2 = this.f53546a.m20321b() - this.f53547b;
        }
        if (i2 > 0) {
            System.arraycopy(a, this.f53547b, bArr, i, i2);
            this.f53547b += i2;
        }
        return i2;
    }

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: b */
    public void mo19714b(byte[] bArr, int i, int i2) {
        this.f53546a.write(bArr, i, i2);
    }
}
