package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;
import tencent.p212g2.Key;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.q2.k */
/* loaded from: classes.dex */
public class CircleCrop extends BitmapTransformation {

    /* renamed from: b */
    public static final byte[] f17587b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(Key.f9601a);

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        messageDigest.update(f17587b);
    }

    @Override // tencent.p522q2.BitmapTransformation
    /* renamed from: c */
    public Bitmap mo4736c(BitmapPool dVar, Bitmap bitmap, int i, int i2) {
        Paint paint = TransformationUtils.f17562a;
        int min = Math.min(i, i2);
        float f = min;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float max = Math.max(f / width, f / height);
        float f3 = width * max;
        float f4 = max * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap c = TransformationUtils.m4781c(dVar, bitmap);
        Bitmap d = dVar.mo7527d(min, min, TransformationUtils.m4780d(bitmap));
        d.setHasAlpha(true);
        Lock lock = TransformationUtils.f17566e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(d);
            canvas.drawCircle(f2, f2, f2, TransformationUtils.f17563b);
            canvas.drawBitmap(c, (Rect) null, rectF, TransformationUtils.f17564c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!c.equals(bitmap)) {
                dVar.mo4750e(c);
            }
            return d;
        } catch (Throwable th) {
            TransformationUtils.f17566e.unlock();
            throw th;
        }
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        return obj instanceof CircleCrop;
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        return 1101716364;
    }
}
