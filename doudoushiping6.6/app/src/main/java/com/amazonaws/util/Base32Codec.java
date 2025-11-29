package com.amazonaws.util;

/* loaded from: classes2.dex */
class Base32Codec extends AbstractBase32Codec {

    /* renamed from: a */
    private static final int f9132a = 26;

    /* renamed from: b */
    private static final int f9133b = 24;

    /* loaded from: classes2.dex */
    private static class LazyHolder {

        /* renamed from: a */
        private static final byte[] f9134a = m61981b();

        private LazyHolder() {
        }

        /* renamed from: b */
        private static byte[] m61981b() {
            byte[] bArr = new byte[123];
            for (int i = 0; i <= 122; i++) {
                if (i >= 65 && i <= 90) {
                    bArr[i] = (byte) (i - 65);
                } else if (i >= 50 && i <= 55) {
                    bArr[i] = (byte) (i - 24);
                } else if (i < 97 || i > 122) {
                    bArr[i] = -1;
                } else {
                    bArr[i] = (byte) (i - 97);
                }
            }
            return bArr;
        }
    }

    /* renamed from: a */
    private static byte[] m61984a() {
        return CodecUtils.toBytesDirect("ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Base32Codec() {
        super(m61984a());
    }

    @Override // com.amazonaws.util.AbstractBase32Codec
    /* renamed from: a */
    protected int mo61983a(byte b) {
        byte b2 = LazyHolder.f9134a[b];
        if (b2 > -1) {
            return b2;
        }
        throw new IllegalArgumentException("Invalid base 32 character: '" + ((char) b) + "'");
    }
}
