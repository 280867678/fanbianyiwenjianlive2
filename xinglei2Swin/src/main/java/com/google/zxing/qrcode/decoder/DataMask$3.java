package com.google.zxing.qrcode.decoder;

enum DataMask$3 extends DataMask {
    DataMask$3(String str, int i) {
        super(str, i, null);
    }

    boolean isMasked(int i, int i2) {
        return i2 % 3 == 0;
    }
}
