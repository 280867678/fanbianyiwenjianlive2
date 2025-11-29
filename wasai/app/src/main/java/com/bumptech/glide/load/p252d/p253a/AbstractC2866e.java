package com.bumptech.glide.load.p252d.p253a;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.p241g.C2726k;

/* compiled from: BitmapTransformation.java */
/* renamed from: com.bumptech.glide.load.d.a.e */
/* loaded from: classes.dex */
public abstract class AbstractC2866e implements Transformation<Bitmap> {
    /* renamed from: a */
    protected abstract Bitmap mo4469a(BitmapPool eVar, Bitmap bitmap, int i, int i2);

    @Override // com.bumptech.glide.load.Transformation
    public final Resource<Bitmap> transform(Context context, Resource<Bitmap> vVar, int i, int i2) {
        if (C2726k.m11205a(i, i2)) {
            BitmapPool a = Glide.m11479a(context).m11482a();
            Bitmap d = vVar.mo10575d();
            if (i == Integer.MIN_VALUE) {
                i = d.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = d.getHeight();
            }
            Bitmap a2 = mo4469a(a, d, i, i2);
            return d.equals(a2) ? vVar : BitmapResource.m10688a(a2, a);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
