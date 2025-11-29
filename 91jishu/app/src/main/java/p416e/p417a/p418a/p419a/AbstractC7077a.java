package p416e.p417a.p418a.p419a;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.p281d.C3775e;
import com.bumptech.glide.p295t.C3957k;

/* renamed from: e.a.a.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7077a implements AbstractC3546n<Bitmap> {
    @Override // com.bumptech.glide.load.AbstractC3546n
    /* renamed from: a */
    public final AbstractC3658v<Bitmap> mo2243a(Context context, AbstractC3658v<Bitmap> abstractC3658v, int i, int i2) {
        if (!C3957k.m12940t(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        AbstractC3559e m14186g = ComponentCallbacks2C3436c.m14189d(context).m14186g();
        Bitmap bitmap = abstractC3658v.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        int i3 = i;
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap mo2242b = mo2242b(context.getApplicationContext(), m14186g, bitmap, i3, i2);
        return bitmap.equals(mo2242b) ? abstractC3658v : C3775e.m13508d(mo2242b, m14186g);
    }

    /* renamed from: b */
    protected abstract Bitmap mo2242b(Context context, AbstractC3559e abstractC3559e, Bitmap bitmap, int i, int i2);
}
