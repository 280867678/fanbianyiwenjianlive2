package p000a.p001a.p002a.p003a;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p252d.p253a.BitmapResource;
import com.bumptech.glide.p241g.C2726k;
import java.security.MessageDigest;

/* renamed from: a.a.a.a.a */
/* loaded from: classes.dex */
public abstract class BitmapTransformation implements Transformation<Bitmap> {
    /* renamed from: a */
    protected abstract Bitmap mo26284a(Context context, BitmapPool eVar, Bitmap bitmap, int i, int i2);

    /* renamed from: a */
    public abstract String mo26285a();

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
            Bitmap a2 = mo26284a(context.getApplicationContext(), a, d, i, i2);
            return d.equals(a2) ? vVar : BitmapResource.m10688a(a2, a);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(mo26285a().getBytes());
    }
}
