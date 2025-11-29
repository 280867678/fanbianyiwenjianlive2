package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.p341b.FastBlur;
import jp.wasabeef.glide.transformations.p341b.RSBlur;
import jp.wasabeef.glide.transformations.p341b.SupportRSBlur;

/* renamed from: jp.wasabeef.glide.transformations.j */
/* loaded from: classes2.dex */
public class SupportRSBlurTransformation extends AbstractC6991a {

    /* renamed from: c */
    private static final int f35361c = 1;

    /* renamed from: d */
    private static final String f35362d = "jp.wasabeef.glide.transformations.SupportRSBlurTransformation.1";

    /* renamed from: e */
    private static int f35363e = 25;

    /* renamed from: f */
    private static int f35364f = 1;

    /* renamed from: g */
    private int f35365g;

    /* renamed from: h */
    private int f35366h;

    public SupportRSBlurTransformation() {
        this(f35363e, f35364f);
    }

    public SupportRSBlurTransformation(int i) {
        this(i, f35364f);
    }

    public SupportRSBlurTransformation(int i, int i2) {
        this.f35365g = i;
        this.f35366h = i2;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a
    /* renamed from: a */
    protected Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f35366h;
        Bitmap a = eVar.mo28204a(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a);
        int i4 = this.f35366h;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (Build.VERSION.SDK_INT < 18) {
            return FastBlur.m3947a(a, this.f35365g, true);
        }
        try {
            return SupportRSBlur.m3945a(context, a, this.f35365g);
        } catch (NoClassDefFoundError unused) {
            return RSBlur.m3946a(context, a, this.f35365g);
        } catch (RuntimeException unused2) {
            return FastBlur.m3947a(a, this.f35365g, true);
        }
    }

    public String toString() {
        return "SupportRSBlurTransformation(radius=" + this.f35365g + ", sampling=" + this.f35366h + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof SupportRSBlurTransformation) {
            SupportRSBlurTransformation jVar = (SupportRSBlurTransformation) obj;
            if (jVar.f35365g == this.f35365g && jVar.f35366h == this.f35366h) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35362d.hashCode() + (this.f35365g * 1000) + (this.f35366h * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35362d + this.f35365g + this.f35366h).getBytes(f13401b));
    }
}
