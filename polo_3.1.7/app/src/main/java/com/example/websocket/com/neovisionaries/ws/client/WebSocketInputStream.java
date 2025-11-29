package com.example.websocket.com.neovisionaries.ws.client;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class WebSocketInputStream extends FilterInputStream {
    public WebSocketInputStream(InputStream inputStream) {
        super(inputStream);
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
        } catch (OutOfMemoryError e2) {
            skipQuietly(j);
            WebSocketError webSocketError = WebSocketError.INSUFFICIENT_MEMORY_FOR_PAYLOAD;
            throw new WebSocketException(webSocketError, "OutOfMemoryError occurred during a trial to allocate a memory area for a frame's payload: " + e2.getMessage(), e2);
        }
    }

    private void skipQuietly(long j) {
        try {
            skip(j);
        } catch (IOException unused) {
        }
    }

    public void readBytes(byte[] bArr, int i2) throws IOException, WebSocketException {
        int i3 = 0;
        while (i3 < i2) {
            int read = read(bArr, i3, i2 - i3);
            if (read > 0) {
                i3 += read;
            } else {
                throw new InsufficientDataException(i2, i3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.example.websocket.com.neovisionaries.ws.client.WebSocketFrame readFrame() throws java.io.IOException, com.example.websocket.com.neovisionaries.ws.client.WebSocketException {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.websocket.com.neovisionaries.ws.client.WebSocketInputStream.readFrame():com.example.websocket.com.neovisionaries.ws.client.WebSocketFrame");
    }

    public String readLine() throws IOException {
        return Misc.readLine(this, "UTF-8");
    }
}
