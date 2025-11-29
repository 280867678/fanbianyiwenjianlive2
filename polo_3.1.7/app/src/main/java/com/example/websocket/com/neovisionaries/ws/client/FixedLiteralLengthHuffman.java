package com.example.websocket.com.neovisionaries.ws.client;

/* loaded from: classes.dex */
public class FixedLiteralLengthHuffman extends Huffman {
    public static final FixedLiteralLengthHuffman INSTANCE = new FixedLiteralLengthHuffman();

    public FixedLiteralLengthHuffman() {
        super(buildCodeLensFromSym());
    }

    public static int[] buildCodeLensFromSym() {
        int[] iArr = new int[288];
        int i2 = 0;
        while (i2 < 144) {
            iArr[i2] = 8;
            i2++;
        }
        while (i2 < 256) {
            iArr[i2] = 9;
            i2++;
        }
        while (i2 < 280) {
            iArr[i2] = 7;
            i2++;
        }
        while (i2 < 288) {
            iArr[i2] = 8;
            i2++;
        }
        return iArr;
    }

    public static FixedLiteralLengthHuffman getInstance() {
        return INSTANCE;
    }
}
