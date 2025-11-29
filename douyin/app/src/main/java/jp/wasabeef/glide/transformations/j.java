package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.z.e;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.l.a;
import jp.wasabeef.glide.transformations.l.b;
import jp.wasabeef.glide.transformations.l.c;

/* compiled from: SupportRSBlurTransformation.java */
/* loaded from: classes2.dex */
public class j extends a {
    private static final int e = 1;
    private static final String f = "jp.wasabeef.glide.transformations.SupportRSBlurTransformation.1";
    private static int g = 25;
    private static int h = 1;

    /* renamed from: c  reason: collision with root package name */
    private int f9829c;

    /* renamed from: d  reason: collision with root package name */
    private int f9830d;

    public j() {
        this(g, h);
    }

    @Override // jp.wasabeef.glide.transformations.a
    protected Bitmap a(@NonNull Context context, @NonNull e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f9830d;
        Bitmap a2 = eVar.a(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a2);
        int i4 = this.f9830d;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (Build.VERSION.SDK_INT < 18) {
            return a.a(a2, this.f9829c, true);
        }
        try {
            return c.a(context, a2, this.f9829c);
        } catch (NoClassDefFoundError unused) {
            return b.a(context, a2, this.f9829c);
        } catch (RuntimeException unused2) {
            return a.a(a2, this.f9829c, true);
        }
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (jVar.f9829c == this.f9829c && jVar.f9830d == this.f9830d) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public int hashCode() {
        return f.hashCode() + (this.f9829c * 1000) + (this.f9830d * 10);
    }

    public String toString() {
        return "SupportRSBlurTransformation(radius=" + this.f9829c + ", sampling=" + this.f9830d + ")";
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f + this.f9829c + this.f9830d).getBytes(com.bumptech.glide.load.c.f3727b));
    }

    public j(int i) {
        this(i, h);
    }

    public j(int i, int i2) {
        this.f9829c = i;
        this.f9830d = i2;
    }
}
