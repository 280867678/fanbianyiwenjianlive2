package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.C2281l;
import java.security.MessageDigest;

/* compiled from: BitmapTransformation.java */
/* renamed from: jp.wasabeef.glide.transformations.a */
/* loaded from: classes2.dex */
public abstract class AbstractC6991a implements Transformation<Bitmap> {
    /* renamed from: a */
    protected abstract Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2);

    @Override // com.bumptech.glide.load.AbstractC2119c
    public abstract boolean equals(Object obj);

    @Override // com.bumptech.glide.load.AbstractC2119c
    public abstract int hashCode();

    @Override // com.bumptech.glide.load.AbstractC2119c
    public abstract void updateDiskCacheKey(@NonNull MessageDigest messageDigest);

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public final Resource<Bitmap> transform(@NonNull Context context, @NonNull Resource<Bitmap> uVar, int i, int i2) {
        if (C2281l.m27313a(i, i2)) {
            BitmapPool b = Glide.m28640b(context).m28641b();
            Bitmap d = uVar.mo27750d();
            if (i == Integer.MIN_VALUE) {
                i = d.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = d.getHeight();
            }
            Bitmap a = mo3943a(context.getApplicationContext(), b, d, i, i2);
            return d.equals(a) ? uVar : BitmapResource.m27820a(a, b);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
