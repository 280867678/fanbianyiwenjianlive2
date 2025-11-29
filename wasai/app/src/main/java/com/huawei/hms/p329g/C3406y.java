package com.huawei.hms.p329g;

/* renamed from: com.huawei.hms.g.y */
/* loaded from: classes.dex */
public class C3406y {

    /* renamed from: a */
    private byte[] f16001a;

    /* renamed from: b */
    private int f16002b;

    /* renamed from: c */
    private int f16003c;

    public C3406y() {
        this.f16001a = null;
        this.f16002b = 1024;
        this.f16003c = 0;
        this.f16001a = new byte[this.f16002b];
    }

    public C3406y(int i) {
        this.f16001a = null;
        this.f16002b = 1024;
        this.f16003c = 0;
        this.f16002b = i;
        this.f16001a = new byte[i];
    }

    /* renamed from: a */
    public int m8342a() {
        return this.f16003c;
    }

    /* renamed from: a */
    public void m8341a(byte[] bArr, int i) {
        if (i > 0) {
            byte[] bArr2 = this.f16001a;
            int length = bArr2.length;
            int i2 = this.f16003c;
            if (length - i2 >= i) {
                System.arraycopy(bArr, 0, bArr2, i2, i);
            } else {
                byte[] bArr3 = new byte[(bArr2.length + i) << 1];
                System.arraycopy(bArr2, 0, bArr3, 0, i2);
                System.arraycopy(bArr, 0, bArr3, this.f16003c, i);
                this.f16001a = bArr3;
            }
            this.f16003c += i;
        }
    }

    /* renamed from: b */
    public byte[] m8340b() {
        int i = this.f16003c;
        if (i <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f16001a, 0, bArr, 0, i);
        return bArr;
    }
}
