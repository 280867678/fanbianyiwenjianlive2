package d.b.a.q.p.z;

import a.b.a.g0;
import android.graphics.Bitmap;

/* compiled from: BitmapPoolAdapter.java */
/* loaded from: classes.dex */
public class f implements e {
    @Override // d.b.a.q.p.z.e
    public void a() {
    }

    @Override // d.b.a.q.p.z.e
    public void a(float f2) {
    }

    @Override // d.b.a.q.p.z.e
    public void a(int i2) {
    }

    @Override // d.b.a.q.p.z.e
    public void a(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // d.b.a.q.p.z.e
    public long b() {
        return 0L;
    }

    @Override // d.b.a.q.p.z.e
    @g0
    public Bitmap b(int i2, int i3, Bitmap.Config config) {
        return a(i2, i3, config);
    }

    @Override // d.b.a.q.p.z.e
    @g0
    public Bitmap a(int i2, int i3, Bitmap.Config config) {
        return Bitmap.createBitmap(i2, i3, config);
    }
}
