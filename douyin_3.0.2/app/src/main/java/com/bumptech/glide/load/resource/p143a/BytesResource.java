package com.bumptech.glide.load.resource.p143a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.load.resource.a.b */
/* loaded from: classes.dex */
public class BytesResource implements Resource<byte[]> {

    /* renamed from: a */
    private final byte[] f12090a;

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo24566f() {
    }

    public BytesResource(byte[] bArr) {
        this.f12090a = (byte[]) C1995k.m24189a(bArr);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<byte[]> mo24568c() {
        return byte[].class;
    }

    @NonNull
    /* renamed from: a */
    public byte[] mo24617d() {
        return this.f12090a;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo24567e() {
        return this.f12090a.length;
    }
}
