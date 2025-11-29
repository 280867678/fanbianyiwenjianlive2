package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.p314b.FastBlur;
import jp.wasabeef.glide.transformations.p314b.RSBlur;
import jp.wasabeef.glide.transformations.p314b.SupportRSBlur;

/* renamed from: jp.wasabeef.glide.transformations.j */
/* loaded from: classes2.dex */
public class SupportRSBlurTransformation extends AbstractC5926a {

    /* renamed from: c */
    private static final int f31849c = 1;

    /* renamed from: d */
    private static final String f31850d = "jp.wasabeef.glide.transformations.SupportRSBlurTransformation.1";

    /* renamed from: e */
    private static int f31851e = 25;

    /* renamed from: f */
    private static int f31852f = 1;

    /* renamed from: g */
    private int f31853g;

    /* renamed from: h */
    private int f31854h;

    public SupportRSBlurTransformation() {
        this(f31851e, f31852f);
    }

    public SupportRSBlurTransformation(int i) {
        this(i, f31852f);
    }

    public SupportRSBlurTransformation(int i, int i2) {
        this.f31853g = i;
        this.f31854h = i2;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a
    /* renamed from: a */
    protected Bitmap mo3939a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f31854h;
        Bitmap a = eVar.mo25071a(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a);
        int i4 = this.f31854h;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (Build.VERSION.SDK_INT < 18) {
            return FastBlur.m3943a(a, this.f31853g, true);
        }
        try {
            return SupportRSBlur.m3941a(context, a, this.f31853g);
        } catch (NoClassDefFoundError unused) {
            return RSBlur.m3942a(context, a, this.f31853g);
        } catch (RuntimeException unused2) {
            return FastBlur.m3943a(a, this.f31853g, true);
        }
    }

    public String toString() {
        return "SupportRSBlurTransformation(radius=" + this.f31853g + ", sampling=" + this.f31854h + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof SupportRSBlurTransformation) {
            SupportRSBlurTransformation jVar = (SupportRSBlurTransformation) obj;
            if (jVar.f31853g == this.f31853g && jVar.f31854h == this.f31854h) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31850d.hashCode() + (this.f31853g * 1000) + (this.f31854h * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31850d + this.f31853g + this.f31854h).getBytes(f11657b));
    }
}
