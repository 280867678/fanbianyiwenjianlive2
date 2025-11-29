package com.google.zxing.qrcode.decoder;

enum DataMask$5 extends DataMask {
    DataMask$5(String str, int i) {
        super(str, i, null);
    }

    boolean isMasked(int i, int i2) {
        return (((i / 2) + (i2 / 3)) & 1) == 0;
    }
}
