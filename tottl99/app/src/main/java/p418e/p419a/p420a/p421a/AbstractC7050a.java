package p418e.p419a.p420a.p421a;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.p282d.C3757e;
import com.bumptech.glide.p296t.C3939k;

/* renamed from: e.a.a.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7050a implements AbstractC3528n<Bitmap> {
    @Override // com.bumptech.glide.load.AbstractC3528n
    /* renamed from: a */
    public final AbstractC3640v<Bitmap> mo12995a(Context context, AbstractC3640v<Bitmap> abstractC3640v, int i, int i2) {
        if (!C3939k.m17460t(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        AbstractC3541e mo12715g = ComponentCallbacks2C3418c.m15641d(context).mo12715g();
        Bitmap bitmap = abstractC3640v.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        int i3 = i;
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap mo24793b = mo24793b(context.getApplicationContext(), mo12715g, bitmap, i3, i2);
        return bitmap.equals(mo24793b) ? abstractC3640v : C3757e.m16693d(mo24793b, mo12715g);
    }

    /* renamed from: b */
    protected abstract Bitmap mo24793b(Context context, AbstractC3541e abstractC3541e, Bitmap bitmap, int i, int i2);
}
