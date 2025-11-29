package tencent.p677v2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import tencent.p212g2.Options;
import tencent.p305j2.Resource;
import tencent.p336k2.BitmapPool;
import tencent.p522q2.BitmapResource;
import tencent.p646u2.GifDrawable;

/* renamed from: tencent.v2.c */
/* loaded from: classes.dex */
public final class DrawableBytesTranscoder implements ResourceTranscoder<Drawable, byte[]> {

    /* renamed from: a */
    public final BitmapPool f21689a;

    /* renamed from: b */
    public final ResourceTranscoder<Bitmap, byte[]> f21690b;

    /* renamed from: c */
    public final ResourceTranscoder<GifDrawable, byte[]> f21691c;

    public DrawableBytesTranscoder(BitmapPool dVar, ResourceTranscoder<Bitmap, byte[]> eVar, ResourceTranscoder<GifDrawable, byte[]> eVar2) {
        this.f21689a = dVar;
        this.f21690b = eVar;
        this.f21691c = eVar2;
    }

    @Override // tencent.p677v2.ResourceTranscoder
    /* renamed from: a */
    public Resource<byte[]> mo2853a(Resource<Drawable> wVar, Options oVar) {
        Drawable drawable = wVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f21690b.mo2853a(BitmapResource.m4775d(((BitmapDrawable) drawable).getBitmap(), this.f21689a), oVar);
        }
        if (drawable instanceof GifDrawable) {
            return this.f21691c.mo2853a(wVar, oVar);
        }
        return null;
    }
}
