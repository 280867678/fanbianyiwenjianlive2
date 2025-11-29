package com.bumptech.glide.load.resource.p150a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.load.resource.a.b */
/* loaded from: classes.dex */
public class BytesResource implements Resource<byte[]> {

    /* renamed from: a */
    private final byte[] f13834a;

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo27699f() {
    }

    public BytesResource(byte[] bArr) {
        this.f13834a = (byte[]) C2280k.m27322a(bArr);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<byte[]> mo27701c() {
        return byte[].class;
    }

    @NonNull
    /* renamed from: a */
    public byte[] mo27750d() {
        return this.f13834a;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo27700e() {
        return this.f13834a.length;
    }
}
