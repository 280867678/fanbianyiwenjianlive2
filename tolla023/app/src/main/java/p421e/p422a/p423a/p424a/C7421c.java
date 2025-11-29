package p421e.p422a.p423a.p424a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import java.security.MessageDigest;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: e.a.a.a.c */
/* loaded from: classes2.dex */
public class C7421c extends AbstractC7419a {

    /* renamed from: b */
    private int f29847b;

    /* renamed from: c */
    private int f29848c;

    /* renamed from: d */
    private int f29849d;

    /* renamed from: e */
    private EnumC7423b f29850e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e.a.a.a.c$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C7422a {

        /* renamed from: a */
        static final /* synthetic */ int[] f29851a;

        static {
            int[] iArr = new int[EnumC7423b.values().length];
            f29851a = iArr;
            try {
                iArr[EnumC7423b.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29851a[EnumC7423b.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29851a[EnumC7423b.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29851a[EnumC7423b.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29851a[EnumC7423b.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29851a[EnumC7423b.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29851a[EnumC7423b.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f29851a[EnumC7423b.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f29851a[EnumC7423b.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f29851a[EnumC7423b.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f29851a[EnumC7423b.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f29851a[EnumC7423b.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f29851a[EnumC7423b.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f29851a[EnumC7423b.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f29851a[EnumC7423b.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* renamed from: e.a.a.a.c$b */
    /* loaded from: classes2.dex */
    public enum EnumC7423b {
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

    public C7421c(int i, int i2) {
        this(i, i2, EnumC7423b.ALL);
    }

    public C7421c(int i, int i2, EnumC7423b enumC7423b) {
        this.f29847b = i;
        this.f29848c = i * 2;
        this.f29849d = i2;
        this.f29850e = enumC7423b;
    }

    /* renamed from: c */
    private void m2370c(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29849d;
        int i2 = this.f29848c;
        RectF rectF = new RectF(i, f2 - i2, i + i2, f2);
        int i3 = this.f29847b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29849d;
        canvas.drawRect(new RectF(i4, i4, i4 + this.f29848c, f2 - this.f29847b), paint);
        int i5 = this.f29849d;
        canvas.drawRect(new RectF(this.f29847b + i5, i5, f, f2), paint);
    }

    /* renamed from: d */
    private void m2369d(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29848c;
        RectF rectF = new RectF(f - i, f2 - i, f, f2);
        int i2 = this.f29847b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f29849d;
        canvas.drawRect(new RectF(i3, i3, f - this.f29847b, f2), paint);
        int i4 = this.f29847b;
        canvas.drawRect(new RectF(f - i4, this.f29849d, f, f2 - i4), paint);
    }

    /* renamed from: e */
    private void m2368e(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f29849d, f2 - this.f29848c, f, f2);
        int i = this.f29847b;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f29849d;
        canvas.drawRect(new RectF(i2, i2, f, f2 - this.f29847b), paint);
    }

    /* renamed from: f */
    private void m2367f(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29849d;
        int i2 = this.f29848c;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f29847b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29848c;
        RectF rectF2 = new RectF(f - i4, f2 - i4, f, f2);
        int i5 = this.f29847b;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.f29849d;
        canvas.drawRect(new RectF(i6, i6 + this.f29847b, f - this.f29848c, f2), paint);
        int i7 = this.f29849d;
        canvas.drawRect(new RectF(this.f29848c + i7, i7, f, f2 - this.f29847b), paint);
    }

    /* renamed from: g */
    private void m2366g(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29848c;
        int i2 = this.f29849d;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f29847b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29849d;
        int i5 = this.f29848c;
        RectF rectF2 = new RectF(i4, f2 - i5, i4 + i5, f2);
        int i6 = this.f29847b;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.f29849d;
        int i8 = this.f29847b;
        canvas.drawRect(new RectF(i7, i7, f - i8, f2 - i8), paint);
        int i9 = this.f29849d;
        int i10 = this.f29847b;
        canvas.drawRect(new RectF(i9 + i10, i9 + i10, f, f2), paint);
    }

    /* renamed from: h */
    private void m2365h(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29849d;
        RectF rectF = new RectF(i, i, i + this.f29848c, f2);
        int i2 = this.f29847b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f29849d;
        canvas.drawRect(new RectF(this.f29847b + i3, i3, f, f2), paint);
    }

    /* renamed from: i */
    private void m2364i(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29849d;
        RectF rectF = new RectF(i, i, f, i + this.f29848c);
        int i2 = this.f29847b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(f - this.f29848c, this.f29849d, f, f2);
        int i3 = this.f29847b;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f29849d;
        int i5 = this.f29847b;
        canvas.drawRect(new RectF(i4, i4 + i5, f - i5, f2), paint);
    }

    /* renamed from: j */
    private void m2363j(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29849d;
        RectF rectF = new RectF(i, i, f, i + this.f29848c);
        int i2 = this.f29847b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f29849d;
        RectF rectF2 = new RectF(i3, i3, i3 + this.f29848c, f2);
        int i4 = this.f29847b;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.f29849d;
        int i6 = this.f29847b;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, f, f2), paint);
    }

    /* renamed from: k */
    private void m2362k(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f29849d, f2 - this.f29848c, f, f2);
        int i = this.f29847b;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(f - this.f29848c, this.f29849d, f, f2);
        int i2 = this.f29847b;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.f29849d;
        int i4 = this.f29847b;
        canvas.drawRect(new RectF(i3, i3, f - i4, f2 - i4), paint);
    }

    /* renamed from: l */
    private void m2361l(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29849d;
        RectF rectF = new RectF(i, i, i + this.f29848c, f2);
        int i2 = this.f29847b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.f29849d, f2 - this.f29848c, f, f2);
        int i3 = this.f29847b;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f29849d;
        int i5 = this.f29847b;
        canvas.drawRect(new RectF(i4 + i5, i4, f, f2 - i5), paint);
    }

    /* renamed from: m */
    private void m2360m(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(f - this.f29848c, this.f29849d, f, f2);
        int i = this.f29847b;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f29849d;
        canvas.drawRect(new RectF(i2, i2, f - this.f29847b, f2), paint);
    }

    /* renamed from: n */
    private void m2359n(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF;
        int i = this.f29849d;
        float f3 = f - i;
        float f4 = f2 - i;
        switch (C7422a.f29851a[this.f29850e.ordinal()]) {
            case 1:
                int i2 = this.f29849d;
                rectF = new RectF(i2, i2, f3, f4);
                break;
            case 2:
                m2358o(canvas, paint, f3, f4);
                return;
            case 3:
                m2357p(canvas, paint, f3, f4);
                return;
            case 4:
                m2370c(canvas, paint, f3, f4);
                return;
            case 5:
                m2369d(canvas, paint, f3, f4);
                return;
            case 6:
                m2356q(canvas, paint, f3, f4);
                return;
            case 7:
                m2368e(canvas, paint, f3, f4);
                return;
            case 8:
                m2365h(canvas, paint, f3, f4);
                return;
            case 9:
                m2360m(canvas, paint, f3, f4);
                return;
            case 10:
                m2362k(canvas, paint, f3, f4);
                return;
            case 11:
                m2361l(canvas, paint, f3, f4);
                return;
            case 12:
                m2364i(canvas, paint, f3, f4);
                return;
            case 13:
                m2363j(canvas, paint, f3, f4);
                return;
            case 14:
                m2367f(canvas, paint, f3, f4);
                return;
            case 15:
                m2366g(canvas, paint, f3, f4);
                return;
            default:
                int i3 = this.f29849d;
                rectF = new RectF(i3, i3, f3, f4);
                break;
        }
        int i4 = this.f29847b;
        canvas.drawRoundRect(rectF, i4, i4, paint);
    }

    /* renamed from: o */
    private void m2358o(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29849d;
        int i2 = this.f29848c;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f29847b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29849d;
        int i5 = this.f29847b;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, f2), paint);
        int i6 = this.f29849d;
        canvas.drawRect(new RectF(this.f29847b + i6, i6, f, f2), paint);
    }

    /* renamed from: p */
    private void m2357p(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29848c;
        int i2 = this.f29849d;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f29847b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f29849d;
        canvas.drawRect(new RectF(i4, i4, f - this.f29847b, f2), paint);
        int i5 = this.f29847b;
        canvas.drawRect(new RectF(f - i5, this.f29849d + i5, f, f2), paint);
    }

    /* renamed from: q */
    private void m2356q(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f29849d;
        RectF rectF = new RectF(i, i, f, i + this.f29848c);
        int i2 = this.f29847b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f29849d;
        canvas.drawRect(new RectF(i3, i3 + this.f29847b, f, f2), paint);
    }

    @Override // p421e.p422a.p423a.p424a.AbstractC7419a
    /* renamed from: b */
    protected Bitmap mo2371b(Context context, AbstractC3632e abstractC3632e, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap mo14780d = abstractC3632e.mo14780d(width, height, Bitmap.Config.ARGB_8888);
        mo14780d.setHasAlpha(true);
        Canvas canvas = new Canvas(mo14780d);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        m2359n(canvas, paint, width, height);
        return mo14780d;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C7421c) {
            C7421c c7421c = (C7421c) obj;
            if (c7421c.f29847b == this.f29847b && c7421c.f29848c == this.f29848c && c7421c.f29849d == this.f29849d && c7421c.f29850e == this.f29850e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return 425235636 + (this.f29847b * 10000) + (this.f29848c * IjkMediaCodecInfo.RANK_MAX) + (this.f29849d * 100) + (this.f29850e.ordinal() * 10);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.f29847b + ", margin=" + this.f29849d + ", diameter=" + this.f29848c + ", cornerType=" + this.f29850e.name() + ")";
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.RoundedCornersTransformation.1" + this.f29847b + this.f29848c + this.f29849d + this.f29850e).getBytes(AbstractC3610g.f14260a));
    }
}
