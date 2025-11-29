package com.bumptech.glide.load.engine.z;

/* compiled from: ByteArrayAdapter.java */
/* loaded from: classes.dex */
public final class g implements a<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3873a = "ByteArrayPool";

    @Override // com.bumptech.glide.load.engine.z.a
    public int a() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.z.a
    public String getTag() {
        return f3873a;
    }

    public int a(byte[] bArr) {
        return bArr.length;
    }

    @Override // com.bumptech.glide.load.engine.z.a
    public byte[] newArray(int i) {
        return new byte[i];
    }
}
