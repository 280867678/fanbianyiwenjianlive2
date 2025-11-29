package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.google.android.exoplayer2.extractor.p165b.DefaultOggSeeker;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class CropTransformation extends AbstractC5926a {

    /* renamed from: c */
    private static final int f31770c = 1;

    /* renamed from: d */
    private static final String f31771d = "jp.wasabeef.glide.transformations.CropTransformation.1";

    /* renamed from: e */
    private int f31772e;

    /* renamed from: f */
    private int f31773f;

    /* renamed from: g */
    private CropType f31774g;

    /* loaded from: classes2.dex */
    public enum CropType {
        TOP,
        CENTER,
        BOTTOM
    }

    public CropTransformation(int i, int i2) {
        this(i, i2, CropType.CENTER);
    }

    public CropTransformation(int i, int i2, CropType cropType) {
        this.f31774g = CropType.CENTER;
        this.f31772e = i;
        this.f31773f = i2;
        this.f31774g = cropType;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a
    /* renamed from: a */
    protected Bitmap mo3939a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int i3 = this.f31772e;
        if (i3 == 0) {
            i3 = bitmap.getWidth();
        }
        this.f31772e = i3;
        int i4 = this.f31773f;
        if (i4 == 0) {
            i4 = bitmap.getHeight();
        }
        this.f31773f = i4;
        Bitmap a = eVar.mo25071a(this.f31772e, this.f31773f, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        a.setHasAlpha(true);
        float max = Math.max(this.f31772e / bitmap.getWidth(), this.f31773f / bitmap.getHeight());
        float width = bitmap.getWidth() * max;
        float height = max * bitmap.getHeight();
        float f = (this.f31772e - width) / 2.0f;
        float a2 = m3960a(height);
        new Canvas(a).drawBitmap(bitmap, (Rect) null, new RectF(f, a2, width + f, height + a2), (Paint) null);
        return a;
    }

    /* renamed from: a */
    private float m3960a(float f) {
        switch (this.f31774g) {
            case TOP:
                return 0.0f;
            case CENTER:
                return (this.f31773f - f) / 2.0f;
            case BOTTOM:
                return this.f31773f - f;
            default:
                return 0.0f;
        }
    }

    public String toString() {
        return "CropTransformation(width=" + this.f31772e + ", height=" + this.f31773f + ", cropType=" + this.f31774g + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof CropTransformation) {
            CropTransformation cropTransformation = (CropTransformation) obj;
            if (cropTransformation.f31772e == this.f31772e && cropTransformation.f31773f == this.f31773f && cropTransformation.f31774g == this.f31774g) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31771d.hashCode() + (this.f31772e * DefaultOggSeeker.f13855b) + (this.f31773f * 1000) + (this.f31774g.ordinal() * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31771d + this.f31772e + this.f31773f + this.f31774g).getBytes(f11657b));
    }
}
