package com.example.websocket.com.neovisionaries.p030ws.client;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import org.eclipse.jetty.http.HttpTokens;

/* renamed from: com.example.websocket.com.neovisionaries.ws.client.WebSocketInputStream */
/* loaded from: classes7.dex */
class WebSocketInputStream extends FilterInputStream {
    public WebSocketInputStream(InputStream inputStream) {
        super(inputStream);
    }

    public String readLine() throws IOException {
        return Misc.readLine(this, "UTF-8");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WebSocketFrame readFrame() throws IOException, WebSocketException {
        int i;
        byte b;
        byte[] bArr = new byte[8];
        try {
            readBytes(bArr, 2);
            boolean z = (bArr[0] & ByteCompanionObject.MIN_VALUE) != 0;
            boolean z2 = (bArr[0] & 64) != 0;
            boolean z3 = (bArr[0] & HttpTokens.SPACE) != 0;
            boolean z4 = (bArr[0] & 16) != 0;
            int i2 = bArr[0] & 15;
            boolean z5 = (bArr[1] & ByteCompanionObject.MIN_VALUE) != 0;
            long j = bArr[1] & ByteCompanionObject.MAX_VALUE;
            if (j == 126) {
                readBytes(bArr, 2);
                i = (bArr[0] & UByte.MAX_VALUE) << 8;
                b = bArr[1];
            } else {
                if (j == 127) {
                    readBytes(bArr, 8);
                    if ((bArr[0] & ByteCompanionObject.MIN_VALUE) == 0) {
                        i = ((bArr[6] & UByte.MAX_VALUE) << 8) | ((bArr[2] & UByte.MAX_VALUE) << 40) | ((bArr[0] & UByte.MAX_VALUE) << 56) | ((bArr[1] & UByte.MAX_VALUE) << 48) | ((bArr[3] & UByte.MAX_VALUE) << 32) | ((bArr[4] & UByte.MAX_VALUE) << 24) | ((bArr[5] & UByte.MAX_VALUE) << 16);
                        b = bArr[7];
                    } else {
                        throw new WebSocketException(WebSocketError.INVALID_PAYLOAD_LENGTH, "The payload length of a frame is invalid.");
                    }
                }
                byte[] bArr2 = null;
                if (z5) {
                    bArr2 = new byte[4];
                    readBytes(bArr2, 4);
                }
                if (2147483647L < j) {
                    return new WebSocketFrame().setFin(z).setRsv1(z2).setRsv2(z3).setRsv3(z4).setOpcode(i2).setMask(z5).setPayload(readPayload(j, z5, bArr2));
                }
                skipQuietly(j);
                throw new WebSocketException(WebSocketError.TOO_LONG_PAYLOAD, "The payload length of a frame exceeds the maximum array size in Java.");
            }
            j = i | (b & UByte.MAX_VALUE);
            byte[] bArr22 = null;
            if (z5) {
            }
            if (2147483647L < j) {
            }
        } catch (InsufficientDataException e) {
            if (e.getReadByteCount() == 0) {
                throw new NoMoreFrameException();
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void readBytes(byte[] bArr, int i) throws IOException, WebSocketException {
        int i2 = 0;
        while (i2 < i) {
            int read = read(bArr, i2, i - i2);
            if (read > 0) {
                i2 += read;
            } else {
                throw new InsufficientDataException(i, i2);
            }
        }
    }

    private void skipQuietly(long j) {
        try {
            skip(j);
        } catch (IOException unused) {
        }
    }

    private byte[] readPayload(long j, boolean z, byte[] bArr) throws IOException, WebSocketException {
        if (j == 0) {
            return null;
        }
        try {
            byte[] bArr2 = new byte[(int) j];
            readBytes(bArr2, bArr2.length);
            if (z) {
                WebSocketFrame.mask(bArr, bArr2);
            }
            return bArr2;
        } catch (OutOfMemoryError e) {
            skipQuietly(j);
            WebSocketError webSocketError = WebSocketError.INSUFFICIENT_MEMORY_FOR_PAYLOAD;
            throw new WebSocketException(webSocketError, "OutOfMemoryError occurred during a trial to allocate a memory area for a frame's payload: " + e.getMessage(), e);
        }
    }
}
