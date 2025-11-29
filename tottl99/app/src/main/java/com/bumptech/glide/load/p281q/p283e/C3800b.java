package com.bumptech.glide.load.p281q.p283e;

import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3938j;

/* renamed from: com.bumptech.glide.load.q.e.b */
/* loaded from: classes.dex */
public class C3800b implements AbstractC3640v<byte[]> {

    /* renamed from: a */
    private final byte[] f14629a;

    public C3800b(byte[] bArr) {
        this.f14629a = (byte[]) C3938j.m17439d(bArr);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: a */
    public byte[] get() {
        return this.f14629a;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: c */
    public Class<byte[]> mo6930c() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public int getSize() {
        return this.f14629a.length;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public void recycle() {
    }
}
