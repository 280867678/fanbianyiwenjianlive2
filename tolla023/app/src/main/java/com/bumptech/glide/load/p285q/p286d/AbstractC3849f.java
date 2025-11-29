package com.bumptech.glide.load.p285q.p286d;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.p300t.C4030k;

/* renamed from: com.bumptech.glide.load.q.d.f */
/* loaded from: classes.dex */
public abstract class AbstractC3849f implements AbstractC3619n<Bitmap> {
    @Override // com.bumptech.glide.load.AbstractC3619n
    /* renamed from: a */
    public final AbstractC3731v<Bitmap> mo2372a(Context context, AbstractC3731v<Bitmap> abstractC3731v, int i, int i2) {
        if (!C4030k.m13851t(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        AbstractC3632e m15097g = ComponentCallbacks2C3509c.m15100d(context).m15097g();
        Bitmap bitmap = abstractC3731v.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap mo14363b = mo14363b(m15097g, bitmap, i, i2);
        return bitmap.equals(mo14363b) ? abstractC3731v : C3848e.m14419d(mo14363b, m15097g);
    }

    /* renamed from: b */
    protected abstract Bitmap mo14363b(AbstractC3632e abstractC3632e, Bitmap bitmap, int i, int i2);
}
