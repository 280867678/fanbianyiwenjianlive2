package e.t.a.i.p0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import e.t.a.i.p0.d.a;
import java.security.MessageDigest;

/* compiled from: BlurTransformation.java */
/* loaded from: classes2.dex */
public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    public static int f14066c = 25;

    /* renamed from: d  reason: collision with root package name */
    public static int f14067d = 1;

    /* renamed from: a  reason: collision with root package name */
    public int f14068a;

    /* renamed from: b  reason: collision with root package name */
    public int f14069b;

    public b() {
        this(f14066c, f14067d);
    }

    @Override // e.t.a.i.p0.a
    public Bitmap a(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i4 = this.f14069b;
        Bitmap bitmap2 = bitmapPool.get(width / i4, height / i4, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap2);
        int i5 = this.f14069b;
        canvas.scale(1.0f / i5, 1.0f / i5);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return a.a(bitmap2, this.f14068a, true);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.f14068a == this.f14068a && bVar.f14069b == this.f14069b) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return "com.slzhibo.library.utils.transformations.BlurTransformation.1".hashCode() + (this.f14068a * 1000) + (this.f14069b * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f14068a + ", sampling=" + this.f14069b + ")";
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(("com.slzhibo.library.utils.transformations.BlurTransformation.1" + this.f14068a + this.f14069b).getBytes(Key.CHARSET));
    }

    public b(int i2, int i3) {
        this.f14068a = i2;
        this.f14069b = i3;
    }
}
