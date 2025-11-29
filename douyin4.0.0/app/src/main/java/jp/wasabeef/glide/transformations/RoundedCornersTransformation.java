package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class RoundedCornersTransformation extends AbstractC6991a {

    /* renamed from: c */
    private static final int f35289c = 1;

    /* renamed from: d */
    private static final String f35290d = "jp.wasabeef.glide.transformations.RoundedCornersTransformation.1";

    /* renamed from: e */
    private int f35291e;

    /* renamed from: f */
    private int f35292f;

    /* renamed from: g */
    private int f35293g;

    /* renamed from: h */
    private CornerType f35294h;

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

    public RoundedCornersTransformation(int i, int i2) {
        this(i, i2, CornerType.ALL);
    }

    public RoundedCornersTransformation(int i, int i2, CornerType cornerType) {
        this.f35291e = i;
        this.f35292f = this.f35291e * 2;
        this.f35293g = i2;
        this.f35294h = cornerType;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a
    /* renamed from: a */
    protected Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap a = eVar.mo28204a(width, height, Bitmap.Config.ARGB_8888);
        a.setHasAlpha(true);
        Canvas canvas = new Canvas(a);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
        m3963a(canvas, paint, width, height);
        return a;
    }

    /* renamed from: a */
    private void m3963a(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35293g;
        float f3 = f - i;
        float f4 = f2 - i;
        switch (this.f35294h) {
            case ALL:
                int i2 = this.f35293g;
                RectF rectF = new RectF(i2, i2, f3, f4);
                int i3 = this.f35291e;
                canvas.drawRoundRect(rectF, i3, i3, paint);
                return;
            case TOP_LEFT:
                m3962b(canvas, paint, f3, f4);
                return;
            case TOP_RIGHT:
                m3961c(canvas, paint, f3, f4);
                return;
            case BOTTOM_LEFT:
                m3960d(canvas, paint, f3, f4);
                return;
            case BOTTOM_RIGHT:
                m3959e(canvas, paint, f3, f4);
                return;
            case TOP:
                m3958f(canvas, paint, f3, f4);
                return;
            case BOTTOM:
                m3957g(canvas, paint, f3, f4);
                return;
            case LEFT:
                m3956h(canvas, paint, f3, f4);
                return;
            case RIGHT:
                m3955i(canvas, paint, f3, f4);
                return;
            case OTHER_TOP_LEFT:
                m3954j(canvas, paint, f3, f4);
                return;
            case OTHER_TOP_RIGHT:
                m3953k(canvas, paint, f3, f4);
                return;
            case OTHER_BOTTOM_LEFT:
                m3952l(canvas, paint, f3, f4);
                return;
            case OTHER_BOTTOM_RIGHT:
                m3951m(canvas, paint, f3, f4);
                return;
            case DIAGONAL_FROM_TOP_LEFT:
                m3950n(canvas, paint, f3, f4);
                return;
            case DIAGONAL_FROM_TOP_RIGHT:
                m3949o(canvas, paint, f3, f4);
                return;
            default:
                int i4 = this.f35293g;
                RectF rectF2 = new RectF(i4, i4, f3, f4);
                int i5 = this.f35291e;
                canvas.drawRoundRect(rectF2, i5, i5, paint);
                return;
        }
    }

    /* renamed from: b */
    private void m3962b(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35293g;
        int i2 = this.f35292f;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f35291e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f35293g;
        int i5 = this.f35291e;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, f2), paint);
        int i6 = this.f35293g;
        canvas.drawRect(new RectF(this.f35291e + i6, i6, f, f2), paint);
    }

    /* renamed from: c */
    private void m3961c(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35292f;
        int i2 = this.f35293g;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f35291e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f35293g;
        canvas.drawRect(new RectF(i4, i4, f - this.f35291e, f2), paint);
        int i5 = this.f35291e;
        canvas.drawRect(new RectF(f - i5, this.f35293g + i5, f, f2), paint);
    }

    /* renamed from: d */
    private void m3960d(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35293g;
        int i2 = this.f35292f;
        RectF rectF = new RectF(i, f2 - i2, i + i2, f2);
        int i3 = this.f35291e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f35293g;
        canvas.drawRect(new RectF(i4, i4, i4 + this.f35292f, f2 - this.f35291e), paint);
        int i5 = this.f35293g;
        canvas.drawRect(new RectF(this.f35291e + i5, i5, f, f2), paint);
    }

    /* renamed from: e */
    private void m3959e(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35292f;
        RectF rectF = new RectF(f - i, f2 - i, f, f2);
        int i2 = this.f35291e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f35293g;
        canvas.drawRect(new RectF(i3, i3, f - this.f35291e, f2), paint);
        int i4 = this.f35291e;
        canvas.drawRect(new RectF(f - i4, this.f35293g, f, f2 - i4), paint);
    }

    /* renamed from: f */
    private void m3958f(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35293g;
        RectF rectF = new RectF(i, i, f, i + this.f35292f);
        int i2 = this.f35291e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f35293g;
        canvas.drawRect(new RectF(i3, i3 + this.f35291e, f, f2), paint);
    }

    /* renamed from: g */
    private void m3957g(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f35293g, f2 - this.f35292f, f, f2);
        int i = this.f35291e;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f35293g;
        canvas.drawRect(new RectF(i2, i2, f, f2 - this.f35291e), paint);
    }

    /* renamed from: h */
    private void m3956h(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35293g;
        RectF rectF = new RectF(i, i, i + this.f35292f, f2);
        int i2 = this.f35291e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f35293g;
        canvas.drawRect(new RectF(this.f35291e + i3, i3, f, f2), paint);
    }

    /* renamed from: i */
    private void m3955i(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(f - this.f35292f, this.f35293g, f, f2);
        int i = this.f35291e;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f35293g;
        canvas.drawRect(new RectF(i2, i2, f - this.f35291e, f2), paint);
    }

    /* renamed from: j */
    private void m3954j(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f35293g, f2 - this.f35292f, f, f2);
        int i = this.f35291e;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(f - this.f35292f, this.f35293g, f, f2);
        int i2 = this.f35291e;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.f35293g;
        int i4 = this.f35291e;
        canvas.drawRect(new RectF(i3, i3, f - i4, f2 - i4), paint);
    }

    /* renamed from: k */
    private void m3953k(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35293g;
        RectF rectF = new RectF(i, i, i + this.f35292f, f2);
        int i2 = this.f35291e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.f35293g, f2 - this.f35292f, f, f2);
        int i3 = this.f35291e;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f35293g;
        int i5 = this.f35291e;
        canvas.drawRect(new RectF(i4 + i5, i4, f, f2 - i5), paint);
    }

    /* renamed from: l */
    private void m3952l(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35293g;
        RectF rectF = new RectF(i, i, f, i + this.f35292f);
        int i2 = this.f35291e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(f - this.f35292f, this.f35293g, f, f2);
        int i3 = this.f35291e;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f35293g;
        int i5 = this.f35291e;
        canvas.drawRect(new RectF(i4, i4 + i5, f - i5, f2), paint);
    }

    /* renamed from: m */
    private void m3951m(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35293g;
        RectF rectF = new RectF(i, i, f, i + this.f35292f);
        int i2 = this.f35291e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f35293g;
        RectF rectF2 = new RectF(i3, i3, i3 + this.f35292f, f2);
        int i4 = this.f35291e;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.f35293g;
        int i6 = this.f35291e;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, f, f2), paint);
    }

    /* renamed from: n */
    private void m3950n(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35293g;
        int i2 = this.f35292f;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f35291e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f35292f;
        RectF rectF2 = new RectF(f - i4, f2 - i4, f, f2);
        int i5 = this.f35291e;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.f35293g;
        canvas.drawRect(new RectF(i6, i6 + this.f35291e, f - this.f35292f, f2), paint);
        int i7 = this.f35293g;
        canvas.drawRect(new RectF(this.f35292f + i7, i7, f, f2 - this.f35291e), paint);
    }

    /* renamed from: o */
    private void m3949o(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f35292f;
        int i2 = this.f35293g;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f35291e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f35293g;
        int i5 = this.f35292f;
        RectF rectF2 = new RectF(i4, f2 - i5, i4 + i5, f2);
        int i6 = this.f35291e;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.f35293g;
        int i8 = this.f35291e;
        canvas.drawRect(new RectF(i7, i7, f - i8, f2 - i8), paint);
        int i9 = this.f35293g;
        int i10 = this.f35291e;
        canvas.drawRect(new RectF(i9 + i10, i9 + i10, f, f2), paint);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.f35291e + ", margin=" + this.f35293g + ", diameter=" + this.f35292f + ", cornerType=" + this.f35294h.name() + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof RoundedCornersTransformation) {
            RoundedCornersTransformation roundedCornersTransformation = (RoundedCornersTransformation) obj;
            if (roundedCornersTransformation.f35291e == this.f35291e && roundedCornersTransformation.f35292f == this.f35292f && roundedCornersTransformation.f35293g == this.f35293g && roundedCornersTransformation.f35294h == this.f35294h) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35290d.hashCode() + (this.f35291e * 10000) + (this.f35292f * 1000) + (this.f35293g * 100) + (this.f35294h.ordinal() * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35290d + this.f35291e + this.f35292f + this.f35293g + this.f35294h).getBytes(f13401b));
    }
}
