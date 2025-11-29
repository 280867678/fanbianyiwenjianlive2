package com.bumptech.glide.load.p252d.p258f;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p252d.p253a.BitmapResource;
import com.bumptech.glide.load.p252d.p257e.GifDrawable;

/* renamed from: com.bumptech.glide.load.d.f.c */
/* loaded from: classes.dex */
public final class DrawableBytesTranscoder implements ResourceTranscoder<Drawable, byte[]> {

    /* renamed from: a */
    private final BitmapPool f14332a;

    /* renamed from: b */
    private final ResourceTranscoder<Bitmap, byte[]> f14333b;

    /* renamed from: c */
    private final ResourceTranscoder<GifDrawable, byte[]> f14334c;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static Resource<GifDrawable> m10497a(Resource<Drawable> vVar) {
        return vVar;
    }

    public DrawableBytesTranscoder(BitmapPool eVar, ResourceTranscoder<Bitmap, byte[]> eVar2, ResourceTranscoder<GifDrawable, byte[]> eVar3) {
        this.f14332a = eVar;
        this.f14333b = eVar2;
        this.f14334c = eVar3;
    }

    @Override // com.bumptech.glide.load.p252d.p258f.ResourceTranscoder
    /* renamed from: a */
    public Resource<byte[]> mo10491a(Resource<Drawable> vVar, Options jVar) {
        Drawable d = vVar.mo10575d();
        if (d instanceof BitmapDrawable) {
            return this.f14333b.mo10491a(BitmapResource.m10688a(((BitmapDrawable) d).getBitmap(), this.f14332a), jVar);
        }
        if (d instanceof GifDrawable) {
            return this.f14334c.mo10491a(m10497a(vVar), jVar);
        }
        return null;
    }
}
