package p418e.p419a.p420a.p421a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import java.security.MessageDigest;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: e.a.a.a.c */
/* loaded from: classes2.dex */
public class C7052c extends AbstractC7050a {

    /* renamed from: b */
    private int f26240b;

    /* renamed from: c */
    private int f26241c;

    /* renamed from: d */
    private int f26242d;

    /* renamed from: e */
    private EnumC7054b f26243e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e.a.a.a.c$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C7053a {

        /* renamed from: a */
        static final /* synthetic */ int[] f26244a;

        static {
            int[] iArr = new int[EnumC7054b.values().length];
            f26244a = iArr;
            try {
                iArr[EnumC7054b.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26244a[EnumC7054b.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26244a[EnumC7054b.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26244a[EnumC7054b.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26244a[EnumC7054b.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26244a[EnumC7054b.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26244a[EnumC7054b.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26244a[EnumC7054b.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26244a[EnumC7054b.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26244a[EnumC7054b.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26244a[EnumC7054b.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26244a[EnumC7054b.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26244a[EnumC7054b.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26244a[EnumC7054b.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26244a[EnumC7054b.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* renamed from: e.a.a.a.c$b */
    /* loaded from: classes2.dex */
    public enum EnumC7054b {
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

    public C7052c(int i, int i2) {
        this(i, i2, EnumC7054b.ALL);
    }

    public C7052c(int i, int i2, EnumC7054b enumC7054b) {
        this.f26240b = i;
        this.f26241c = i * 2;
        this.f26242d = i2;
        this.f26243e = enumC7054b;
    }

    /* renamed from: c */
    private void m30215c(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26242d;
        int i2 = this.f26241c;
        RectF rectF = new RectF(i, f2 - i2, i + i2, f2);
        int i3 = this.f26240b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f26242d;
        canvas.drawRect(new RectF(i4, i4, i4 + this.f26241c, f2 - this.f26240b), paint);
        int i5 = this.f26242d;
        canvas.drawRect(new RectF(this.f26240b + i5, i5, f, f2), paint);
    }

    /* renamed from: d */
    private void m30216d(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26241c;
        RectF rectF = new RectF(f - i, f2 - i, f, f2);
        int i2 = this.f26240b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f26242d;
        canvas.drawRect(new RectF(i3, i3, f - this.f26240b, f2), paint);
        int i4 = this.f26240b;
        canvas.drawRect(new RectF(f - i4, this.f26242d, f, f2 - i4), paint);
    }

    /* renamed from: e */
    private void m30217e(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f26242d, f2 - this.f26241c, f, f2);
        int i = this.f26240b;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f26242d;
        canvas.drawRect(new RectF(i2, i2, f, f2 - this.f26240b), paint);
    }

    /* renamed from: f */
    private void m30218f(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26242d;
        int i2 = this.f26241c;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f26240b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f26241c;
        RectF rectF2 = new RectF(f - i4, f2 - i4, f, f2);
        int i5 = this.f26240b;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.f26242d;
        canvas.drawRect(new RectF(i6, i6 + this.f26240b, f - this.f26241c, f2), paint);
        int i7 = this.f26242d;
        canvas.drawRect(new RectF(this.f26241c + i7, i7, f, f2 - this.f26240b), paint);
    }

    /* renamed from: g */
    private void m30219g(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26241c;
        int i2 = this.f26242d;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f26240b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f26242d;
        int i5 = this.f26241c;
        RectF rectF2 = new RectF(i4, f2 - i5, i4 + i5, f2);
        int i6 = this.f26240b;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.f26242d;
        int i8 = this.f26240b;
        canvas.drawRect(new RectF(i7, i7, f - i8, f2 - i8), paint);
        int i9 = this.f26242d;
        int i10 = this.f26240b;
        canvas.drawRect(new RectF(i9 + i10, i9 + i10, f, f2), paint);
    }

    /* renamed from: h */
    private void m30220h(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26242d;
        RectF rectF = new RectF(i, i, i + this.f26241c, f2);
        int i2 = this.f26240b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f26242d;
        canvas.drawRect(new RectF(this.f26240b + i3, i3, f, f2), paint);
    }

    /* renamed from: i */
    private void m30221i(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26242d;
        RectF rectF = new RectF(i, i, f, i + this.f26241c);
        int i2 = this.f26240b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(f - this.f26241c, this.f26242d, f, f2);
        int i3 = this.f26240b;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f26242d;
        int i5 = this.f26240b;
        canvas.drawRect(new RectF(i4, i4 + i5, f - i5, f2), paint);
    }

    /* renamed from: j */
    private void m30222j(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26242d;
        RectF rectF = new RectF(i, i, f, i + this.f26241c);
        int i2 = this.f26240b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f26242d;
        RectF rectF2 = new RectF(i3, i3, i3 + this.f26241c, f2);
        int i4 = this.f26240b;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.f26242d;
        int i6 = this.f26240b;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, f, f2), paint);
    }

    /* renamed from: k */
    private void m30223k(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f26242d, f2 - this.f26241c, f, f2);
        int i = this.f26240b;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(f - this.f26241c, this.f26242d, f, f2);
        int i2 = this.f26240b;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.f26242d;
        int i4 = this.f26240b;
        canvas.drawRect(new RectF(i3, i3, f - i4, f2 - i4), paint);
    }

    /* renamed from: l */
    private void m30224l(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26242d;
        RectF rectF = new RectF(i, i, i + this.f26241c, f2);
        int i2 = this.f26240b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.f26242d, f2 - this.f26241c, f, f2);
        int i3 = this.f26240b;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f26242d;
        int i5 = this.f26240b;
        canvas.drawRect(new RectF(i4 + i5, i4, f, f2 - i5), paint);
    }

    /* renamed from: m */
    private void m30225m(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(f - this.f26241c, this.f26242d, f, f2);
        int i = this.f26240b;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f26242d;
        canvas.drawRect(new RectF(i2, i2, f - this.f26240b, f2), paint);
    }

    /* renamed from: n */
    private void m30226n(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF;
        int i = this.f26242d;
        float f3 = f - i;
        float f4 = f2 - i;
        switch (C7053a.f26244a[this.f26243e.ordinal()]) {
            case 1:
                int i2 = this.f26242d;
                rectF = new RectF(i2, i2, f3, f4);
                break;
            case 2:
                m30227o(canvas, paint, f3, f4);
                return;
            case 3:
                m30228p(canvas, paint, f3, f4);
                return;
            case 4:
                m30215c(canvas, paint, f3, f4);
                return;
            case 5:
                m30216d(canvas, paint, f3, f4);
                return;
            case 6:
                m30229q(canvas, paint, f3, f4);
                return;
            case 7:
                m30217e(canvas, paint, f3, f4);
                return;
            case 8:
                m30220h(canvas, paint, f3, f4);
                return;
            case 9:
                m30225m(canvas, paint, f3, f4);
                return;
            case 10:
                m30223k(canvas, paint, f3, f4);
                return;
            case 11:
                m30224l(canvas, paint, f3, f4);
                return;
            case 12:
                m30221i(canvas, paint, f3, f4);
                return;
            case 13:
                m30222j(canvas, paint, f3, f4);
                return;
            case 14:
                m30218f(canvas, paint, f3, f4);
                return;
            case 15:
                m30219g(canvas, paint, f3, f4);
                return;
            default:
                int i3 = this.f26242d;
                rectF = new RectF(i3, i3, f3, f4);
                break;
        }
        int i4 = this.f26240b;
        canvas.drawRoundRect(rectF, i4, i4, paint);
    }

    /* renamed from: o */
    private void m30227o(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26242d;
        int i2 = this.f26241c;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f26240b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f26242d;
        int i5 = this.f26240b;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, f2), paint);
        int i6 = this.f26242d;
        canvas.drawRect(new RectF(this.f26240b + i6, i6, f, f2), paint);
    }

    /* renamed from: p */
    private void m30228p(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26241c;
        int i2 = this.f26242d;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f26240b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f26242d;
        canvas.drawRect(new RectF(i4, i4, f - this.f26240b, f2), paint);
        int i5 = this.f26240b;
        canvas.drawRect(new RectF(f - i5, this.f26242d + i5, f, f2), paint);
    }

    /* renamed from: q */
    private void m30229q(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f26242d;
        RectF rectF = new RectF(i, i, f, i + this.f26241c);
        int i2 = this.f26240b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f26242d;
        canvas.drawRect(new RectF(i3, i3 + this.f26240b, f, f2), paint);
    }

    @Override // p418e.p419a.p420a.p421a.AbstractC7050a
    /* renamed from: b */
    protected Bitmap mo24793b(Context context, AbstractC3541e abstractC3541e, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap mo13047d = abstractC3541e.mo13047d(width, height, Bitmap.Config.ARGB_8888);
        mo13047d.setHasAlpha(true);
        Canvas canvas = new Canvas(mo13047d);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        m30226n(canvas, paint, width, height);
        return mo13047d;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C7052c) {
            C7052c c7052c = (C7052c) obj;
            if (c7052c.f26240b == this.f26240b && c7052c.f26241c == this.f26241c && c7052c.f26242d == this.f26242d && c7052c.f26243e == this.f26243e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return 425235636 + (this.f26240b * 10000) + (this.f26241c * IjkMediaCodecInfo.RANK_MAX) + (this.f26242d * 100) + (this.f26243e.ordinal() * 10);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.f26240b + ", margin=" + this.f26242d + ", diameter=" + this.f26241c + ", cornerType=" + this.f26243e.name() + ")";
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.RoundedCornersTransformation.1" + this.f26240b + this.f26241c + this.f26242d + this.f26243e).getBytes(AbstractC3519g.f14081a));
    }
}
