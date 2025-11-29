package tencent.p522q2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;
import tencent.p085c2.Glide;
import tencent.p212g2.Transformation;
import tencent.p305j2.Resource;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.q2.p */
/* loaded from: classes.dex */
public class DrawableTransformation implements Transformation<Drawable> {

    /* renamed from: b */
    public final Transformation<Bitmap> f17617b;

    /* renamed from: c */
    public final boolean f17618c;

    public DrawableTransformation(Transformation<Bitmap> sVar, boolean z) {
        this.f17617b = sVar;
        this.f17618c = z;
    }

    @Override // tencent.p212g2.Transformation
    /* renamed from: a */
    public Resource<Drawable> mo3142a(Context context, Resource<Drawable> wVar, int i, int i2) {
        BitmapPool dVar = Glide.m9552b(context).f6417a;
        Drawable drawable = wVar.get();
        Resource<Bitmap> a = DrawableToBitmapConverter.m4751a(dVar, drawable, i, i2);
        if (a != null) {
            Resource<Bitmap> a2 = this.f17617b.mo3142a(context, a, i, i2);
            if (!a2.equals(a)) {
                return LazyBitmapDrawableResource.m4740d(context.getResources(), a2);
            }
            a2.mo3143c();
            return wVar;
        } else if (!this.f17618c) {
            return wVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        this.f17617b.mo3141b(messageDigest);
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        if (obj instanceof DrawableTransformation) {
            return this.f17617b.equals(((DrawableTransformation) obj).f17617b);
        }
        return false;
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        return this.f17617b.hashCode();
    }
}
