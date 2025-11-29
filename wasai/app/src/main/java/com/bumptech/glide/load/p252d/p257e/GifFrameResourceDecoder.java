package com.bumptech.glide.load.p252d.p257e;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p252d.p253a.BitmapResource;
import com.bumptech.glide.p234b.GifDecoder;

/* renamed from: com.bumptech.glide.load.d.e.h */
/* loaded from: classes.dex */
public final class GifFrameResourceDecoder implements ResourceDecoder<GifDecoder, Bitmap> {

    /* renamed from: a */
    private final BitmapPool f14323a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(GifDecoder aVar, Options jVar) {
        return true;
    }

    public GifFrameResourceDecoder(BitmapPool eVar) {
        this.f14323a = eVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo10475a(GifDecoder aVar, int i, int i2, Options jVar) {
        return BitmapResource.m10688a(aVar.mo11487h(), this.f14323a);
    }
}
