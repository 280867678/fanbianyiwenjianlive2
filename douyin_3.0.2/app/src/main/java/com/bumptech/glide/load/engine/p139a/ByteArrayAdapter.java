package com.bumptech.glide.load.engine.p139a;

/* renamed from: com.bumptech.glide.load.engine.a.g */
/* loaded from: classes.dex */
public final class ByteArrayAdapter implements ArrayAdapterInterface<byte[]> {

    /* renamed from: a */
    private static final String f11691a = "ByteArrayPool";

    @Override // com.bumptech.glide.load.engine.p139a.ArrayAdapterInterface
    /* renamed from: a */
    public String mo25101a() {
        return f11691a;
    }

    @Override // com.bumptech.glide.load.engine.p139a.ArrayAdapterInterface
    /* renamed from: b */
    public int mo25097b() {
        return 1;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo25099a(byte[] bArr) {
        return bArr.length;
    }

    /* renamed from: b */
    public byte[] mo25100a(int i) {
        return new byte[i];
    }
}
