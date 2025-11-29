package com.bumptech.glide.load.l.g;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.z.e;

/* compiled from: GifBitmapProvider.java */
/* loaded from: classes.dex */
public final class b implements GifDecoder.a {

    /* renamed from: a  reason: collision with root package name */
    private final e f4037a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.b f4038b;

    public b(e eVar) {
        this(eVar, null);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    @NonNull
    public Bitmap a(int i, int i2, @NonNull Bitmap.Config config) {
        return this.f4037a.b(i, i2, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    @NonNull
    public byte[] b(int i) {
        com.bumptech.glide.load.engine.z.b bVar = this.f4038b;
        if (bVar == null) {
            return new byte[i];
        }
        return (byte[]) bVar.b(i, byte[].class);
    }

    public b(e eVar, @Nullable com.bumptech.glide.load.engine.z.b bVar) {
        this.f4037a = eVar;
        this.f4038b = bVar;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    public void a(@NonNull Bitmap bitmap) {
        this.f4037a.a(bitmap);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    public void a(@NonNull byte[] bArr) {
        com.bumptech.glide.load.engine.z.b bVar = this.f4038b;
        if (bVar != null) {
            bVar.put(bArr);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    @NonNull
    public int[] a(int i) {
        com.bumptech.glide.load.engine.z.b bVar = this.f4038b;
        if (bVar == null) {
            return new int[i];
        }
        return (int[]) bVar.b(i, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    public void a(@NonNull int[] iArr) {
        com.bumptech.glide.load.engine.z.b bVar = this.f4038b;
        if (bVar != null) {
            bVar.put(iArr);
        }
    }
}
