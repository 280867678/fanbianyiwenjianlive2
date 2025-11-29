package com.xiaomi.push;

/* renamed from: com.xiaomi.push.a */
/* loaded from: classes5.dex */
public final class C16774a {

    /* renamed from: a */
    public static final C16774a f52700a = new C16774a(new byte[0]);

    /* renamed from: b */
    private final byte[] f52701b;

    /* renamed from: c */
    private volatile int f52702c = 0;

    private C16774a(byte[] bArr) {
        this.f52701b = bArr;
    }

    /* renamed from: a */
    public static C16774a m21467a(byte[] bArr) {
        return m21466a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static C16774a m21466a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C16774a(bArr2);
    }

    /* renamed from: a */
    public int m21468a() {
        return this.f52701b.length;
    }

    /* renamed from: b */
    public byte[] m21465b() {
        byte[] bArr = this.f52701b;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C16774a)) {
            return false;
        }
        byte[] bArr = this.f52701b;
        int length = bArr.length;
        byte[] bArr2 = ((C16774a) obj).f52701b;
        if (length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = this.f52702c;
        if (i == 0) {
            byte[] bArr = this.f52701b;
            int length = bArr.length;
            for (byte b : bArr) {
                length = (length * 31) + b;
            }
            i = length == 0 ? 1 : length;
            this.f52702c = i;
        }
        return i;
    }
}
