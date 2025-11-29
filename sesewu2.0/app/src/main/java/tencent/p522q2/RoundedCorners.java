package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;
import tencent.p118d3.C1479j;
import tencent.p212g2.Key;
import tencent.p336k2.BitmapPool;
import tencent.p676v1.C5708a;

/* renamed from: tencent.q2.z */
/* loaded from: classes.dex */
public final class RoundedCorners extends BitmapTransformation {

    /* renamed from: c */
    public static final byte[] f17649c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(Key.f9601a);

    /* renamed from: b */
    public final int f17650b;

    public RoundedCorners(int i) {
        C5708a.m2927G(i > 0, "roundingRadius must be greater than 0.");
        this.f17650b = i;
    }

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        messageDigest.update(f17649c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f17650b).array());
    }

    @Override // tencent.p522q2.BitmapTransformation
    /* renamed from: c */
    public Bitmap mo4736c(BitmapPool dVar, Bitmap bitmap, int i, int i2) {
        int i3 = this.f17650b;
        Paint paint = TransformationUtils.f17562a;
        C5708a.m2927G(i3 > 0, "roundingRadius must be greater than 0.");
        Bitmap.Config d = TransformationUtils.m4780d(bitmap);
        Bitmap c = TransformationUtils.m4781c(dVar, bitmap);
        Bitmap d2 = dVar.mo7527d(c.getWidth(), c.getHeight(), d);
        d2.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(c, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, d2.getWidth(), d2.getHeight());
        Lock lock = TransformationUtils.f17566e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(d2);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f = i3;
            canvas.drawRoundRect(rectF, f, f, paint2);
            canvas.setBitmap(null);
            lock.unlock();
            if (!c.equals(bitmap)) {
                dVar.mo4750e(c);
            }
            return d2;
        } catch (Throwable th) {
            TransformationUtils.f17566e.unlock();
            throw th;
        }
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        return (obj instanceof RoundedCorners) && this.f17650b == ((RoundedCorners) obj).f17650b;
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        int i = this.f17650b;
        char[] cArr = C1479j.f7212a;
        return ((i + 527) * 31) - 569625254;
    }
}
