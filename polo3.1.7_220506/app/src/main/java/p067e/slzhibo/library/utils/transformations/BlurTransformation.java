package p067e.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;
import p067e.slzhibo.library.utils.transformations.internal.C6044a;

/* renamed from: e.t.a.i.p0.b */
/* loaded from: classes2.dex */
public class BlurTransformation extends BitmapTransformation {

    /* renamed from: c */
    public static int f20317c = 25;

    /* renamed from: d */
    public static int f20318d = 1;

    /* renamed from: a */
    public int f20319a;

    /* renamed from: b */
    public int f20320b;

    public BlurTransformation() {
        this(f20317c, f20318d);
    }

    @Override // p067e.p304t.p305a.p432i.p447p0.BitmapTransformation
    /* renamed from: a */
    public Bitmap mo1147a(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f20320b;
        Bitmap bitmap2 = bitmapPool.get(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap2);
        int i4 = this.f20320b;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return C6044a.m1146a(bitmap2, this.f20319a, true);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof BlurTransformation) {
            BlurTransformation bVar = (BlurTransformation) obj;
            if (bVar.f20319a == this.f20319a && bVar.f20320b == this.f20320b) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return "com.slzhibo.library.utils.transformations.BlurTransformation.1".hashCode() + (this.f20319a * 1000) + (this.f20320b * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f20319a + ", sampling=" + this.f20320b + ")";
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(("com.slzhibo.library.utils.transformations.BlurTransformation.1" + this.f20319a + this.f20320b).getBytes(Key.CHARSET));
    }

    public BlurTransformation(int i, int i2) {
        this.f20319a = i;
        this.f20320b = i2;
    }
}
