package com.example.websocket.com.neovisionaries.p030ws.client;

/* renamed from: com.example.websocket.com.neovisionaries.ws.client.CounterPayloadGenerator */
/* loaded from: classes6.dex */
class CounterPayloadGenerator implements PayloadGenerator {
    private long mCount;

    @Override // com.example.websocket.com.neovisionaries.p030ws.client.PayloadGenerator
    public byte[] generate() {
        return Misc.getBytesUTF8(String.valueOf(increment()));
    }

    private long increment() {
        this.mCount = Math.max(this.mCount + 1, 1L);
        return this.mCount;
    }
}
