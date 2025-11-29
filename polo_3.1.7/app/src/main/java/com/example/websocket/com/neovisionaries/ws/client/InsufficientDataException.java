package com.example.websocket.com.neovisionaries.ws.client;

/* loaded from: classes.dex */
public class InsufficientDataException extends WebSocketException {
    public static final long serialVersionUID = 1;
    public final int mReadByteCount;
    public final int mRequestedByteCount;

    public InsufficientDataException(int i2, int i3) {
        super(WebSocketError.INSUFFICENT_DATA, "The end of the stream has been reached unexpectedly.");
        this.mRequestedByteCount = i2;
        this.mReadByteCount = i3;
    }

    public int getReadByteCount() {
        return this.mReadByteCount;
    }

    public int getRequestedByteCount() {
        return this.mRequestedByteCount;
    }
}
