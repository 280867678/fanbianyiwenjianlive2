package com.bumptech.glide.load.l.d;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.util.k;

/* compiled from: BytesResource.java */
/* loaded from: classes.dex */
public class b implements u<byte[]> {
    private final byte[] o0;

    public b(byte[] bArr) {
        this.o0 = (byte[]) k.a(bArr);
    }

    @Override // com.bumptech.glide.load.engine.u
    public int a() {
        return this.o0.length;
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Class<byte[]> b() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.u
    public void recycle() {
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public byte[] get() {
        return this.o0;
    }
}
