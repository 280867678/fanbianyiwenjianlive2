package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;
import tencent.p305j2.Resource;
import tencent.p336k2.BitmapPool;
import tencent.p336k2.BitmapPoolAdapter;

/* renamed from: tencent.q2.o */
/* loaded from: classes.dex */
public final class DrawableToBitmapConverter {

    /* renamed from: a */
    public static final BitmapPool f17616a = new C4450a();

    /* compiled from: DrawableToBitmapConverter.java */
    /* renamed from: tencent.q2.o$a */
    /* loaded from: classes.dex */
    public class C4450a extends BitmapPoolAdapter {
        @Override // tencent.p336k2.BitmapPoolAdapter, tencent.p336k2.BitmapPool
        /* renamed from: e */
        public void mo4750e(Bitmap bitmap) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static Resource<Bitmap> m4751a(BitmapPool dVar, Drawable drawable, int i, int i2) {
        Drawable current = drawable.getCurrent();
        boolean z = false;
        Bitmap bitmap = null;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            if (i != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i2 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i2 = current.getIntrinsicHeight();
                    }
                    Lock lock = TransformationUtils.f17566e;
                    lock.lock();
                    Bitmap d = dVar.mo7527d(i, i2, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(d);
                        current.setBounds(0, 0, i, i2);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = d;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
                }
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            z = true;
        }
        if (!z) {
            dVar = f17616a;
        }
        return BitmapResource.m4775d(bitmap, dVar);
    }
}
