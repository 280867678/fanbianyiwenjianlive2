package tencent.p677v2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import tencent.p212g2.Options;
import tencent.p305j2.Resource;
import tencent.p522q2.LazyBitmapDrawableResource;

/* renamed from: tencent.v2.b */
/* loaded from: classes.dex */
public class BitmapDrawableTranscoder implements ResourceTranscoder<Bitmap, BitmapDrawable> {

    /* renamed from: a */
    public final Resources f21688a;

    public BitmapDrawableTranscoder(Resources resources) {
        this.f21688a = resources;
    }

    @Override // tencent.p677v2.ResourceTranscoder
    /* renamed from: a */
    public Resource<BitmapDrawable> mo2853a(Resource<Bitmap> wVar, Options oVar) {
        return LazyBitmapDrawableResource.m4740d(this.f21688a, wVar);
    }
}
