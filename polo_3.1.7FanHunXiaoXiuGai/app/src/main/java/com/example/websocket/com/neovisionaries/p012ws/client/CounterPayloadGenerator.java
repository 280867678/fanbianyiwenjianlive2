package com.example.websocket.com.neovisionaries.p012ws.client;

/* renamed from: com.example.websocket.com.neovisionaries.ws.client.CounterPayloadGenerator */
/* loaded from: classes.dex */
public class CounterPayloadGenerator implements PayloadGenerator {
    public long mCount;

    private long increment() {
        this.mCount = Math.max(this.mCount + 1, 1L);
        return this.mCount;
    }

    @Override // com.example.websocket.com.neovisionaries.p012ws.client.PayloadGenerator
    public byte[] generate() {
        return Misc.getBytesUTF8(String.valueOf(increment()));
    }
}
