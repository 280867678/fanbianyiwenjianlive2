package com.google.zxing.qrcode.decoder;

enum DataMask$2 extends DataMask {
    boolean isMasked(int i, int i2) {
        return (i & 1) == 0;
    }

    DataMask$2(String str, int i) {
        super(str, i, null);
    }
}
