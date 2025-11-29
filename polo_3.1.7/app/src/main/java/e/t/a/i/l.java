package e.t.a.i;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import e.t.a.i.p0.a;
import java.security.MessageDigest;

/* compiled from: GlideCircleBorderTransform.java */
/* loaded from: classes2.dex */
public class l extends a {

    /* renamed from: a  reason: collision with root package name */
    public final String f14016a = l.class.getName();

    /* renamed from: b  reason: collision with root package name */
    public Paint f14017b = new Paint();

    /* renamed from: c  reason: collision with root package name */
    public float f14018c;

    public l(float f2, int i2) {
        this.f14018c = f2;
        this.f14017b.setColor(i2);
        this.f14017b.setStyle(Paint.Style.STROKE);
        this.f14017b.setAntiAlias(true);
        this.f14017b.setStrokeWidth(f2);
        this.f14017b.setDither(true);
    }

    @Override // e.t.a.i.p0.a
    public Bitmap a(Context context, BitmapPool bitmapPool, Bitmap bitmap, int i2, int i3) {
        return a(bitmapPool, bitmap);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof l;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f14016a.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f14016a.getBytes(Key.CHARSET));
    }

    public final Bitmap a(BitmapPool bitmapPool, Bitmap bitmap) {
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - min) / 2, (bitmap.getHeight() - min) / 2, min, min);
        Bitmap bitmap2 = bitmapPool.get(min, min, Bitmap.Config.ARGB_8888);
        if (bitmap2 == null) {
            bitmap2 = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f2 = min / 2.0f;
        canvas.drawCircle(f2, f2, f2, paint);
        canvas.drawCircle(f2, f2, f2 - (this.f14018c / 2.0f), this.f14017b);
        return bitmap2;
    }
}
