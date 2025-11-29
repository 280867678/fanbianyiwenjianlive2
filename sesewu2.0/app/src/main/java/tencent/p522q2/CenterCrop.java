package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;
import tencent.p212g2.Key;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.q2.i */
/* loaded from: classes.dex */
public class CenterCrop extends BitmapTransformation {

    /* renamed from: b */
    public static final byte[] f17585b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(Key.f9601a);

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        messageDigest.update(f17585b);
    }

    @Override // tencent.p522q2.BitmapTransformation
    /* renamed from: c */
    public Bitmap mo4736c(BitmapPool dVar, Bitmap bitmap, int i, int i2) {
        float f;
        float f2;
        Paint paint = TransformationUtils.f17562a;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f3 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            f2 = i2 / bitmap.getHeight();
            f3 = (i - (bitmap.getWidth() * f2)) * 0.5f;
            f = 0.0f;
        } else {
            f2 = i / bitmap.getWidth();
            f = (i2 - (bitmap.getHeight() * f2)) * 0.5f;
        }
        matrix.setScale(f2, f2);
        matrix.postTranslate((int) (f3 + 0.5f), (int) (f + 0.5f));
        Bitmap d = dVar.mo7527d(i, i2, TransformationUtils.m4779e(bitmap));
        d.setHasAlpha(bitmap.hasAlpha());
        TransformationUtils.m4783a(bitmap, d, matrix);
        return d;
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        return obj instanceof CenterCrop;
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        return -599754482;
    }
}
