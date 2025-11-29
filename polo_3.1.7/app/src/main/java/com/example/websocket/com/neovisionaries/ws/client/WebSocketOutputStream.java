package com.example.websocket.com.neovisionaries.ws.client;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class WebSocketOutputStream extends FilterOutputStream {
    public WebSocketOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    private void writeFrame0(WebSocketFrame webSocketFrame) throws IOException {
        int i2 = 0;
        int i3 = (webSocketFrame.getFin() ? 128 : 0) | (webSocketFrame.getRsv1() ? 64 : 0) | (webSocketFrame.getRsv2() ? 32 : 0);
        if (webSocketFrame.getRsv3()) {
            i2 = 16;
        }
        write((webSocketFrame.getOpcode() & 15) | i3 | i2);
    }

    private void writeFrame1(WebSocketFrame webSocketFrame) throws IOException {
        int payloadLength = webSocketFrame.getPayloadLength();
        write(payloadLength <= 125 ? payloadLength | 128 : payloadLength <= 65535 ? 254 : 255);
    }

    private void writeFrameExtendedPayloadLength(WebSocketFrame webSocketFrame) throws IOException {
        int payloadLength = webSocketFrame.getPayloadLength();
        if (payloadLength > 125) {
            if (payloadLength <= 65535) {
                write((payloadLength >> 8) & 255);
                write(payloadLength & 255);
                return;
            }
            write(0);
            write(0);
            write(0);
            write(0);
            write((payloadLength >> 24) & 255);
            write((payloadLength >> 16) & 255);
            write((payloadLength >> 8) & 255);
            write(payloadLength & 255);
        }
    }

    private void writeFramePayload(WebSocketFrame webSocketFrame, byte[] bArr) throws IOException {
        byte[] payload = webSocketFrame.getPayload();
        if (payload != null) {
            for (int i2 = 0; i2 < payload.length; i2++) {
                write((payload[i2] ^ bArr[i2 % 4]) & 255);
            }
        }
    }

    public void write(String str) throws IOException {
        write(Misc.getBytesUTF8(str));
    }

    public void write(WebSocketFrame webSocketFrame) throws IOException {
        writeFrame0(webSocketFrame);
        writeFrame1(webSocketFrame);
        writeFrameExtendedPayloadLength(webSocketFrame);
        byte[] nextBytes = Misc.nextBytes(4);
        write(nextBytes);
        writeFramePayload(webSocketFrame, nextBytes);
    }
}
