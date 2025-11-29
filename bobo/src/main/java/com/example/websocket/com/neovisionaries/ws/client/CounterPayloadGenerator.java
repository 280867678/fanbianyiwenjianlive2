package com.example.websocket.com.neovisionaries.ws.client;

/* access modifiers changed from: package-private */
public class CounterPayloadGenerator implements PayloadGenerator {
    private long mCount;

    CounterPayloadGenerator() {
    }

    @Override // com.example.websocket.com.neovisionaries.ws.client.PayloadGenerator
    public byte[] generate() {
        return Misc.getBytesUTF8(String.valueOf(increment()));
    }

    private long increment() {
        this.mCount = Math.max(this.mCount + 1, 1L);
        return this.mCount;
    }
}
