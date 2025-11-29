package com.bumptech.glide.load.p245b.p246a;

/* renamed from: com.bumptech.glide.load.b.a.g */
/* loaded from: classes.dex */
public final class ByteArrayAdapter implements ArrayAdapterInterface<byte[]> {
    @Override // com.bumptech.glide.load.p245b.p246a.ArrayAdapterInterface
    /* renamed from: a */
    public String mo11046a() {
        return "ByteArrayPool";
    }

    @Override // com.bumptech.glide.load.p245b.p246a.ArrayAdapterInterface
    /* renamed from: b */
    public int mo11042b() {
        return 1;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo11044a(byte[] bArr) {
        return bArr.length;
    }

    /* renamed from: b */
    public byte[] mo11045a(int i) {
        return new byte[i];
    }
}
