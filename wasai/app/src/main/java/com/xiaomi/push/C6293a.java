package com.xiaomi.push;

/* renamed from: com.xiaomi.push.a */
/* loaded from: classes2.dex */
public final class C6293a {

    /* renamed from: a */
    public static final C6293a f23975a = new C6293a(new byte[0]);

    /* renamed from: a */
    private volatile int f23976a = 0;

    /* renamed from: a */
    private final byte[] f23977a;

    private C6293a(byte[] bArr) {
        this.f23977a = bArr;
    }

    /* renamed from: a */
    public static C6293a m2707a(byte[] bArr) {
        return m2706a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static C6293a m2706a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C6293a(bArr2);
    }

    /* renamed from: a */
    public int m2709a() {
        return this.f23977a.length;
    }

    /* renamed from: a */
    public byte[] m2708a() {
        byte[] bArr = this.f23977a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6293a)) {
            return false;
        }
        byte[] bArr = this.f23977a;
        int length = bArr.length;
        byte[] bArr2 = ((C6293a) obj).f23977a;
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
        int i = this.f23976a;
        if (i == 0) {
            byte[] bArr = this.f23977a;
            int length = bArr.length;
            for (byte b : bArr) {
                length = (length * 31) + b;
            }
            i = length == 0 ? 1 : length;
            this.f23976a = i;
        }
        return i;
    }
}
