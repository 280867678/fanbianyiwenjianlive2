package com.example.websocket.com.neovisionaries.ws.client;

/* loaded from: classes.dex */
public class FixedDistanceHuffman extends Huffman {
    public static final FixedDistanceHuffman INSTANCE = new FixedDistanceHuffman();

    public FixedDistanceHuffman() {
        super(buildCodeLensFromSym());
    }

    public static int[] buildCodeLensFromSym() {
        int[] iArr = new int[32];
        for (int i2 = 0; i2 < 32; i2++) {
            iArr[i2] = 5;
        }
        return iArr;
    }

    public static FixedDistanceHuffman getInstance() {
        return INSTANCE;
    }
}
