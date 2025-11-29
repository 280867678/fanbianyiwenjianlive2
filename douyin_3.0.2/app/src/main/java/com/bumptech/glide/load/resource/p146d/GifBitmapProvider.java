package com.bumptech.glide.load.resource.p146d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.engine.p139a.BitmapPool;

/* renamed from: com.bumptech.glide.load.resource.d.b */
/* loaded from: classes.dex */
public final class GifBitmapProvider implements GifDecoder.AbstractC1752a {

    /* renamed from: a */
    private final BitmapPool f12267a;
    @Nullable

    /* renamed from: b */
    private final ArrayPool f12268b;

    public GifBitmapProvider(BitmapPool eVar) {
        this(eVar, null);
    }

    public GifBitmapProvider(BitmapPool eVar, @Nullable ArrayPool bVar) {
        this.f12267a = eVar;
        this.f12268b = bVar;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC1752a
    @NonNull
    /* renamed from: a */
    public Bitmap mo24599a(int i, int i2, @NonNull Bitmap.Config config) {
        return this.f12267a.mo25067b(i, i2, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC1752a
    /* renamed from: a */
    public void mo24598a(@NonNull Bitmap bitmap) {
        this.f12267a.mo24640a(bitmap);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC1752a
    @NonNull
    /* renamed from: a */
    public byte[] mo24600a(int i) {
        ArrayPool bVar = this.f12268b;
        if (bVar == null) {
            return new byte[i];
        }
        return (byte[]) bVar.mo25093a(i, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC1752a
    /* renamed from: a */
    public void mo24597a(@NonNull byte[] bArr) {
        ArrayPool bVar = this.f12268b;
        if (bVar != null) {
            bVar.mo25088a((ArrayPool) bArr);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC1752a
    @NonNull
    /* renamed from: b */
    public int[] mo24595b(int i) {
        ArrayPool bVar = this.f12268b;
        if (bVar == null) {
            return new int[i];
        }
        return (int[]) bVar.mo25093a(i, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.AbstractC1752a
    /* renamed from: a */
    public void mo24596a(@NonNull int[] iArr) {
        ArrayPool bVar = this.f12268b;
        if (bVar != null) {
            bVar.mo25088a((ArrayPool) iArr);
        }
    }
}
