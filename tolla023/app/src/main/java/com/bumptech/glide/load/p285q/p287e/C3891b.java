package com.bumptech.glide.load.p285q.p287e;

import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.p300t.C4029j;

/* renamed from: com.bumptech.glide.load.q.e.b */
/* loaded from: classes.dex */
public class C3891b implements AbstractC3731v<byte[]> {

    /* renamed from: a */
    private final byte[] f14808a;

    public C3891b(byte[] bArr) {
        this.f14808a = (byte[]) C4029j.m13872d(bArr);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: a */
    public byte[] get() {
        return this.f14808a;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: c */
    public Class<byte[]> mo14280c() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public int getSize() {
        return this.f14808a.length;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public void recycle() {
    }
}
