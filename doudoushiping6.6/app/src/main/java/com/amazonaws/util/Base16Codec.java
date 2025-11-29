package com.amazonaws.util;

import com.umeng.commonsdk.proguard.C16075n;

/* loaded from: classes2.dex */
class Base16Codec implements Codec {

    /* renamed from: a */
    private static final int f9123a = 10;

    /* renamed from: b */
    private static final int f9124b = 4;

    /* renamed from: c */
    private static final int f9125c = 87;

    /* renamed from: d */
    private static final int f9126d = 55;

    /* renamed from: e */
    private static final int f9127e = 15;

    /* renamed from: f */
    private final byte[] f9128f = CodecUtils.toBytesDirect("0123456789ABCDEF");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class LazyHolder {

        /* renamed from: a */
        private static final byte[] f9129a = m61985b();

        private LazyHolder() {
        }

        /* renamed from: b */
        private static byte[] m61985b() {
            byte[] bArr = new byte[103];
            for (int i = 0; i <= 102; i++) {
                if (i >= 48 && i <= 57) {
                    bArr[i] = (byte) (i - 48);
                } else if (i >= 65 && i <= 70) {
                    bArr[i] = (byte) (i - 55);
                } else if (i < 97 || i > 102) {
                    bArr[i] = -1;
                } else {
                    bArr[i] = (byte) (i - 87);
                }
            }
            return bArr;
        }
    }

    @Override // com.amazonaws.util.Codec
    /* renamed from: a */
    public byte[] mo61961a(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            byte[] bArr3 = this.f9128f;
            bArr2[i] = bArr3[(b >>> 4) & 15];
            i = i2 + 1;
            bArr2[i2] = bArr3[b & C16075n.f50006m];
        }
        return bArr2;
    }

    @Override // com.amazonaws.util.Codec
    /* renamed from: a */
    public byte[] mo61960a(byte[] bArr, int i) {
        if (i % 2 == 0) {
            byte[] bArr2 = new byte[i / 2];
            int i2 = 0;
            for (int i3 = 0; i3 < bArr2.length; i3++) {
                int i4 = i2 + 1;
                int a = m61987a(bArr[i2]) << 4;
                i2 = i4 + 1;
                bArr2[i3] = (byte) (a | m61987a(bArr[i4]));
            }
            return bArr2;
        }
        throw new IllegalArgumentException("Input is expected to be encoded in multiple of 2 bytes but found: " + i);
    }

    /* renamed from: a */
    protected int m61987a(byte b) {
        byte b2 = LazyHolder.f9129a[b];
        if (b2 > -1) {
            return b2;
        }
        throw new IllegalArgumentException("Invalid base 16 character: '" + ((char) b) + "'");
    }
}
