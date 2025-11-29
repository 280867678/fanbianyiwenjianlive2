package com.bumptech.glide.load.engine.p146a;

/* renamed from: com.bumptech.glide.load.engine.a.g */
/* loaded from: classes.dex */
public final class ByteArrayAdapter implements ArrayAdapterInterface<byte[]> {

    /* renamed from: a */
    private static final String f13435a = "ByteArrayPool";

    @Override // com.bumptech.glide.load.engine.p146a.ArrayAdapterInterface
    /* renamed from: a */
    public String mo28234a() {
        return f13435a;
    }

    @Override // com.bumptech.glide.load.engine.p146a.ArrayAdapterInterface
    /* renamed from: b */
    public int mo28230b() {
        return 1;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo28232a(byte[] bArr) {
        return bArr.length;
    }

    /* renamed from: b */
    public byte[] mo28233a(int i) {
        return new byte[i];
    }
}
