package tencent.p646u2;

import android.graphics.Bitmap;
import tencent.p149e2.GifDecoder;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;
import tencent.p336k2.BitmapPool;
import tencent.p522q2.BitmapResource;

/* renamed from: tencent.u2.h */
/* loaded from: classes.dex */
public final class GifFrameResourceDecoder implements ResourceDecoder<GifDecoder, Bitmap> {

    /* renamed from: a */
    public final BitmapPool f21021a;

    public GifFrameResourceDecoder(BitmapPool dVar) {
        this.f21021a = dVar;
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo3134a(GifDecoder aVar, int i, int i2, Options oVar) {
        return BitmapResource.m4775d(aVar.mo8961b(), this.f21021a);
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo3133b(GifDecoder aVar, Options oVar) {
        return true;
    }
}
