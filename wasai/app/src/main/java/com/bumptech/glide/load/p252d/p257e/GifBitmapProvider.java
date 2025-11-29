package com.bumptech.glide.load.p252d.p257e;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.p234b.GifDecoder;

/* renamed from: com.bumptech.glide.load.d.e.b */
/* loaded from: classes.dex */
public final class GifBitmapProvider implements GifDecoder.AbstractC2697a {

    /* renamed from: a */
    private final BitmapPool f14287a;

    /* renamed from: b */
    private final ArrayPool f14288b;

    public GifBitmapProvider(BitmapPool eVar, ArrayPool bVar) {
        this.f14287a = eVar;
        this.f14288b = bVar;
    }

    @Override // com.bumptech.glide.p234b.GifDecoder.AbstractC2697a
    /* renamed from: a */
    public Bitmap mo10551a(int i, int i2, Bitmap.Config config) {
        return this.f14287a.mo11015b(i, i2, config);
    }

    @Override // com.bumptech.glide.p234b.GifDecoder.AbstractC2697a
    /* renamed from: a */
    public void mo10550a(Bitmap bitmap) {
        this.f14287a.mo10640a(bitmap);
    }

    @Override // com.bumptech.glide.p234b.GifDecoder.AbstractC2697a
    /* renamed from: a */
    public byte[] mo10552a(int i) {
        ArrayPool bVar = this.f14288b;
        if (bVar == null) {
            return new byte[i];
        }
        return (byte[]) bVar.mo11038a(i, byte[].class);
    }

    @Override // com.bumptech.glide.p234b.GifDecoder.AbstractC2697a
    /* renamed from: a */
    public void mo10549a(byte[] bArr) {
        ArrayPool bVar = this.f14288b;
        if (bVar != null) {
            bVar.mo11033a((ArrayPool) bArr);
        }
    }

    @Override // com.bumptech.glide.p234b.GifDecoder.AbstractC2697a
    /* renamed from: b */
    public int[] mo10547b(int i) {
        ArrayPool bVar = this.f14288b;
        if (bVar == null) {
            return new int[i];
        }
        return (int[]) bVar.mo11038a(i, int[].class);
    }

    @Override // com.bumptech.glide.p234b.GifDecoder.AbstractC2697a
    /* renamed from: a */
    public void mo10548a(int[] iArr) {
        ArrayPool bVar = this.f14288b;
        if (bVar != null) {
            bVar.mo11033a((ArrayPool) iArr);
        }
    }
}
