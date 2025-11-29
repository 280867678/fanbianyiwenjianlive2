package com.google.zxing.qrcode.decoder;

enum DataMask$1 extends DataMask {
    boolean isMasked(int i, int i2) {
        return ((i + i2) & 1) == 0;
    }

    DataMask$1(String str, int i) {
        super(str, i, null);
    }
}
