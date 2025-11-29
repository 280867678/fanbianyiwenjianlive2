package tencent.p646u2;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import java.util.Objects;
import tencent.p085c2.Glide;
import tencent.p212g2.Transformation;
import tencent.p305j2.Resource;
import tencent.p522q2.BitmapResource;

/* renamed from: tencent.u2.f */
/* loaded from: classes.dex */
public class GifDrawableTransformation implements Transformation<GifDrawable> {

    /* renamed from: b */
    public final Transformation<Bitmap> f20999b;

    public GifDrawableTransformation(Transformation<Bitmap> sVar) {
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.f20999b = sVar;
    }

    @Override // tencent.p212g2.Transformation
    /* renamed from: a */
    public Resource<GifDrawable> mo3142a(Context context, Resource<GifDrawable> wVar, int i, int i2) {
        GifDrawable cVar = wVar.get();
        Resource<Bitmap> eVar = new BitmapResource(cVar.m3151b(), Glide.m9552b(context).f6417a);
        Resource<Bitmap> a = this.f20999b.mo3142a(context, eVar, i, i2);
        if (!eVar.equals(a)) {
            eVar.mo3143c();
        }
        Transformation<Bitmap> sVar = this.f20999b;
        cVar.f20988a.f20998a.m3138c(sVar, a.get());
        return wVar;
    }

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        this.f20999b.mo3141b(messageDigest);
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        if (obj instanceof GifDrawableTransformation) {
            return this.f20999b.equals(((GifDrawableTransformation) obj).f20999b);
        }
        return false;
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        return this.f20999b.hashCode();
    }
}
