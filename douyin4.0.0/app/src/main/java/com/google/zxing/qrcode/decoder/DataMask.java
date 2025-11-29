package com.google.zxing.qrcode.decoder;

import com.google.zxing.common.BitMatrix;

/* renamed from: com.google.zxing.qrcode.decoder.c */
/* loaded from: classes2.dex */
enum DataMask {
    DATA_MASK_000 { // from class: com.google.zxing.qrcode.decoder.c.1
        @Override // com.google.zxing.qrcode.decoder.DataMask
        /* renamed from: a */
        boolean mo14905a(int i, int i2) {
            return ((i + i2) & 1) == 0;
        }
    },
    DATA_MASK_001 { // from class: com.google.zxing.qrcode.decoder.c.2
        @Override // com.google.zxing.qrcode.decoder.DataMask
        /* renamed from: a */
        boolean mo14905a(int i, int i2) {
            return (i & 1) == 0;
        }
    },
    DATA_MASK_010 { // from class: com.google.zxing.qrcode.decoder.c.3
        @Override // com.google.zxing.qrcode.decoder.DataMask
        /* renamed from: a */
        boolean mo14905a(int i, int i2) {
            return i2 % 3 == 0;
        }
    },
    DATA_MASK_011 { // from class: com.google.zxing.qrcode.decoder.c.4
        @Override // com.google.zxing.qrcode.decoder.DataMask
        /* renamed from: a */
        boolean mo14905a(int i, int i2) {
            return (i + i2) % 3 == 0;
        }
    },
    DATA_MASK_100 { // from class: com.google.zxing.qrcode.decoder.c.5
        @Override // com.google.zxing.qrcode.decoder.DataMask
        /* renamed from: a */
        boolean mo14905a(int i, int i2) {
            return (((i / 2) + (i2 / 3)) & 1) == 0;
        }
    },
    DATA_MASK_101 { // from class: com.google.zxing.qrcode.decoder.c.6
        @Override // com.google.zxing.qrcode.decoder.DataMask
        /* renamed from: a */
        boolean mo14905a(int i, int i2) {
            return (i * i2) % 6 == 0;
        }
    },
    DATA_MASK_110 { // from class: com.google.zxing.qrcode.decoder.c.7
        @Override // com.google.zxing.qrcode.decoder.DataMask
        /* renamed from: a */
        boolean mo14905a(int i, int i2) {
            return (i * i2) % 6 < 3;
        }
    },
    DATA_MASK_111 { // from class: com.google.zxing.qrcode.decoder.c.8
        @Override // com.google.zxing.qrcode.decoder.DataMask
        /* renamed from: a */
        boolean mo14905a(int i, int i2) {
            return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
        }
    };

    /* renamed from: a */
    abstract boolean mo14905a(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m14906a(BitMatrix bVar, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                if (mo14905a(i2, i3)) {
                    bVar.m15674d(i3, i2);
                }
            }
        }
    }
}
