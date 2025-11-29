package com.bumptech.glide.load.resource.p153d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.load.engine.p146a.BitmapPool;

/* renamed from: com.bumptech.glide.load.resource.d.b */
/* loaded from: classes.dex */
public final class GifBitmapProvider implements GifDecoder.AbstractC2036a {

    /* renamed from: a */
    private final BitmapPool f14011a;
    @Nullable

    /* renamed from: b */
    private final ArrayPool f14012b;

    public GifBitmapProvider(BitmapPool eVar) {
        this(eVar, null);
    }

    public GifBitmapProvider(BitmapPool eVar, @Nullable ArrayPool bVar) {
        this.f14011a = eVar;
        this.f14012b = bVar;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC2036a
    @NonNull
    /* renamed from: a */
    public Bitmap mo27732a(int i, int i2, @NonNull Bitmap.Config config) {
        return this.f14011a.mo28200b(i, i2, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC2036a
    /* renamed from: a */
    public void mo27731a(@NonNull Bitmap bitmap) {
        this.f14011a.mo27773a(bitmap);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC2036a
    @NonNull
    /* renamed from: a */
    public byte[] mo27733a(int i) {
        ArrayPool bVar = this.f14012b;
        if (bVar == null) {
            return new byte[i];
        }
        return (byte[]) bVar.mo28226a(i, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC2036a
    /* renamed from: a */
    public void mo27730a(@NonNull byte[] bArr) {
        ArrayPool bVar = this.f14012b;
        if (bVar != null) {
            bVar.mo28221a((ArrayPool) bArr);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC2036a
    @NonNull
    /* renamed from: b */
    public int[] mo27728b(int i) {
        ArrayPool bVar = this.f14012b;
        if (bVar == null) {
            return new int[i];
        }
        return (int[]) bVar.mo28226a(i, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC2036a
    /* renamed from: a */
    public void mo27729a(@NonNull int[] iArr) {
        ArrayPool bVar = this.f14012b;
        if (bVar != null) {
            bVar.mo28221a((ArrayPool) iArr);
        }
    }
}
