package com.tencent.liteav.basic.p365g;

/* renamed from: com.tencent.liteav.basic.g.a */
/* loaded from: classes5.dex */
public class C12454a implements Cloneable {
    public byte[] audioData;
    public int bitsPerChannel;
    public int channelsPerSample;
    public int packetType;
    public int sampleRate;
    public long timestamp;

    public Object clone() {
        try {
            return (C12454a) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
