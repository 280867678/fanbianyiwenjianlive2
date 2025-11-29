package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.google.android.exoplayer2.extractor.p185b.DefaultOggSeeker;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class CropTransformation extends AbstractC6991a {

    /* renamed from: c */
    private static final int f35282c = 1;

    /* renamed from: d */
    private static final String f35283d = "jp.wasabeef.glide.transformations.CropTransformation.1";

    /* renamed from: e */
    private int f35284e;

    /* renamed from: f */
    private int f35285f;

    /* renamed from: g */
    private CropType f35286g;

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
        this.f35286g = CropType.CENTER;
        this.f35284e = i;
        this.f35285f = i2;
        this.f35286g = cropType;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a
    /* renamed from: a */
    protected Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int i3 = this.f35284e;
        if (i3 == 0) {
            i3 = bitmap.getWidth();
        }
        this.f35284e = i3;
        int i4 = this.f35285f;
        if (i4 == 0) {
            i4 = bitmap.getHeight();
        }
        this.f35285f = i4;
        Bitmap a = eVar.mo28204a(this.f35284e, this.f35285f, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        a.setHasAlpha(true);
        float max = Math.max(this.f35284e / bitmap.getWidth(), this.f35285f / bitmap.getHeight());
        float width = bitmap.getWidth() * max;
        float height = max * bitmap.getHeight();
        float f = (this.f35284e - width) / 2.0f;
        float a2 = m3964a(height);
        new Canvas(a).drawBitmap(bitmap, (Rect) null, new RectF(f, a2, width + f, height + a2), (Paint) null);
        return a;
    }

    /* renamed from: a */
    private float m3964a(float f) {
        switch (this.f35286g) {
            case TOP:
                return 0.0f;
            case CENTER:
                return (this.f35285f - f) / 2.0f;
            case BOTTOM:
                return this.f35285f - f;
            default:
                return 0.0f;
        }
    }

    public String toString() {
        return "CropTransformation(width=" + this.f35284e + ", height=" + this.f35285f + ", cropType=" + this.f35286g + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof CropTransformation) {
            CropTransformation cropTransformation = (CropTransformation) obj;
            if (cropTransformation.f35284e == this.f35284e && cropTransformation.f35285f == this.f35285f && cropTransformation.f35286g == this.f35286g) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35283d.hashCode() + (this.f35284e * DefaultOggSeeker.f15881b) + (this.f35285f * 1000) + (this.f35286g.ordinal() * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35283d + this.f35284e + this.f35285f + this.f35286g).getBytes(f13401b));
    }
}
