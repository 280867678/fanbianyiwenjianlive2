package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.util.C1996l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.h */
/* loaded from: classes.dex */
public abstract class BitmapTransformation implements Transformation<Bitmap> {
    /* renamed from: a */
    protected abstract Bitmap mo24633a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2);

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public final Resource<Bitmap> transform(@NonNull Context context, @NonNull Resource<Bitmap> uVar, int i, int i2) {
        if (C1996l.m24180a(i, i2)) {
            BitmapPool b = Glide.m25507b(context).m25508b();
            Bitmap d = uVar.mo24617d();
            if (i == Integer.MIN_VALUE) {
                i = d.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = d.getHeight();
            }
            Bitmap a = mo24633a(b, d, i, i2);
            return d.equals(a) ? uVar : BitmapResource.m24687a(a, b);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
