package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class RoundedCornersTransformation extends AbstractC5926a {

    /* renamed from: c */
    private static final int f31777c = 1;

    /* renamed from: d */
    private static final String f31778d = "jp.wasabeef.glide.transformations.RoundedCornersTransformation.1";

    /* renamed from: e */
    private int f31779e;

    /* renamed from: f */
    private int f31780f;

    /* renamed from: g */
    private int f31781g;

    /* renamed from: h */
    private CornerType f31782h;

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
        this.f31779e = i;
        this.f31780f = this.f31779e * 2;
        this.f31781g = i2;
        this.f31782h = cornerType;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a
    /* renamed from: a */
    protected Bitmap mo3939a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap a = eVar.mo25071a(width, height, Bitmap.Config.ARGB_8888);
        a.setHasAlpha(true);
        Canvas canvas = new Canvas(a);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
        m3959a(canvas, paint, width, height);
        return a;
    }

    /* renamed from: a */
    private void m3959a(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31781g;
        float f3 = f - i;
        float f4 = f2 - i;
        switch (this.f31782h) {
            case ALL:
                int i2 = this.f31781g;
                RectF rectF = new RectF(i2, i2, f3, f4);
                int i3 = this.f31779e;
                canvas.drawRoundRect(rectF, i3, i3, paint);
                return;
            case TOP_LEFT:
                m3958b(canvas, paint, f3, f4);
                return;
            case TOP_RIGHT:
                m3957c(canvas, paint, f3, f4);
                return;
            case BOTTOM_LEFT:
                m3956d(canvas, paint, f3, f4);
                return;
            case BOTTOM_RIGHT:
                m3955e(canvas, paint, f3, f4);
                return;
            case TOP:
                m3954f(canvas, paint, f3, f4);
                return;
            case BOTTOM:
                m3953g(canvas, paint, f3, f4);
                return;
            case LEFT:
                m3952h(canvas, paint, f3, f4);
                return;
            case RIGHT:
                m3951i(canvas, paint, f3, f4);
                return;
            case OTHER_TOP_LEFT:
                m3950j(canvas, paint, f3, f4);
                return;
            case OTHER_TOP_RIGHT:
                m3949k(canvas, paint, f3, f4);
                return;
            case OTHER_BOTTOM_LEFT:
                m3948l(canvas, paint, f3, f4);
                return;
            case OTHER_BOTTOM_RIGHT:
                m3947m(canvas, paint, f3, f4);
                return;
            case DIAGONAL_FROM_TOP_LEFT:
                m3946n(canvas, paint, f3, f4);
                return;
            case DIAGONAL_FROM_TOP_RIGHT:
                m3945o(canvas, paint, f3, f4);
                return;
            default:
                int i4 = this.f31781g;
                RectF rectF2 = new RectF(i4, i4, f3, f4);
                int i5 = this.f31779e;
                canvas.drawRoundRect(rectF2, i5, i5, paint);
                return;
        }
    }

    /* renamed from: b */
    private void m3958b(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31781g;
        int i2 = this.f31780f;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f31779e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f31781g;
        int i5 = this.f31779e;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, f2), paint);
        int i6 = this.f31781g;
        canvas.drawRect(new RectF(this.f31779e + i6, i6, f, f2), paint);
    }

    /* renamed from: c */
    private void m3957c(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31780f;
        int i2 = this.f31781g;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f31779e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f31781g;
        canvas.drawRect(new RectF(i4, i4, f - this.f31779e, f2), paint);
        int i5 = this.f31779e;
        canvas.drawRect(new RectF(f - i5, this.f31781g + i5, f, f2), paint);
    }

    /* renamed from: d */
    private void m3956d(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31781g;
        int i2 = this.f31780f;
        RectF rectF = new RectF(i, f2 - i2, i + i2, f2);
        int i3 = this.f31779e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f31781g;
        canvas.drawRect(new RectF(i4, i4, i4 + this.f31780f, f2 - this.f31779e), paint);
        int i5 = this.f31781g;
        canvas.drawRect(new RectF(this.f31779e + i5, i5, f, f2), paint);
    }

    /* renamed from: e */
    private void m3955e(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31780f;
        RectF rectF = new RectF(f - i, f2 - i, f, f2);
        int i2 = this.f31779e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f31781g;
        canvas.drawRect(new RectF(i3, i3, f - this.f31779e, f2), paint);
        int i4 = this.f31779e;
        canvas.drawRect(new RectF(f - i4, this.f31781g, f, f2 - i4), paint);
    }

    /* renamed from: f */
    private void m3954f(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31781g;
        RectF rectF = new RectF(i, i, f, i + this.f31780f);
        int i2 = this.f31779e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f31781g;
        canvas.drawRect(new RectF(i3, i3 + this.f31779e, f, f2), paint);
    }

    /* renamed from: g */
    private void m3953g(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f31781g, f2 - this.f31780f, f, f2);
        int i = this.f31779e;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f31781g;
        canvas.drawRect(new RectF(i2, i2, f, f2 - this.f31779e), paint);
    }

    /* renamed from: h */
    private void m3952h(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31781g;
        RectF rectF = new RectF(i, i, i + this.f31780f, f2);
        int i2 = this.f31779e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f31781g;
        canvas.drawRect(new RectF(this.f31779e + i3, i3, f, f2), paint);
    }

    /* renamed from: i */
    private void m3951i(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(f - this.f31780f, this.f31781g, f, f2);
        int i = this.f31779e;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.f31781g;
        canvas.drawRect(new RectF(i2, i2, f - this.f31779e, f2), paint);
    }

    /* renamed from: j */
    private void m3950j(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.f31781g, f2 - this.f31780f, f, f2);
        int i = this.f31779e;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(f - this.f31780f, this.f31781g, f, f2);
        int i2 = this.f31779e;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.f31781g;
        int i4 = this.f31779e;
        canvas.drawRect(new RectF(i3, i3, f - i4, f2 - i4), paint);
    }

    /* renamed from: k */
    private void m3949k(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31781g;
        RectF rectF = new RectF(i, i, i + this.f31780f, f2);
        int i2 = this.f31779e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.f31781g, f2 - this.f31780f, f, f2);
        int i3 = this.f31779e;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f31781g;
        int i5 = this.f31779e;
        canvas.drawRect(new RectF(i4 + i5, i4, f, f2 - i5), paint);
    }

    /* renamed from: l */
    private void m3948l(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31781g;
        RectF rectF = new RectF(i, i, f, i + this.f31780f);
        int i2 = this.f31779e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(f - this.f31780f, this.f31781g, f, f2);
        int i3 = this.f31779e;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f31781g;
        int i5 = this.f31779e;
        canvas.drawRect(new RectF(i4, i4 + i5, f - i5, f2), paint);
    }

    /* renamed from: m */
    private void m3947m(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31781g;
        RectF rectF = new RectF(i, i, f, i + this.f31780f);
        int i2 = this.f31779e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f31781g;
        RectF rectF2 = new RectF(i3, i3, i3 + this.f31780f, f2);
        int i4 = this.f31779e;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.f31781g;
        int i6 = this.f31779e;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, f, f2), paint);
    }

    /* renamed from: n */
    private void m3946n(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31781g;
        int i2 = this.f31780f;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.f31779e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f31780f;
        RectF rectF2 = new RectF(f - i4, f2 - i4, f, f2);
        int i5 = this.f31779e;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.f31781g;
        canvas.drawRect(new RectF(i6, i6 + this.f31779e, f - this.f31780f, f2), paint);
        int i7 = this.f31781g;
        canvas.drawRect(new RectF(this.f31780f + i7, i7, f, f2 - this.f31779e), paint);
    }

    /* renamed from: o */
    private void m3945o(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.f31780f;
        int i2 = this.f31781g;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.f31779e;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f31781g;
        int i5 = this.f31780f;
        RectF rectF2 = new RectF(i4, f2 - i5, i4 + i5, f2);
        int i6 = this.f31779e;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.f31781g;
        int i8 = this.f31779e;
        canvas.drawRect(new RectF(i7, i7, f - i8, f2 - i8), paint);
        int i9 = this.f31781g;
        int i10 = this.f31779e;
        canvas.drawRect(new RectF(i9 + i10, i9 + i10, f, f2), paint);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.f31779e + ", margin=" + this.f31781g + ", diameter=" + this.f31780f + ", cornerType=" + this.f31782h.name() + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof RoundedCornersTransformation) {
            RoundedCornersTransformation roundedCornersTransformation = (RoundedCornersTransformation) obj;
            if (roundedCornersTransformation.f31779e == this.f31779e && roundedCornersTransformation.f31780f == this.f31780f && roundedCornersTransformation.f31781g == this.f31781g && roundedCornersTransformation.f31782h == this.f31782h) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31778d.hashCode() + (this.f31779e * 10000) + (this.f31780f * 1000) + (this.f31781g * 100) + (this.f31782h.ordinal() * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31778d + this.f31779e + this.f31780f + this.f31781g + this.f31782h).getBytes(f11657b));
    }
}
