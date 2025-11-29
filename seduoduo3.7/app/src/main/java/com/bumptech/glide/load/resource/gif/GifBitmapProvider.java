package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* loaded from: classes.dex */
public final class GifBitmapProvider implements GifDecoder.BitmapProvider {

    /* renamed from: a */
    public final BitmapPool f12064a;
    @Nullable

    /* renamed from: b */
    public final ArrayPool f12065b;

    public GifBitmapProvider(BitmapPool bitmapPool, @Nullable ArrayPool arrayPool) {
        this.f12064a = bitmapPool;
        this.f12065b = arrayPool;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    @NonNull
    /* renamed from: a */
    public Bitmap mo32426a(int i, int i2, @NonNull Bitmap.Config config) {
        return this.f12064a.mo32776b(i, i2, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    @NonNull
    /* renamed from: b */
    public int[] mo32422b(int i) {
        ArrayPool arrayPool = this.f12065b;
        if (arrayPool == null) {
            return new int[i];
        }
        return (int[]) arrayPool.mo32795a(i, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    /* renamed from: a */
    public void mo32425a(@NonNull Bitmap bitmap) {
        this.f12064a.mo32526a(bitmap);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    @NonNull
    /* renamed from: a */
    public byte[] mo32427a(int i) {
        ArrayPool arrayPool = this.f12065b;
        if (arrayPool == null) {
            return new byte[i];
        }
        return (byte[]) arrayPool.mo32795a(i, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    /* renamed from: a */
    public void mo32424a(@NonNull byte[] bArr) {
        ArrayPool arrayPool = this.f12065b;
        if (arrayPool != null) {
            arrayPool.put(bArr);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    /* renamed from: a */
    public void mo32423a(@NonNull int[] iArr) {
        ArrayPool arrayPool = this.f12065b;
        if (arrayPool != null) {
            arrayPool.put(iArr);
        }
    }
}
