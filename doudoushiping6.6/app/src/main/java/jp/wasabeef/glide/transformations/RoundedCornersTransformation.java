package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class RoundedCornersTransformation extends AbstractC19093a {

    /* renamed from: a */
    private static final int f59648a = 1;

    /* renamed from: b */
    private static final String f59649b = "jp.wasabeef.glide.transformations.RoundedCornersTransformation.1";

    /* renamed from: c */
    private static final byte[] f59650c = f59649b.getBytes(CHARSET);

    /* renamed from: d */
    private int f59651d;

    /* renamed from: e */
    private int f59652e;

    /* renamed from: f */
    private int f59653f;

    /* renamed from: g */
    private CornerType f59654g;

    /* loaded from: classes.dex */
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
        this.f59651d = i;
        this.f59652e = this.f59651d * 2;
        this.f59653f = i2;
        this.f59654g = cornerType;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a
    protected Bitmap transform(@AbstractC0208af Context context, @AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmap2 = bitmapPool.get(width, height, Bitmap.Config.ARGB_8888);
        bitmap2.setHasAlpha(true);
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
        m14612a(canvas, paint, width, height);
        return bitmap2;
    }

    /* renamed from: a */
    private void m14612a(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59653f;
        float f3 = f - i;
        float f4 = f2 - i;
        switch (this.f59654g) {
            case ALL:
                int i2 = this.f59653f;
                RectF rectF = new RectF(i2, i2, f3, f4);
                int i3 = this.f59651d;
                canvas.drawRoundRect(rectF, i3, i3, paint);
                return;
            case TOP_LEFT:
                m14611b(canvas, paint, f3, f4);
                return;
            case TOP_RIGHT:
                m14610c(canvas, paint, f3, f4);
                return;
            case BOTTOM_LEFT:
                m14609d(canvas, paint, f3, f4);
                return;
            case BOTTOM_RIGHT:
                m14608e(canvas, paint, f3, f4);
                return;
            case TOP:
                m14607f(canvas, paint, f3, f4);
                return;
            case BOTTOM:
                m14606g(canvas, paint, f3, f4);
                return;
            case LEFT:
                m14605h(canvas, paint, f3, f4);
                return;
            case RIGHT:
                m14604i(canvas, paint, f3, f4);
                return;
            case OTHER_TOP_LEFT:
                m14603j(canvas, paint, f3, f4);
                return;
            case OTHER_TOP_RIGHT:
                m14602k(canvas, paint, f3, f4);
                return;
            case OTHER_BOTTOM_LEFT:
                m14601l(canvas, paint, f3, f4);
                return;
            case OTHER_BOTTOM_RIGHT:
                m14600m(canvas, paint, f3, f4);
                return;
            case DIAGONAL_FROM_TOP_LEFT:
                m14599n(canvas, paint, f3, f4);
                return;
            case DIAGONAL_FROM_TOP_RIGHT:
                m14598o(canvas, paint, f3, f4);
                return;
            default:
                int i4 = this.f59653f;
                RectF rectF2 = new RectF(i4, i4, f3, f4);
                int i5 = this.f59651d;
                canvas.drawRoundRect(rectF2, i5, i5, paint);
                return;
        }
    }

    /* renamed from: b */
    private void m14611b(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59653f;
        int i2 = this.f59652e;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f59651d;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f59653f;
        int i5 = this.f59651d;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, f2), paint);
        int i6 = this.f59653f;
        canvas.drawRect(new RectF(this.f59651d + i6, i6, f, f2), paint);
    }

    /* renamed from: c */
    private void m14610c(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59652e;
        int i2 = this.f59653f;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f59651d;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f59653f;
        canvas.drawRect(new RectF(i4, i4, f - this.f59651d, f2), paint);
        int i5 = this.f59651d;
        canvas.drawRect(new RectF(f - i5, this.f59653f + i5, f, f2), paint);
    }

    /* renamed from: d */
    private void m14609d(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59653f;
        int i2 = this.f59652e;
        RectF rectF = new RectF(i, f2 - i2, i + i2, f2);
        int i3 = this.f59651d;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f59653f;
        canvas.drawRect(new RectF(i4, i4, i4 + this.f59652e, f2 - this.f59651d), paint);
        int i5 = this.f59653f;
        canvas.drawRect(new RectF(this.f59651d + i5, i5, f, f2), paint);
    }

    /* renamed from: e */
    private void m14608e(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59652e;
        RectF rectF = new RectF(f - i, f2 - i, f, f2);
        int i2 = this.f59651d;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f59653f;
        canvas.drawRect(new RectF(i3, i3, f - this.f59651d, f2), paint);
        int i4 = this.f59651d;
        canvas.drawRect(new RectF(f - i4, this.f59653f, f, f2 - i4), paint);
    }

    /* renamed from: f */
    private void m14607f(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59653f;
        RectF rectF = new RectF(i, i, f, i + this.f59652e);
        int i2 = this.f59651d;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f59653f;
        canvas.drawRect(new RectF(i3, i3 + this.f59651d, f, f2), paint);
    }

    /* renamed from: g */
    private void m14606g(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f59653f, f2 - this.f59652e, f, f2);
        int i = this.f59651d;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f59653f;
        canvas.drawRect(new RectF(i2, i2, f, f2 - this.f59651d), paint);
    }

    /* renamed from: h */
    private void m14605h(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59653f;
        RectF rectF = new RectF(i, i, i + this.f59652e, f2);
        int i2 = this.f59651d;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f59653f;
        canvas.drawRect(new RectF(this.f59651d + i3, i3, f, f2), paint);
    }

    /* renamed from: i */
    private void m14604i(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(f - this.f59652e, this.f59653f, f, f2);
        int i = this.f59651d;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f59653f;
        canvas.drawRect(new RectF(i2, i2, f - this.f59651d, f2), paint);
    }

    /* renamed from: j */
    private void m14603j(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f59653f, f2 - this.f59652e, f, f2);
        int i = this.f59651d;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(f - this.f59652e, this.f59653f, f, f2);
        int i2 = this.f59651d;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.f59653f;
        int i4 = this.f59651d;
        canvas.drawRect(new RectF(i3, i3, f - i4, f2 - i4), paint);
    }

    /* renamed from: k */
    private void m14602k(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59653f;
        RectF rectF = new RectF(i, i, i + this.f59652e, f2);
        int i2 = this.f59651d;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.f59653f, f2 - this.f59652e, f, f2);
        int i3 = this.f59651d;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f59653f;
        int i5 = this.f59651d;
        canvas.drawRect(new RectF(i4 + i5, i4, f, f2 - i5), paint);
    }

    /* renamed from: l */
    private void m14601l(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59653f;
        RectF rectF = new RectF(i, i, f, i + this.f59652e);
        int i2 = this.f59651d;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(f - this.f59652e, this.f59653f, f, f2);
        int i3 = this.f59651d;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f59653f;
        int i5 = this.f59651d;
        canvas.drawRect(new RectF(i4, i4 + i5, f - i5, f2), paint);
    }

    /* renamed from: m */
    private void m14600m(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59653f;
        RectF rectF = new RectF(i, i, f, i + this.f59652e);
        int i2 = this.f59651d;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f59653f;
        RectF rectF2 = new RectF(i3, i3, i3 + this.f59652e, f2);
        int i4 = this.f59651d;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.f59653f;
        int i6 = this.f59651d;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, f, f2), paint);
    }

    /* renamed from: n */
    private void m14599n(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59653f;
        int i2 = this.f59652e;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f59651d;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f59652e;
        RectF rectF2 = new RectF(f - i4, f2 - i4, f, f2);
        int i5 = this.f59651d;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.f59653f;
        canvas.drawRect(new RectF(i6, i6 + this.f59651d, f - this.f59652e, f2), paint);
        int i7 = this.f59653f;
        canvas.drawRect(new RectF(this.f59652e + i7, i7, f, f2 - this.f59651d), paint);
    }

    /* renamed from: o */
    private void m14598o(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f59652e;
        int i2 = this.f59653f;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f59651d;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f59653f;
        int i5 = this.f59652e;
        RectF rectF2 = new RectF(i4, f2 - i5, i4 + i5, f2);
        int i6 = this.f59651d;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.f59653f;
        int i8 = this.f59651d;
        canvas.drawRect(new RectF(i7, i7, f - i8, f2 - i8), paint);
        int i9 = this.f59653f;
        int i10 = this.f59651d;
        canvas.drawRect(new RectF(i9 + i10, i9 + i10, f, f2), paint);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.f59651d + ", margin=" + this.f59653f + ", diameter=" + this.f59652e + ", cornerType=" + this.f59654g.name() + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof RoundedCornersTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59649b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59650c);
    }
}
