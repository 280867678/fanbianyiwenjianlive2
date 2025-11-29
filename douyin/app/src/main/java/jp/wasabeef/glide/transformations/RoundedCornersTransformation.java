package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.z.e;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class RoundedCornersTransformation extends jp.wasabeef.glide.transformations.a {
    private static final int g = 1;
    private static final String h = "jp.wasabeef.glide.transformations.RoundedCornersTransformation.1";

    /* renamed from: c  reason: collision with root package name */
    private int f9810c;

    /* renamed from: d  reason: collision with root package name */
    private int f9811d;
    private int e;
    private CornerType f;

    /* loaded from: classes2.dex */
    public enum CornerType {
        ALL,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        OTHER_TOP_LEFT,
        OTHER_TOP_RIGHT,
        OTHER_BOTTOM_LEFT,
        OTHER_BOTTOM_RIGHT,
        DIAGONAL_FROM_TOP_LEFT,
        DIAGONAL_FROM_TOP_RIGHT
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9812a = new int[CornerType.values().length];

        static {
            try {
                f9812a[CornerType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9812a[CornerType.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9812a[CornerType.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9812a[CornerType.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9812a[CornerType.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9812a[CornerType.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9812a[CornerType.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9812a[CornerType.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9812a[CornerType.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9812a[CornerType.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9812a[CornerType.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9812a[CornerType.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9812a[CornerType.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9812a[CornerType.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9812a[CornerType.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public RoundedCornersTransformation(int i, int i2) {
        this(i, i2, CornerType.ALL);
    }

    private void b(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f9811d;
        RectF rectF = new RectF(f - i, f2 - i, f, f2);
        int i2 = this.f9810c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.e;
        canvas.drawRect(new RectF(i3, i3, f - this.f9810c, f2), paint);
        int i4 = this.f9810c;
        canvas.drawRect(new RectF(f - i4, this.e, f, f2 - i4), paint);
    }

    private void c(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.e, f2 - this.f9811d, f, f2);
        int i = this.f9810c;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.e;
        canvas.drawRect(new RectF(i2, i2, f, f2 - this.f9810c), paint);
    }

    private void d(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.e;
        int i2 = this.f9811d;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f9810c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f9811d;
        RectF rectF2 = new RectF(f - i4, f2 - i4, f, f2);
        int i5 = this.f9810c;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.e;
        canvas.drawRect(new RectF(i6, i6 + this.f9810c, f - this.f9811d, f2), paint);
        int i7 = this.e;
        canvas.drawRect(new RectF(this.f9811d + i7, i7, f, f2 - this.f9810c), paint);
    }

    private void e(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f9811d;
        int i2 = this.e;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f9810c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.e;
        int i5 = this.f9811d;
        RectF rectF2 = new RectF(i4, f2 - i5, i4 + i5, f2);
        int i6 = this.f9810c;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.e;
        int i8 = this.f9810c;
        canvas.drawRect(new RectF(i7, i7, f - i8, f2 - i8), paint);
        int i9 = this.e;
        int i10 = this.f9810c;
        canvas.drawRect(new RectF(i9 + i10, i9 + i10, f, f2), paint);
    }

    private void f(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.e;
        RectF rectF = new RectF(i, i, i + this.f9811d, f2);
        int i2 = this.f9810c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.e;
        canvas.drawRect(new RectF(this.f9810c + i3, i3, f, f2), paint);
    }

    private void g(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.e;
        RectF rectF = new RectF(i, i, f, i + this.f9811d);
        int i2 = this.f9810c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(f - this.f9811d, this.e, f, f2);
        int i3 = this.f9810c;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.e;
        int i5 = this.f9810c;
        canvas.drawRect(new RectF(i4, i4 + i5, f - i5, f2), paint);
    }

    private void h(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.e;
        RectF rectF = new RectF(i, i, f, i + this.f9811d);
        int i2 = this.f9810c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.e;
        RectF rectF2 = new RectF(i3, i3, i3 + this.f9811d, f2);
        int i4 = this.f9810c;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.e;
        int i6 = this.f9810c;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, f, f2), paint);
    }

    private void i(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.e, f2 - this.f9811d, f, f2);
        int i = this.f9810c;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(f - this.f9811d, this.e, f, f2);
        int i2 = this.f9810c;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.e;
        int i4 = this.f9810c;
        canvas.drawRect(new RectF(i3, i3, f - i4, f2 - i4), paint);
    }

    private void j(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.e;
        RectF rectF = new RectF(i, i, i + this.f9811d, f2);
        int i2 = this.f9810c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.e, f2 - this.f9811d, f, f2);
        int i3 = this.f9810c;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.e;
        int i5 = this.f9810c;
        canvas.drawRect(new RectF(i4 + i5, i4, f, f2 - i5), paint);
    }

    private void k(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(f - this.f9811d, this.e, f, f2);
        int i = this.f9810c;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.e;
        canvas.drawRect(new RectF(i2, i2, f - this.f9810c, f2), paint);
    }

    private void l(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.e;
        float f3 = f - i;
        float f4 = f2 - i;
        switch (a.f9812a[this.f.ordinal()]) {
            case 1:
                int i2 = this.e;
                RectF rectF = new RectF(i2, i2, f3, f4);
                int i3 = this.f9810c;
                canvas.drawRoundRect(rectF, i3, i3, paint);
                return;
            case 2:
                m(canvas, paint, f3, f4);
                return;
            case 3:
                n(canvas, paint, f3, f4);
                return;
            case 4:
                a(canvas, paint, f3, f4);
                return;
            case 5:
                b(canvas, paint, f3, f4);
                return;
            case 6:
                o(canvas, paint, f3, f4);
                return;
            case 7:
                c(canvas, paint, f3, f4);
                return;
            case 8:
                f(canvas, paint, f3, f4);
                return;
            case 9:
                k(canvas, paint, f3, f4);
                return;
            case 10:
                i(canvas, paint, f3, f4);
                return;
            case 11:
                j(canvas, paint, f3, f4);
                return;
            case 12:
                g(canvas, paint, f3, f4);
                return;
            case 13:
                h(canvas, paint, f3, f4);
                return;
            case 14:
                d(canvas, paint, f3, f4);
                return;
            case 15:
                e(canvas, paint, f3, f4);
                return;
            default:
                int i4 = this.e;
                RectF rectF2 = new RectF(i4, i4, f3, f4);
                int i5 = this.f9810c;
                canvas.drawRoundRect(rectF2, i5, i5, paint);
                return;
        }
    }

    private void m(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.e;
        int i2 = this.f9811d;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f9810c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.e;
        int i5 = this.f9810c;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, f2), paint);
        int i6 = this.e;
        canvas.drawRect(new RectF(this.f9810c + i6, i6, f, f2), paint);
    }

    private void n(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f9811d;
        int i2 = this.e;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f9810c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.e;
        canvas.drawRect(new RectF(i4, i4, f - this.f9810c, f2), paint);
        int i5 = this.f9810c;
        canvas.drawRect(new RectF(f - i5, this.e + i5, f, f2), paint);
    }

    private void o(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.e;
        RectF rectF = new RectF(i, i, f, i + this.f9811d);
        int i2 = this.f9810c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.e;
        canvas.drawRect(new RectF(i3, i3 + this.f9810c, f, f2), paint);
    }

    @Override // jp.wasabeef.glide.transformations.a
    protected Bitmap a(@NonNull Context context, @NonNull e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap a2 = eVar.a(width, height, Bitmap.Config.ARGB_8888);
        a2.setHasAlpha(true);
        Canvas canvas = new Canvas(a2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        l(canvas, paint, width, height);
        return a2;
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof RoundedCornersTransformation) {
            RoundedCornersTransformation roundedCornersTransformation = (RoundedCornersTransformation) obj;
            if (roundedCornersTransformation.f9810c == this.f9810c && roundedCornersTransformation.f9811d == this.f9811d && roundedCornersTransformation.e == this.e && roundedCornersTransformation.f == this.f) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public int hashCode() {
        return h.hashCode() + (this.f9810c * 10000) + (this.f9811d * 1000) + (this.e * 100) + (this.f.ordinal() * 10);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.f9810c + ", margin=" + this.e + ", diameter=" + this.f9811d + ", cornerType=" + this.f.name() + ")";
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((h + this.f9810c + this.f9811d + this.e + this.f).getBytes(c.f3727b));
    }

    public RoundedCornersTransformation(int i, int i2, CornerType cornerType) {
        this.f9810c = i;
        this.f9811d = this.f9810c * 2;
        this.e = i2;
        this.f = cornerType;
    }

    private void a(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.e;
        int i2 = this.f9811d;
        RectF rectF = new RectF(i, f2 - i2, i + i2, f2);
        int i3 = this.f9810c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.e;
        canvas.drawRect(new RectF(i4, i4, i4 + this.f9811d, f2 - this.f9810c), paint);
        int i5 = this.e;
        canvas.drawRect(new RectF(this.f9810c + i5, i5, f, f2), paint);
    }
}
