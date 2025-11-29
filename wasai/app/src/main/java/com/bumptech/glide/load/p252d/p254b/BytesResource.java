package com.bumptech.glide.load.p252d.p254b;

import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.p241g.C2725j;

/* renamed from: com.bumptech.glide.load.d.b.b */
/* loaded from: classes.dex */
public class BytesResource implements Resource<byte[]> {

    /* renamed from: a */
    private final byte[] f14275a;

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: f */
    public void mo10527f() {
    }

    public BytesResource(byte[] bArr) {
        this.f14275a = (byte[]) C2725j.m11214a(bArr);
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: c */
    public Class<byte[]> mo10529c() {
        return byte[].class;
    }

    /* renamed from: a */
    public byte[] mo10575d() {
        return this.f14275a;
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: e */
    public int mo10528e() {
        return this.f14275a.length;
    }
}
