package com.example.websocket.com.neovisionaries.ws.client;

/* access modifiers changed from: package-private */
public abstract class PerMessageCompressionExtension extends WebSocketExtension {
    /* access modifiers changed from: protected */
    public abstract byte[] compress(byte[] bArr) throws WebSocketException;

    /* access modifiers changed from: protected */
    public abstract byte[] decompress(byte[] bArr) throws WebSocketException;

    public PerMessageCompressionExtension(String str) {
        super(str);
    }

    public PerMessageCompressionExtension(WebSocketExtension webSocketExtension) {
        super(webSocketExtension);
    }
}
