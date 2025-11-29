package tencent.p522q2;

import android.content.Context;
import android.graphics.Bitmap;
import tencent.p085c2.Glide;
import tencent.p118d3.C1479j;
import tencent.p212g2.Transformation;
import tencent.p305j2.Resource;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.q2.f */
/* loaded from: classes.dex */
public abstract class BitmapTransformation implements Transformation<Bitmap> {
    @Override // tencent.p212g2.Transformation
    /* renamed from: a */
    public final Resource<Bitmap> mo3142a(Context context, Resource<Bitmap> wVar, int i, int i2) {
        if (C1479j.m9247j(i, i2)) {
            BitmapPool dVar = Glide.m9552b(context).f6417a;
            Bitmap bitmap = wVar.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap c = mo4736c(dVar, bitmap, i, i2);
            return bitmap.equals(c) ? wVar : BitmapResource.m4775d(c, dVar);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    /* renamed from: c */
    public abstract Bitmap mo4736c(BitmapPool dVar, Bitmap bitmap, int i, int i2);
}
