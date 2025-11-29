package p416e.p417a.p418a.p419a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import java.security.MessageDigest;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: e.a.a.a.c */
/* loaded from: classes2.dex */
public class C7079c extends AbstractC7077a {

    /* renamed from: b */
    private int f29089b;

    /* renamed from: c */
    private int f29090c;

    /* renamed from: d */
    private int f29091d;

    /* renamed from: e */
    private EnumC7081b f29092e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e.a.a.a.c$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C7080a {

        /* renamed from: a */
        static final /* synthetic */ int[] f29093a;

        static {
            int[] iArr = new int[EnumC7081b.values().length];
            f29093a = iArr;
            try {
                iArr[EnumC7081b.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29093a[EnumC7081b.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29093a[EnumC7081b.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29093a[EnumC7081b.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29093a[EnumC7081b.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29093a[EnumC7081b.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29093a[EnumC7081b.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f29093a[EnumC7081b.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f29093a[EnumC7081b.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f29093a[EnumC7081b.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f29093a[EnumC7081b.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f29093a[EnumC7081b.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f29093a[EnumC7081b.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f29093a[EnumC7081b.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f29093a[EnumC7081b.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* renamed from: e.a.a.a.c$b */
    /* loaded from: classes2.dex */
    public enum EnumC7081b {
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

    public C7079c(int i, int i2) {
        this(i, i2, EnumC7081b.ALL);
    }

    public C7079c(int i, int i2, EnumC7081b enumC7081b) {
        this.f29089b = i;
        this.f29090c = i * 2;
        this.f29091d = i2;
        this.f29092e = enumC7081b;
    }

    /* renamed from: c */
    private void m2241c(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29091d;
        int i2 = this.f29090c;
        RectF rectF = new RectF(i, f2 - i2, i + i2, f2);
        int i3 = this.f29089b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29091d;
        canvas.drawRect(new RectF(i4, i4, i4 + this.f29090c, f2 - this.f29089b), paint);
        int i5 = this.f29091d;
        canvas.drawRect(new RectF(this.f29089b + i5, i5, f, f2), paint);
    }

    /* renamed from: d */
    private void m2240d(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29090c;
        RectF rectF = new RectF(f - i, f2 - i, f, f2);
        int i2 = this.f29089b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f29091d;
        canvas.drawRect(new RectF(i3, i3, f - this.f29089b, f2), paint);
        int i4 = this.f29089b;
        canvas.drawRect(new RectF(f - i4, this.f29091d, f, f2 - i4), paint);
    }

    /* renamed from: e */
    private void m2239e(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f29091d, f2 - this.f29090c, f, f2);
        int i = this.f29089b;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f29091d;
        canvas.drawRect(new RectF(i2, i2, f, f2 - this.f29089b), paint);
    }

    /* renamed from: f */
    private void m2238f(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29091d;
        int i2 = this.f29090c;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f29089b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29090c;
        RectF rectF2 = new RectF(f - i4, f2 - i4, f, f2);
        int i5 = this.f29089b;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.f29091d;
        canvas.drawRect(new RectF(i6, i6 + this.f29089b, f - this.f29090c, f2), paint);
        int i7 = this.f29091d;
        canvas.drawRect(new RectF(this.f29090c + i7, i7, f, f2 - this.f29089b), paint);
    }

    /* renamed from: g */
    private void m2237g(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29090c;
        int i2 = this.f29091d;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f29089b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29091d;
        int i5 = this.f29090c;
        RectF rectF2 = new RectF(i4, f2 - i5, i4 + i5, f2);
        int i6 = this.f29089b;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.f29091d;
        int i8 = this.f29089b;
        canvas.drawRect(new RectF(i7, i7, f - i8, f2 - i8), paint);
        int i9 = this.f29091d;
        int i10 = this.f29089b;
        canvas.drawRect(new RectF(i9 + i10, i9 + i10, f, f2), paint);
    }

    /* renamed from: h */
    private void m2236h(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29091d;
        RectF rectF = new RectF(i, i, i + this.f29090c, f2);
        int i2 = this.f29089b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f29091d;
        canvas.drawRect(new RectF(this.f29089b + i3, i3, f, f2), paint);
    }

    /* renamed from: i */
    private void m2235i(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29091d;
        RectF rectF = new RectF(i, i, f, i + this.f29090c);
        int i2 = this.f29089b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(f - this.f29090c, this.f29091d, f, f2);
        int i3 = this.f29089b;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f29091d;
        int i5 = this.f29089b;
        canvas.drawRect(new RectF(i4, i4 + i5, f - i5, f2), paint);
    }

    /* renamed from: j */
    private void m2234j(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29091d;
        RectF rectF = new RectF(i, i, f, i + this.f29090c);
        int i2 = this.f29089b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f29091d;
        RectF rectF2 = new RectF(i3, i3, i3 + this.f29090c, f2);
        int i4 = this.f29089b;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.f29091d;
        int i6 = this.f29089b;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, f, f2), paint);
    }

    /* renamed from: k */
    private void m2233k(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f29091d, f2 - this.f29090c, f, f2);
        int i = this.f29089b;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(f - this.f29090c, this.f29091d, f, f2);
        int i2 = this.f29089b;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.f29091d;
        int i4 = this.f29089b;
        canvas.drawRect(new RectF(i3, i3, f - i4, f2 - i4), paint);
    }

    /* renamed from: l */
    private void m2232l(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29091d;
        RectF rectF = new RectF(i, i, i + this.f29090c, f2);
        int i2 = this.f29089b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.f29091d, f2 - this.f29090c, f, f2);
        int i3 = this.f29089b;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f29091d;
        int i5 = this.f29089b;
        canvas.drawRect(new RectF(i4 + i5, i4, f, f2 - i5), paint);
    }

    /* renamed from: m */
    private void m2231m(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(f - this.f29090c, this.f29091d, f, f2);
        int i = this.f29089b;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f29091d;
        canvas.drawRect(new RectF(i2, i2, f - this.f29089b, f2), paint);
    }

    /* renamed from: n */
    private void m2230n(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF;
        int i = this.f29091d;
        float f3 = f - i;
        float f4 = f2 - i;
        switch (C7080a.f29093a[this.f29092e.ordinal()]) {
            case 1:
                int i2 = this.f29091d;
                rectF = new RectF(i2, i2, f3, f4);
                break;
            case 2:
                m2229o(canvas, paint, f3, f4);
                return;
            case 3:
                m2228p(canvas, paint, f3, f4);
                return;
            case 4:
                m2241c(canvas, paint, f3, f4);
                return;
            case 5:
                m2240d(canvas, paint, f3, f4);
                return;
            case 6:
                m2227q(canvas, paint, f3, f4);
                return;
            case 7:
                m2239e(canvas, paint, f3, f4);
                return;
            case 8:
                m2236h(canvas, paint, f3, f4);
                return;
            case 9:
                m2231m(canvas, paint, f3, f4);
                return;
            case 10:
                m2233k(canvas, paint, f3, f4);
                return;
            case 11:
                m2232l(canvas, paint, f3, f4);
                return;
            case 12:
                m2235i(canvas, paint, f3, f4);
                return;
            case 13:
                m2234j(canvas, paint, f3, f4);
                return;
            case 14:
                m2238f(canvas, paint, f3, f4);
                return;
            case 15:
                m2237g(canvas, paint, f3, f4);
                return;
            default:
                int i3 = this.f29091d;
                rectF = new RectF(i3, i3, f3, f4);
                break;
        }
        int i4 = this.f29089b;
        canvas.drawRoundRect(rectF, i4, i4, paint);
    }

    /* renamed from: o */
    private void m2229o(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29091d;
        int i2 = this.f29090c;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f29089b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29091d;
        int i5 = this.f29089b;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, f2), paint);
        int i6 = this.f29091d;
        canvas.drawRect(new RectF(this.f29089b + i6, i6, f, f2), paint);
    }

    /* renamed from: p */
    private void m2228p(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29090c;
        int i2 = this.f29091d;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f29089b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29091d;
        canvas.drawRect(new RectF(i4, i4, f - this.f29089b, f2), paint);
        int i5 = this.f29089b;
        canvas.drawRect(new RectF(f - i5, this.f29091d + i5, f, f2), paint);
    }

    /* renamed from: q */
    private void m2227q(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29091d;
        RectF rectF = new RectF(i, i, f, i + this.f29090c);
        int i2 = this.f29089b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f29091d;
        canvas.drawRect(new RectF(i3, i3 + this.f29089b, f, f2), paint);
    }

    @Override // p416e.p417a.p418a.p419a.AbstractC7077a
    /* renamed from: b */
    protected Bitmap mo2242b(Context context, AbstractC3559e abstractC3559e, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap mo13869d = abstractC3559e.mo13869d(width, height, Bitmap.Config.ARGB_8888);
        mo13869d.setHasAlpha(true);
        Canvas canvas = new Canvas(mo13869d);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        m2230n(canvas, paint, width, height);
        return mo13869d;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C7079c) {
            C7079c c7079c = (C7079c) obj;
            if (c7079c.f29089b == this.f29089b && c7079c.f29090c == this.f29090c && c7079c.f29091d == this.f29091d && c7079c.f29092e == this.f29092e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return 425235636 + (this.f29089b * 10000) + (this.f29090c * IjkMediaCodecInfo.RANK_MAX) + (this.f29091d * 100) + (this.f29092e.ordinal() * 10);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.f29089b + ", margin=" + this.f29091d + ", diameter=" + this.f29090c + ", cornerType=" + this.f29092e.name() + ")";
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.RoundedCornersTransformation.1" + this.f29089b + this.f29090c + this.f29091d + this.f29092e).getBytes(AbstractC3537g.f14087a));
    }
}
