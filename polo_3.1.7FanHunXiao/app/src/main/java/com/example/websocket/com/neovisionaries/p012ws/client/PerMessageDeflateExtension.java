package com.example.websocket.com.neovisionaries.p012ws.client;

import com.flurry.android.Constants;
import java.util.Map;

/* renamed from: com.example.websocket.com.neovisionaries.ws.client.PerMessageDeflateExtension */
/* loaded from: classes.dex */
public class PerMessageDeflateExtension extends PerMessageCompressionExtension {
    public static final String CLIENT_MAX_WINDOW_BITS = "client_max_window_bits";
    public static final String CLIENT_NO_CONTEXT_TAKEOVER = "client_no_context_takeover";
    public static final byte[] COMPRESSION_TERMINATOR = {0, 0, -1, -1};
    public static final int INCOMING_SLIDING_WINDOW_MARGIN = 1024;
    public static final int MAX_BITS = 15;
    public static final int MAX_WINDOW_SIZE = 32768;
    public static final int MIN_BITS = 8;
    public static final int MIN_WINDOW_SIZE = 256;
    public static final String SERVER_MAX_WINDOW_BITS = "server_max_window_bits";
    public static final String SERVER_NO_CONTEXT_TAKEOVER = "server_no_context_takeover";
    public boolean mClientNoContextTakeover;
    public ByteArray mIncomingSlidingWindow;
    public int mIncomingSlidingWindowBufferSize;
    public boolean mServerNoContextTakeover;
    public int mServerWindowSize = 32768;
    public int mClientWindowSize = 32768;

    public PerMessageDeflateExtension() {
        super(WebSocketExtension.PERMESSAGE_DEFLATE);
    }

    public static byte[] adjustCompressedData(byte[] bArr) throws FormatException {
        ByteArray byteArray = new ByteArray(bArr.length + 1);
        byteArray.put(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
        } while (skipBlock(byteArray, iArr, zArr));
        if (zArr[0]) {
            return byteArray.toBytes(0, (((iArr[0] - 1) / 8) + 1) - 4);
        }
        appendEmptyBlock(byteArray, iArr);
        return byteArray.toBytes(0, ((iArr[0] - 1) / 8) + 1);
    }

    public static void appendEmptyBlock(ByteArray byteArray, int[] iArr) {
        int i = iArr[0] % 8;
        if (i == 0 || i == 6 || i == 7) {
            byteArray.put(0);
        }
        iArr[0] = iArr[0] + 3;
    }

    private boolean canCompress(byte[] bArr) {
        int i = this.mClientWindowSize;
        return i == 32768 || bArr.length < i;
    }

    private int computeWindowSize(String str, String str2) throws WebSocketException {
        int extractMaxWindowBits = extractMaxWindowBits(str, str2);
        int i = 256;
        for (int i2 = 8; i2 < extractMaxWindowBits; i2++) {
            i *= 2;
        }
        return i;
    }

    private int extractMaxWindowBits(String str, String str2) throws WebSocketException {
        int parseMaxWindowBits = parseMaxWindowBits(str2);
        if (parseMaxWindowBits >= 0) {
            return parseMaxWindowBits;
        }
        throw new WebSocketException(WebSocketError.PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS, String.format("The value of %s parameter of permessage-deflate extension is invalid: %s", str, str2));
    }

    private int parseMaxWindowBits(String str) {
        int parseInt;
        if (str == null) {
            return -1;
        }
        try {
            parseInt = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        if (parseInt < 8 || 15 < parseInt) {
            return -1;
        }
        return parseInt;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean skipBlock(com.example.websocket.com.neovisionaries.p012ws.client.ByteArray r5, int[] r6, boolean[] r7) throws com.example.websocket.com.neovisionaries.p012ws.client.FormatException {
        /*
            boolean r0 = r5.readBit(r6)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x000e
            r3 = r6[r2]
            int r3 = r3 - r1
            r5.clearBit(r3)
        L_0x000e:
            r3 = 2
            int r4 = r5.readBits(r6, r3)
            if (r4 == 0) goto L_0x0040
            if (r4 == r1) goto L_0x003b
            if (r4 != r3) goto L_0x001d
            skipDynamicBlock(r5, r6)
            goto L_0x003e
        L_0x001d:
            java.lang.Object[] r5 = new java.lang.Object[r3]
            java.lang.Class<com.example.websocket.com.neovisionaries.ws.client.PerMessageDeflateExtension> r7 = com.example.websocket.com.neovisionaries.p012ws.client.PerMessageDeflateExtension.class
            java.lang.String r7 = r7.getSimpleName()
            r5[r2] = r7
            r6 = r6[r2]
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r1] = r6
            java.lang.String r6 = "[%s] Bad compression type '11' at the bit index '%d'."
            java.lang.String r5 = java.lang.String.format(r6, r5)
            com.example.websocket.com.neovisionaries.ws.client.FormatException r6 = new com.example.websocket.com.neovisionaries.ws.client.FormatException
            r6.<init>(r5)
            throw r6
        L_0x003b:
            skipFixedBlock(r5, r6)
        L_0x003e:
            r3 = 0
            goto L_0x0047
        L_0x0040:
            int r3 = skipPlainBlock(r5, r6)
            if (r3 != 0) goto L_0x003e
            r3 = 1
        L_0x0047:
            int r5 = r5.length()
            r6 = r6[r2]
            int r6 = r6 / 8
            if (r5 > r6) goto L_0x0052
            r0 = 1
        L_0x0052:
            if (r0 == 0) goto L_0x0058
            if (r3 == 0) goto L_0x0058
            r7[r2] = r1
        L_0x0058:
            r5 = r0 ^ 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.websocket.com.neovisionaries.p012ws.client.PerMessageDeflateExtension.skipBlock(com.example.websocket.com.neovisionaries.ws.client.ByteArray, int[], boolean[]):boolean");
    }

    public static void skipData(ByteArray byteArray, int[] iArr, Huffman huffman, Huffman huffman2) throws FormatException {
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

    public static void skipDynamicBlock(ByteArray byteArray, int[] iArr) throws FormatException {
        Huffman[] huffmanArr = new Huffman[2];
        DeflateUtil.readDynamicTables(byteArray, iArr, huffmanArr);
        skipData(byteArray, iArr, huffmanArr[0], huffmanArr[1]);
    }

    public static void skipFixedBlock(ByteArray byteArray, int[] iArr) throws FormatException {
        skipData(byteArray, iArr, FixedLiteralLengthHuffman.getInstance(), FixedDistanceHuffman.getInstance());
    }

    public static int skipPlainBlock(ByteArray byteArray, int[] iArr) {
        int i = ((iArr[0] + 7) & (-8)) / 8;
        int i2 = (byteArray.get(i) & Constants.UNKNOWN) + ((byteArray.get(i + 1) & Constants.UNKNOWN) * 256);
        iArr[0] = (i + 4 + i2) * 8;
        return i2;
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
            throw new WebSocketException(webSocketError, "permessage-deflate extension contains an unsupported parameter: " + str);
        }
    }

    @Override // com.example.websocket.com.neovisionaries.p012ws.client.PerMessageCompressionExtension
    public byte[] compress(byte[] bArr) throws WebSocketException {
        if (!canCompress(bArr)) {
            return bArr;
        }
        try {
            return adjustCompressedData(DeflateCompressor.compress(bArr));
        } catch (Exception e) {
            throw new WebSocketException(WebSocketError.COMPRESSION_ERROR, String.format("Failed to compress the message: %s", e.getMessage()), e);
        }
    }

    @Override // com.example.websocket.com.neovisionaries.p012ws.client.PerMessageCompressionExtension
    public byte[] decompress(byte[] bArr) throws WebSocketException {
        ByteArray byteArray = new ByteArray(bArr.length + COMPRESSION_TERMINATOR.length);
        byteArray.put(bArr);
        byteArray.put(COMPRESSION_TERMINATOR);
        if (this.mIncomingSlidingWindow == null) {
            this.mIncomingSlidingWindow = new ByteArray(this.mIncomingSlidingWindowBufferSize);
        }
        int length = this.mIncomingSlidingWindow.length();
        try {
            DeflateDecompressor.decompress(byteArray, this.mIncomingSlidingWindow);
            byte[] bytes = this.mIncomingSlidingWindow.toBytes(length);
            this.mIncomingSlidingWindow.shrink(this.mIncomingSlidingWindowBufferSize);
            if (this.mServerNoContextTakeover) {
                this.mIncomingSlidingWindow.clear();
            }
            return bytes;
        } catch (Exception e) {
            throw new WebSocketException(WebSocketError.DECOMPRESSION_ERROR, String.format("Failed to decompress the message: %s", e.getMessage()), e);
        }
    }

    public int getClientWindowSize() {
        return this.mClientWindowSize;
    }

    public int getServerWindowSize() {
        return this.mServerWindowSize;
    }

    public boolean isClientNoContextTakeover() {
        return this.mClientNoContextTakeover;
    }

    public boolean isServerNoContextTakeover() {
        return this.mServerNoContextTakeover;
    }

    @Override // com.example.websocket.com.neovisionaries.p012ws.client.WebSocketExtension
    public void validate() throws WebSocketException {
        for (Map.Entry<String, String> entry : getParameters().entrySet()) {
            validateParameter(entry.getKey(), entry.getValue());
        }
        this.mIncomingSlidingWindowBufferSize = this.mServerWindowSize + 1024;
    }

    public PerMessageDeflateExtension(String str) {
        super(str);
    }
}
