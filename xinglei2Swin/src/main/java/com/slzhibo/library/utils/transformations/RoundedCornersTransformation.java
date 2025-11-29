package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

public class RoundedCornersTransformation extends BitmapTransformation {
    private static final String ID = "com.slzhibo.library.utils.transformations.RoundedCornersTransformation.1";
    private static final int VERSION = 1;
    private CornerType cornerType;
    private int diameter;
    private int margin;
    private int radius;

    /* renamed from: com.slzhibo.library.utils.transformations.RoundedCornersTransformation$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType = new int[CornerType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType = r0;
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.ALL;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.TOP_LEFT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.TOP_RIGHT;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.BOTTOM_LEFT;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.BOTTOM_RIGHT;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.TOP;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.BOTTOM;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.LEFT;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r2 = 8;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.RIGHT;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x006e }
            r2 = 9;	 Catch:{ NoSuchFieldError -> 0x006e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.OTHER_TOP_LEFT;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x007a }
            r2 = 10;	 Catch:{ NoSuchFieldError -> 0x007a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x007a }
        L_0x007a:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.OTHER_TOP_RIGHT;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0086 }
            r2 = 11;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0086 }
        L_0x0086:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.OTHER_BOTTOM_LEFT;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0092 }
            r2 = 12;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0092 }
        L_0x0092:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x009e }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.OTHER_BOTTOM_RIGHT;	 Catch:{ NoSuchFieldError -> 0x009e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x009e }
            r2 = 13;	 Catch:{ NoSuchFieldError -> 0x009e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x009e }
        L_0x009e:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.DIAGONAL_FROM_TOP_LEFT;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00aa }
            r2 = 14;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00aa }
        L_0x00aa:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r1 = com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType.DIAGONAL_FROM_TOP_RIGHT;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r2 = 15;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00b6 }
        L_0x00b6:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.transformations.RoundedCornersTransformation.1.<clinit>():void");
        }
    }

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
        this.radius = i;
        this.diameter = this.radius * 2;
        this.margin = i2;
        this.cornerType = cornerType;
    }

    protected Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        context = bitmap.getWidth();
        i = bitmap.getHeight();
        bitmapPool = bitmapPool.get(context, i, Config.ARGB_8888);
        bitmapPool.setHasAlpha(true);
        Canvas canvas = new Canvas(bitmapPool);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        TileMode tileMode = TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        drawRoundRect(canvas, paint, (float) context, (float) i);
        return bitmapPool;
    }

    private void drawRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.margin;
        f -= (float) i;
        f2 -= (float) i;
        int i2;
        RectF rectF;
        switch (AnonymousClass1.$SwitchMap$com$slzhibo$library$utils$transformations$RoundedCornersTransformation$CornerType[this.cornerType.ordinal()]) {
            case 1:
                i2 = this.margin;
                rectF = new RectF((float) i2, (float) i2, f, f2);
                f = this.radius;
                canvas.drawRoundRect(rectF, (float) f, (float) f, paint);
                return;
            case 2:
                drawTopLeftRoundRect(canvas, paint, f, f2);
                return;
            case 3:
                drawTopRightRoundRect(canvas, paint, f, f2);
                return;
            case 4:
                drawBottomLeftRoundRect(canvas, paint, f, f2);
                return;
            case 5:
                drawBottomRightRoundRect(canvas, paint, f, f2);
                return;
            case 6:
                drawTopRoundRect(canvas, paint, f, f2);
                return;
            case 7:
                drawBottomRoundRect(canvas, paint, f, f2);
                return;
            case 8:
                drawLeftRoundRect(canvas, paint, f, f2);
                return;
            case 9:
                drawRightRoundRect(canvas, paint, f, f2);
                return;
            case 10:
                drawOtherTopLeftRoundRect(canvas, paint, f, f2);
                return;
            case 11:
                drawOtherTopRightRoundRect(canvas, paint, f, f2);
                return;
            case 12:
                drawOtherBottomLeftRoundRect(canvas, paint, f, f2);
                return;
            case 13:
                drawOtherBottomRightRoundRect(canvas, paint, f, f2);
                return;
            case 14:
                drawDiagonalFromTopLeftRoundRect(canvas, paint, f, f2);
                return;
            case 15:
                drawDiagonalFromTopRightRoundRect(canvas, paint, f, f2);
                return;
            default:
                i2 = this.margin;
                rectF = new RectF((float) i2, (float) i2, f, f2);
                f = this.radius;
                canvas.drawRoundRect(rectF, (float) f, (float) f, paint);
                return;
        }
    }

    private void drawTopLeftRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.margin;
        float f3 = (float) i;
        float f4 = (float) i;
        int i2 = this.diameter;
        RectF rectF = new RectF(f3, f4, (float) (i + i2), (float) (i + i2));
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        f3 = (float) i;
        int i3 = this.radius;
        canvas.drawRect(new RectF(f3, (float) (i + i3), (float) (i + i3), f2), paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) (this.radius + i), (float) i, f, f2), paint);
    }

    private void drawTopRightRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.diameter;
        float f3 = f - ((float) i);
        int i2 = this.margin;
        RectF rectF = new RectF(f3, (float) i2, f, (float) (i2 + i));
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) i, (float) i, f - ((float) this.radius), f2), paint);
        i = this.radius;
        canvas.drawRect(new RectF(f - ((float) i), (float) (this.margin + i), f, f2), paint);
    }

    private void drawBottomLeftRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.margin;
        float f3 = (float) i;
        int i2 = this.diameter;
        RectF rectF = new RectF(f3, f2 - ((float) i2), (float) (i + i2), f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) i, (float) i, (float) (i + this.diameter), f2 - ((float) this.radius)), paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) (this.radius + i), (float) i, f, f2), paint);
    }

    private void drawBottomRightRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.diameter;
        RectF rectF = new RectF(f - ((float) i), f2 - ((float) i), f, f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) i, (float) i, f - ((float) this.radius), f2), paint);
        i = this.radius;
        canvas.drawRect(new RectF(f - ((float) i), (float) this.margin, f, f2 - ((float) i)), paint);
    }

    private void drawTopRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.margin;
        RectF rectF = new RectF((float) i, (float) i, f, (float) (i + this.diameter));
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) i, (float) (i + this.radius), f, f2), paint);
    }

    private void drawBottomRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF((float) this.margin, f2 - ((float) this.diameter), f, f2);
        int i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) i, (float) i, f, f2 - ((float) this.radius)), paint);
    }

    private void drawLeftRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.margin;
        RectF rectF = new RectF((float) i, (float) i, (float) (i + this.diameter), f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) (this.radius + i), (float) i, f, f2), paint);
    }

    private void drawRightRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(f - ((float) this.diameter), (float) this.margin, f, f2);
        int i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) i, (float) i, f - ((float) this.radius), f2), paint);
    }

    private void drawOtherTopLeftRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF((float) this.margin, f2 - ((float) this.diameter), f, f2);
        int i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        rectF = new RectF(f - ((float) this.diameter), (float) this.margin, f, f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        float f3 = (float) i;
        float f4 = (float) i;
        int i2 = this.radius;
        canvas.drawRect(new RectF(f3, f4, f - ((float) i2), f2 - ((float) i2)), paint);
    }

    private void drawOtherTopRightRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.margin;
        RectF rectF = new RectF((float) i, (float) i, (float) (i + this.diameter), f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        rectF = new RectF((float) this.margin, f2 - ((float) this.diameter), f, f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        int i2 = this.radius;
        canvas.drawRect(new RectF((float) (i + i2), (float) i, f, f2 - ((float) i2)), paint);
    }

    private void drawOtherBottomLeftRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.margin;
        RectF rectF = new RectF((float) i, (float) i, f, (float) (i + this.diameter));
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        rectF = new RectF(f - ((float) this.diameter), (float) this.margin, f, f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        float f3 = (float) i;
        int i2 = this.radius;
        canvas.drawRect(new RectF(f3, (float) (i + i2), f - ((float) i2), f2), paint);
    }

    private void drawOtherBottomRightRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.margin;
        RectF rectF = new RectF((float) i, (float) i, f, (float) (i + this.diameter));
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        rectF = new RectF((float) i, (float) i, (float) (i + this.diameter), f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        int i2 = this.radius;
        canvas.drawRect(new RectF((float) (i + i2), (float) (i + i2), f, f2), paint);
    }

    private void drawDiagonalFromTopLeftRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.margin;
        float f3 = (float) i;
        float f4 = (float) i;
        int i2 = this.diameter;
        RectF rectF = new RectF(f3, f4, (float) (i + i2), (float) (i + i2));
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.diameter;
        rectF = new RectF(f - ((float) i), f2 - ((float) i), f, f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) i, (float) (i + this.radius), f - ((float) this.diameter), f2), paint);
        i = this.margin;
        canvas.drawRect(new RectF((float) (this.diameter + i), (float) i, f, f2 - ((float) this.radius)), paint);
    }

    private void drawDiagonalFromTopRightRoundRect(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.diameter;
        float f3 = f - ((float) i);
        int i2 = this.margin;
        RectF rectF = new RectF(f3, (float) i2, f, (float) (i2 + i));
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        f3 = (float) i;
        i2 = this.diameter;
        rectF = new RectF(f3, f2 - ((float) i2), (float) (i + i2), f2);
        i = this.radius;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        i = this.margin;
        f3 = (float) i;
        float f4 = (float) i;
        i2 = this.radius;
        canvas.drawRect(new RectF(f3, f4, f - ((float) i2), f2 - ((float) i2)), paint);
        i = this.margin;
        int i3 = this.radius;
        canvas.drawRect(new RectF((float) (i + i3), (float) (i + i3), f, f2), paint);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoundedTransformation(radius=");
        stringBuilder.append(this.radius);
        stringBuilder.append(", margin=");
        stringBuilder.append(this.margin);
        stringBuilder.append(", diameter=");
        stringBuilder.append(this.diameter);
        stringBuilder.append(", cornerType=");
        stringBuilder.append(this.cornerType.name());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof RoundedCornersTransformation) {
            RoundedCornersTransformation roundedCornersTransformation = (RoundedCornersTransformation) obj;
            if (roundedCornersTransformation.radius == this.radius && roundedCornersTransformation.diameter == this.diameter && roundedCornersTransformation.margin == this.margin && roundedCornersTransformation.cornerType == this.cornerType) {
                return true;
            }
        }
        return null;
    }

    public int hashCode() {
        return (((ID.hashCode() + (this.radius * 10000)) + (this.diameter * 1000)) + (this.margin * 100)) + (this.cornerType.ordinal() * 10);
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ID);
        stringBuilder.append(this.radius);
        stringBuilder.append(this.diameter);
        stringBuilder.append(this.margin);
        stringBuilder.append(this.cornerType);
        messageDigest.update(stringBuilder.toString().getBytes(Key.CHARSET));
    }
}
