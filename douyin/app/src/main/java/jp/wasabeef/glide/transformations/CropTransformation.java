package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.z.e;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class CropTransformation extends jp.wasabeef.glide.transformations.a {
    private static final int f = 1;
    private static final String g = "jp.wasabeef.glide.transformations.CropTransformation.1";

    /* renamed from: c  reason: collision with root package name */
    private int f9807c;

    /* renamed from: d  reason: collision with root package name */
    private int f9808d;
    private CropType e;

    /* loaded from: classes2.dex */
    public enum CropType {
        TOP,
        CENTER,
        BOTTOM
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9809a = new int[CropType.values().length];

        static {
            try {
                f9809a[CropType.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9809a[CropType.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9809a[CropType.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public CropTransformation(int i, int i2) {
        this(i, i2, CropType.CENTER);
    }

    @Override // jp.wasabeef.glide.transformations.a
    protected Bitmap a(@NonNull Context context, @NonNull e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int i3 = this.f9807c;
        if (i3 == 0) {
            i3 = bitmap.getWidth();
        }
        this.f9807c = i3;
        int i4 = this.f9808d;
        if (i4 == 0) {
            i4 = bitmap.getHeight();
        }
        this.f9808d = i4;
        Bitmap a2 = eVar.a(this.f9807c, this.f9808d, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        a2.setHasAlpha(true);
        float max = Math.max(this.f9807c / bitmap.getWidth(), this.f9808d / bitmap.getHeight());
        float width = bitmap.getWidth() * max;
        float height = max * bitmap.getHeight();
        float f2 = (this.f9807c - width) / 2.0f;
        float a3 = a(height);
        new Canvas(a2).drawBitmap(bitmap, (Rect) null, new RectF(f2, a3, width + f2, height + a3), (Paint) null);
        return a2;
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof CropTransformation) {
            CropTransformation cropTransformation = (CropTransformation) obj;
            if (cropTransformation.f9807c == this.f9807c && cropTransformation.f9808d == this.f9808d && cropTransformation.e == this.e) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public int hashCode() {
        return g.hashCode() + (this.f9807c * com.google.android.exoplayer2.e0.q.a.q) + (this.f9808d * 1000) + (this.e.ordinal() * 10);
    }

    public String toString() {
        return "CropTransformation(width=" + this.f9807c + ", height=" + this.f9808d + ", cropType=" + this.e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((g + this.f9807c + this.f9808d + this.e).getBytes(c.f3727b));
    }

    public CropTransformation(int i, int i2, CropType cropType) {
        this.e = CropType.CENTER;
        this.f9807c = i;
        this.f9808d = i2;
        this.e = cropType;
    }

    private float a(float f2) {
        int i = a.f9809a[this.e.ordinal()];
        if (i == 1) {
            return 0.0f;
        }
        if (i == 2) {
            return (this.f9808d - f2) / 2.0f;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.f9808d - f2;
    }
}
