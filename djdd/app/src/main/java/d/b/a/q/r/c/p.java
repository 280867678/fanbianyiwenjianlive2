package d.b.a.q.r.c;

import a.b.a.h0;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import d.b.a.q.p.z.f;
import java.util.concurrent.locks.Lock;

/* compiled from: DrawableToBitmapConverter.java */
/* loaded from: classes.dex */
final class p {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6979a = "DrawableToBitmap";

    /* renamed from: b  reason: collision with root package name */
    private static final e f6980b = new a();

    /* compiled from: DrawableToBitmapConverter.java */
    /* loaded from: classes.dex */
    class a extends f {
        a() {
        }

        @Override // d.b.a.q.p.z.f, d.b.a.q.p.z.e
        public void a(Bitmap bitmap) {
        }
    }

    private p() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @h0
    public static u<Bitmap> a(e eVar, Drawable drawable, int i2, int i3) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            bitmap = b(eVar, current, i2, i3);
            z = true;
        } else {
            bitmap = null;
        }
        if (!z) {
            eVar = f6980b;
        }
        return f.a(bitmap, eVar);
    }

    @h0
    private static Bitmap b(e eVar, Drawable drawable, int i2, int i3) {
        if (i2 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable(f6979a, 5)) {
                Log.w(f6979a, "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        } else if (i3 != Integer.MIN_VALUE || drawable.getIntrinsicHeight() > 0) {
            if (drawable.getIntrinsicWidth() > 0) {
                i2 = drawable.getIntrinsicWidth();
            }
            if (drawable.getIntrinsicHeight() > 0) {
                i3 = drawable.getIntrinsicHeight();
            }
            Lock a2 = y.a();
            a2.lock();
            Bitmap a3 = eVar.a(i2, i3, Bitmap.Config.ARGB_8888);
            try {
                Canvas canvas = new Canvas(a3);
                drawable.setBounds(0, 0, i2, i3);
                drawable.draw(canvas);
                canvas.setBitmap(null);
                return a3;
            } finally {
                a2.unlock();
            }
        } else {
            if (Log.isLoggable(f6979a, 5)) {
                Log.w(f6979a, "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
    }
}
