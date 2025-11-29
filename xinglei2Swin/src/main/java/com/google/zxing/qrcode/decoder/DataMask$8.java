package com.google.zxing.qrcode.decoder;

enum DataMask$8 extends DataMask {
    DataMask$8(String str, int i) {
        super(str, i, null);
    }

    boolean isMasked(int i, int i2) {
        return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
    }
}
