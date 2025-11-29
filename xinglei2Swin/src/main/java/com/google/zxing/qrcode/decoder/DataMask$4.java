package com.google.zxing.qrcode.decoder;

enum DataMask$4 extends DataMask {
    DataMask$4(String str, int i) {
        super(str, i, null);
    }

    boolean isMasked(int i, int i2) {
        return (i + i2) % 3 == 0;
    }
}
