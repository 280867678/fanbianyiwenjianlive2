package d.b.a.q.r.c;

import a.b.a.g0;
import android.content.Context;
import android.graphics.Bitmap;
import d.b.a.c;
import d.b.a.q.n;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import d.b.a.w.l;

/* compiled from: BitmapTransformation.java */
/* loaded from: classes.dex */
public abstract class g implements n<Bitmap> {
    protected abstract Bitmap a(@g0 e eVar, @g0 Bitmap bitmap, int i2, int i3);

    @Override // d.b.a.q.n
    @g0
    public final u<Bitmap> a(@g0 Context context, @g0 u<Bitmap> uVar, int i2, int i3) {
        if (l.b(i2, i3)) {
            e d2 = c.b(context).d();
            Bitmap bitmap = uVar.get();
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getWidth();
            }
            if (i3 == Integer.MIN_VALUE) {
                i3 = bitmap.getHeight();
            }
            Bitmap a2 = a(d2, bitmap, i2, i3);
            return bitmap.equals(a2) ? uVar : f.a(a2, d2);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i2 + " or height: " + i3 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
