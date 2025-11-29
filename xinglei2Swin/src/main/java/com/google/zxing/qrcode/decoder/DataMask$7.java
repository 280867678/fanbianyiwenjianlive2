package com.google.zxing.qrcode.decoder;

enum DataMask$7 extends DataMask {
    DataMask$7(String str, int i) {
        super(str, i, null);
    }

    boolean isMasked(int i, int i2) {
        return (i * i2) % 6 < 3;
    }
}
