package com.amazonaws.util;

/* loaded from: classes2.dex */
class Base16Codec implements Codec {
    private final byte[] alpahbets = CodecUtils.toBytesDirect("0123456789ABCDEF");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class LazyHolder {
        private static final byte[] DECODED = decodeTable();

        private static byte[] decodeTable() {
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

    public byte[] encode(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length * 2];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            byte[] bArr3 = this.alpahbets;
            bArr2[i] = bArr3[(b2 >>> 4) & 15];
            i = i2 + 1;
            bArr2[i2] = bArr3[b2 & 15];
        }
        return bArr2;
    }

    public byte[] decode(byte[] bArr, int i) {
        if (i % 2 == 0) {
            byte[] bArr2 = new byte[i / 2];
            int i2 = 0;
            for (int i3 = 0; i3 < bArr2.length; i3++) {
                int i4 = i2 + 1;
                int pos = pos(bArr[i2]) << 4;
                i2 = i4 + 1;
                bArr2[i3] = (byte) (pos | pos(bArr[i4]));
            }
            return bArr2;
        }
        throw new IllegalArgumentException("Input is expected to be encoded in multiple of 2 bytes but found: " + i);
    }

    protected int pos(byte b2) {
        byte b3 = LazyHolder.DECODED[b2];
        if (b3 > -1) {
            return b3;
        }
        throw new IllegalArgumentException("Invalid base 16 character: '" + ((char) b2) + "'");
    }
}
