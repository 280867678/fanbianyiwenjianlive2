package com.example.websocket.com.neovisionaries.p012ws.client;

/* renamed from: com.example.websocket.com.neovisionaries.ws.client.PerMessageCompressionExtension */
/* loaded from: classes.dex */
public abstract class PerMessageCompressionExtension extends WebSocketExtension {
    public PerMessageCompressionExtension(String str) {
        super(str);
    }

    public abstract byte[] compress(byte[] bArr) throws WebSocketException;

    public abstract byte[] decompress(byte[] bArr) throws WebSocketException;

    public PerMessageCompressionExtension(WebSocketExtension webSocketExtension) {
        super(webSocketExtension);
    }
}
