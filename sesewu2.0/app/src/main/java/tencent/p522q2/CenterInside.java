package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;
import tencent.p212g2.Key;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.q2.j */
/* loaded from: classes.dex */
public class CenterInside extends BitmapTransformation {

    /* renamed from: b */
    public static final byte[] f17586b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(Key.f9601a);

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        messageDigest.update(f17586b);
    }

    @Override // tencent.p522q2.BitmapTransformation
    /* renamed from: c */
    public Bitmap mo4736c(BitmapPool dVar, Bitmap bitmap, int i, int i2) {
        Paint paint = TransformationUtils.f17562a;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return TransformationUtils.m4782b(dVar, bitmap, i, i2);
        } else if (!Log.isLoggable("TransformationUtils", 2)) {
            return bitmap;
        } else {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
            return bitmap;
        }
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        return obj instanceof CenterInside;
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        return -670243078;
    }
}
