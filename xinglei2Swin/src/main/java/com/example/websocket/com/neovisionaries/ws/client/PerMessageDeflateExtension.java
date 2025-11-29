package com.example.websocket.com.neovisionaries.ws.client;

import java.util.Map.Entry;

class PerMessageDeflateExtension extends PerMessageCompressionExtension {
    private static final String CLIENT_MAX_WINDOW_BITS = "client_max_window_bits";
    private static final String CLIENT_NO_CONTEXT_TAKEOVER = "client_no_context_takeover";
    private static final byte[] COMPRESSION_TERMINATOR = new byte[]{(byte) 0, (byte) 0, (byte) -1, (byte) -1};
    private static final int INCOMING_SLIDING_WINDOW_MARGIN = 1024;
    private static final int MAX_BITS = 15;
    private static final int MAX_WINDOW_SIZE = 32768;
    private static final int MIN_BITS = 8;
    private static final int MIN_WINDOW_SIZE = 256;
    private static final String SERVER_MAX_WINDOW_BITS = "server_max_window_bits";
    private static final String SERVER_NO_CONTEXT_TAKEOVER = "server_no_context_takeover";
    private boolean mClientNoContextTakeover;
    private int mClientWindowSize = 32768;
    private ByteArray mIncomingSlidingWindow;
    private int mIncomingSlidingWindowBufferSize;
    private boolean mServerNoContextTakeover;
    private int mServerWindowSize = 32768;

    public PerMessageDeflateExtension() {
        super(WebSocketExtension.PERMESSAGE_DEFLATE);
    }

    public PerMessageDeflateExtension(String str) {
        super(str);
    }

    void validate() throws WebSocketException {
        for (Entry entry : getParameters().entrySet()) {
            validateParameter((String) entry.getKey(), (String) entry.getValue());
        }
        this.mIncomingSlidingWindowBufferSize = this.mServerWindowSize + 1024;
    }

    public boolean isServerNoContextTakeover() {
        return this.mServerNoContextTakeover;
    }

    public boolean isClientNoContextTakeover() {
        return this.mClientNoContextTakeover;
    }

    public int getServerWindowSize() {
        return this.mServerWindowSize;
    }

    public int getClientWindowSize() {
        return this.mClientWindowSize;
    }

    private void validateParameter(String str, String str2) throws WebSocketException {
        if (SERVER_NO_CONTEXT_TAKEOVER.equals(str)) {
            this.mServerNoContextTakeover = true;
        } else if (CLIENT_NO_CONTEXT_TAKEOVER.equals(str)) {
            this.mClientNoContextTakeover = true;
        } else if (SERVER_MAX_WINDOW_BITS.equals(str)) {
            this.mServerWindowSize = computeWindowSize(str, str2);
        } else if (CLIENT_MAX_WINDOW_BITS.equals(str)) {
            this.mClientWindowSize = computeWindowSize(str, str2);
        } else {
            WebSocketError webSocketError = WebSocketError.PERMESSAGE_DEFLATE_UNSUPPORTED_PARAMETER;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("permessage-deflate extension contains an unsupported parameter: ");
            stringBuilder.append(str);
            throw new WebSocketException(webSocketError, stringBuilder.toString());
        }
    }

    private int computeWindowSize(String str, String str2) throws WebSocketException {
        str = extractMaxWindowBits(str, str2);
        str2 = 256;
        for (int i = 8; i < str; i++) {
            str2 *= 2;
        }
        return str2;
    }

    private int extractMaxWindowBits(String str, String str2) throws WebSocketException {
        int parseMaxWindowBits = parseMaxWindowBits(str2);
        if (parseMaxWindowBits >= 0) {
            return parseMaxWindowBits;
        }
        throw new WebSocketException(WebSocketError.PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS, String.format("The value of %s parameter of permessage-deflate extension is invalid: %s", new Object[]{str, str2}));
    }

    private int parseMaxWindowBits(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = -1;
        if (r3 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r3 = java.lang.Integer.parseInt(r3);	 Catch:{ NumberFormatException -> 0x0012 }
        r1 = 8;
        if (r3 < r1) goto L_0x0012;
    L_0x000c:
        r1 = 15;
        if (r1 >= r3) goto L_0x0011;
    L_0x0010:
        goto L_0x0012;
    L_0x0011:
        return r3;
    L_0x0012:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.websocket.com.neovisionaries.ws.client.PerMessageDeflateExtension.parseMaxWindowBits(java.lang.String):int");
    }

    protected byte[] decompress(byte[] bArr) throws WebSocketException {
        ByteArray byteArray = new ByteArray(bArr.length + COMPRESSION_TERMINATOR.length);
        byteArray.put(bArr);
        byteArray.put(COMPRESSION_TERMINATOR);
        if (this.mIncomingSlidingWindow == null) {
            this.mIncomingSlidingWindow = new ByteArray(this.mIncomingSlidingWindowBufferSize);
        }
        bArr = this.mIncomingSlidingWindow.length();
        try {
            DeflateDecompressor.decompress(byteArray, this.mIncomingSlidingWindow);
            bArr = this.mIncomingSlidingWindow.toBytes(bArr);
            this.mIncomingSlidingWindow.shrink(this.mIncomingSlidingWindowBufferSize);
            if (this.mServerNoContextTakeover) {
                this.mIncomingSlidingWindow.clear();
            }
            return bArr;
        } catch (byte[] bArr2) {
            throw new WebSocketException(WebSocketError.DECOMPRESSION_ERROR, String.format("Failed to decompress the message: %s", new Object[]{bArr2.getMessage()}), bArr2);
        }
    }

    protected byte[] compress(byte[] bArr) throws WebSocketException {
        if (!canCompress(bArr)) {
            return bArr;
        }
        try {
            return adjustCompressedData(DeflateCompressor.compress(bArr));
        } catch (byte[] bArr2) {
            throw new WebSocketException(WebSocketError.COMPRESSION_ERROR, String.format("Failed to compress the message: %s", new Object[]{bArr2.getMessage()}), bArr2);
        }
    }

    private boolean canCompress(byte[] bArr) {
        int i = this.mClientWindowSize;
        return (i != 32768 && bArr.length >= i) ? null : true;
    }

    private static byte[] adjustCompressedData(byte[] bArr) throws FormatException {
        ByteArray byteArray = new ByteArray(bArr.length + 1);
        byteArray.put(bArr);
        bArr = new int[1];
        boolean[] zArr = new boolean[1];
        while (skipBlock(byteArray, bArr, zArr)) {
        }
        if (zArr[0]) {
            return byteArray.toBytes(0, (((bArr[0] - 1) / 8) + 1) - 4);
        }
        appendEmptyBlock(byteArray, bArr);
        return byteArray.toBytes(0, ((bArr[0] - 1) / 8) + 1);
    }

    private static void appendEmptyBlock(ByteArray byteArray, int[] iArr) {
        int i = iArr[0] % 8;
        if (i == 0 || i == 6 || i == 7) {
            byteArray.put(0);
        }
        iArr[0] = iArr[0] + 3;
    }

    private static boolean skipBlock(ByteArray byteArray, int[] iArr, boolean[] zArr) throws FormatException {
        Object obj;
        int readBit = byteArray.readBit(iArr);
        if (readBit != 0) {
            byteArray.clearBit(iArr[0] - 1);
        }
        int readBits = byteArray.readBits(iArr, 2);
        if (readBits != 0) {
            if (readBits == 1) {
                skipFixedBlock(byteArray, iArr);
            } else if (readBits == 2) {
                skipDynamicBlock(byteArray, iArr);
            } else {
                throw new FormatException(String.format("[%s] Bad compression type '11' at the bit index '%d'.", new Object[]{PerMessageDeflateExtension.class.getSimpleName(), Integer.valueOf(iArr[0])}));
            }
        } else if (skipPlainBlock(byteArray, iArr) == 0) {
            obj = 1;
            if (byteArray.length() <= iArr[0] / 8) {
                readBit = 1;
            }
            if (!(readBit == 0 || r3 == null)) {
                zArr[0] = true;
            }
            return readBit ^ 1;
        }
        obj = null;
        if (byteArray.length() <= iArr[0] / 8) {
            readBit = 1;
        }
        zArr[0] = true;
        return readBit ^ 1;
    }

    private static int skipPlainBlock(ByteArray byteArray, int[] iArr) {
        int i = ((iArr[0] + 7) & -8) / 8;
        int i2 = (byteArray.get(i) & 255) + ((byteArray.get(i + 1) & 255) * 256);
        iArr[0] = ((i + 4) + i2) * 8;
        return i2;
    }

    private static void skipFixedBlock(ByteArray byteArray, int[] iArr) throws FormatException {
        skipData(byteArray, iArr, FixedLiteralLengthHuffman.getInstance(), FixedDistanceHuffman.getInstance());
    }

    private static void skipDynamicBlock(ByteArray byteArray, int[] iArr) throws FormatException {
        Huffman[] huffmanArr = new Huffman[2];
        DeflateUtil.readDynamicTables(byteArray, iArr, huffmanArr);
        skipData(byteArray, iArr, huffmanArr[0], huffmanArr[1]);
    }

    private static void skipData(ByteArray byteArray, int[] iArr, Huffman huffman, Huffman huffman2) throws FormatException {
        while (true) {
            int readSym = huffman.readSym(byteArray, iArr);
            if (readSym != 256) {
                if (readSym < 0 || readSym > 255) {
                    DeflateUtil.readLength(byteArray, iArr, readSym);
                    DeflateUtil.readDistance(byteArray, iArr, huffman2);
                }
            } else {
                return;
            }
        }
    }
}
