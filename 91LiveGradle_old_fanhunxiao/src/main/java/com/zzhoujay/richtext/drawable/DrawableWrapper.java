package com.zzhoujay.richtext.drawable;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;
import com.zzhoujay.richtext.ImageHolder;

public class DrawableWrapper extends Drawable {
    private Drawable drawable;
    private boolean hasCache;
    private Paint paint = new Paint();
    private float scaleX = 1.0f;
    private float scaleY = 1.0f;
    private DrawableSizeHolder sizeHolder;
    private float translateX = 0.0f;
    private float translateY = 0.0f;

    public DrawableWrapper(ImageHolder imageHolder) {
        this.paint.setAntiAlias(true);
        this.sizeHolder = new DrawableSizeHolder(imageHolder);
        this.hasCache = false;
        setUpBorderHolder(this.sizeHolder.borderHolder);
        setBounds(this.sizeHolder.border);
    }

    public DrawableWrapper(DrawableSizeHolder drawableSizeHolder) {
        this.paint.setAntiAlias(true);
        this.sizeHolder = drawableSizeHolder;
        this.hasCache = true;
        setUpBorderHolder(drawableSizeHolder.borderHolder);
        setBounds(drawableSizeHolder.border);
    }

    public void draw(@NonNull Canvas canvas) {
        Bitmap bitmap;
        canvas.save();
        if (this.drawable != null) {
            canvas.clipRect(getBounds());
            Drawable drawable2 = this.drawable;
            if (!(drawable2 instanceof BitmapDrawable) || ((bitmap = ((BitmapDrawable) drawable2).getBitmap()) != null && !bitmap.isRecycled())) {
                drawImage(canvas);
            } else {
                return;
            }
        }
        drawBorder(canvas);
        canvas.restore();
    }

    private void drawBorder(Canvas canvas) {
        DrawableBorderHolder drawableBorderHolder;
        DrawableSizeHolder drawableSizeHolder = this.sizeHolder;
        if (drawableSizeHolder != null && (drawableBorderHolder = drawableSizeHolder.borderHolder) != null && drawableBorderHolder.isShowBorder()) {
            DrawableSizeHolder drawableSizeHolder2 = this.sizeHolder;
            if (drawableSizeHolder2.border != null) {
                float radius = drawableSizeHolder2.borderHolder.getRadius();
                canvas.drawRoundRect(this.sizeHolder.border, radius, radius, this.paint);
            }
        }
    }

    public void setDrawable(Drawable drawable2) {
        this.drawable = drawable2;
    }

    public void setAlpha(int i) {
        Drawable drawable2 = this.drawable;
        if (drawable2 != null) {
            drawable2.setAlpha(i);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable2 = this.drawable;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        }
    }

    public int getOpacity() {
        Drawable drawable2 = this.drawable;
        if (drawable2 == null) {
            return -2;
        }
        return drawable2.getOpacity();
    }

    public DrawableSizeHolder getSizeHolder() {
        return this.sizeHolder;
    }

    private void setUpBorderHolder(DrawableBorderHolder drawableBorderHolder) {
        if (drawableBorderHolder != null) {
            this.paint.setColor(drawableBorderHolder.getBorderColor());
            this.paint.setStrokeWidth(drawableBorderHolder.getBorderSize());
            this.paint.setStyle(Paint.Style.STROKE);
        }
    }

    public void calculate() {
        int i;
        int i2;
        Drawable drawable2 = this.drawable;
        if (drawable2 instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
            if (bitmap != null && !bitmap.isRecycled()) {
                i = bitmap.getWidth();
                i2 = bitmap.getHeight();
            } else {
                return;
            }
        } else if (drawable2 instanceof GifDrawable) {
            GifDrawable gifDrawable = (GifDrawable) drawable2;
            i = gifDrawable.getWidth();
            i2 = gifDrawable.getHeight();
        } else {
            Rect bounds = drawable2.getBounds();
            i = bounds.width();
            i2 = bounds.height();
        }
        Rect bounds2 = getBounds();
        int width = bounds2.width();
        int height = bounds2.height();
        if (width > 0 && height > 0) {
            DrawableSizeHolder drawableSizeHolder = this.sizeHolder;
            switch (C48621.$SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[(drawableSizeHolder == null ? ImageHolder.ScaleType.none : drawableSizeHolder.scaleType).ordinal()]) {
                case 1:
                    none(i, i2, width, height);
                    return;
                case 2:
                    center(i, i2, width, height);
                    return;
                case 3:
                    centerCrop(i, i2, width, height);
                    return;
                case 4:
                    centerInside(i, i2, width, height);
                    return;
                case 5:
                    fitCenter(i, i2, width, height, 0);
                    return;
                case 6:
                    fitCenter(i, i2, width, height, -1);
                    return;
                case 7:
                    fitCenter(i, i2, width, height, 1);
                    return;
                case 8:
                    fitXY(i, i2, width, height);
                    return;
                case 9:
                    fitAuto(i, i2, width, height);
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.zzhoujay.richtext.drawable.DrawableWrapper$1 */
    public static /* synthetic */ class C48621 {
        static final /* synthetic */ int[] $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType = new int[ImageHolder.ScaleType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|20) */
        /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0040 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x004b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0056 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
        static {
            $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[ImageHolder.ScaleType.none.ordinal()] = 1;
            $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[ImageHolder.ScaleType.center.ordinal()] = 2;
            $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[ImageHolder.ScaleType.center_crop.ordinal()] = 3;
            $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[ImageHolder.ScaleType.center_inside.ordinal()] = 4;
            $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[ImageHolder.ScaleType.fit_center.ordinal()] = 5;
            $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[ImageHolder.ScaleType.fit_start.ordinal()] = 6;
            $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[ImageHolder.ScaleType.fit_end.ordinal()] = 7;
            $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[ImageHolder.ScaleType.fit_xy.ordinal()] = 8;
            $SwitchMap$com$zzhoujay$richtext$ImageHolder$ScaleType[ImageHolder.ScaleType.fit_auto.ordinal()] = 9;
        }
    }

    private void drawImage(Canvas canvas) {
        canvas.save();
        canvas.scale(this.scaleX, this.scaleY);
        canvas.translate(this.translateX, this.translateY);
        this.drawable.draw(canvas);
        canvas.restore();
    }

    private void none(int i, int i2, int i3, int i4) {
        this.translateX = 0.0f;
        this.translateY = 0.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
    }

    private void center(int i, int i2, int i3, int i4) {
        this.translateX = ((float) (i3 - i)) / 2.0f;
        this.translateY = ((float) (i4 - i2)) / 2.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
    }

    private void fitAuto(int i, int i2, int i3, int i4) {
        DrawableSizeHolder drawableSizeHolder;
        float f = (float) i3;
        float f2 = f / ((float) i);
        int i5 = (int) (((float) i2) * f2);
        this.scaleX = f2;
        this.scaleY = f2;
        this.translateX = 0.0f;
        this.translateY = 0.0f;
        setBounds(0, 0, i3, i5);
        if (this.hasCache && (drawableSizeHolder = this.sizeHolder) != null) {
            drawableSizeHolder.border.set(0.0f, 0.0f, f, (float) i5);
        }
    }

    private void fitXY(int i, int i2, int i3, int i4) {
        this.scaleX = ((float) i3) / ((float) i);
        this.scaleY = ((float) i4) / ((float) i2);
        this.translateX = 0.0f;
        this.translateY = 0.0f;
    }

    private void fitCenter(int i, int i2, int i3, int i4, int i5) {
        float f = (float) i3;
        float f2 = (float) i;
        float f3 = f / f2;
        float f4 = (float) i4;
        float f5 = (float) i2;
        float f6 = f4 / f5;
        float min = Math.min(f3, f6);
        boolean z = f3 > f6;
        float f7 = f - (f2 * min);
        float f8 = f7 / 2.0f;
        float f9 = f4 - (f5 * min);
        float f10 = f9 / 2.0f;
        if (i5 < 0) {
            if (z) {
                f8 = 0.0f;
            } else {
                f10 = 0.0f;
            }
        } else if (i5 > 0) {
            if (z) {
                f8 = f7;
            } else {
                f10 = f9;
            }
        }
        this.scaleX = min;
        this.scaleY = min;
        this.translateX = f8 / min;
        this.translateY = f10 / min;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (r0 < 1.0f) goto L_0x001b;
     */
    private void centerInside(int i, int i2, int i3, int i4) {
        float f = (float) i3;
        float f2 = (float) i;
        float f3 = f / f2;
        float f4 = (float) i4;
        float f5 = (float) i2;
        float f6 = f4 / f5;
        if (f3 >= f6) {
            if (f6 < 1.0f) {
                f3 = f6;
                float f7 = f - (f2 * f3);
                float f8 = 2.0f * f3;
                this.translateX = f7 / f8;
                this.translateY = (f4 - (f5 * f3)) / f8;
                this.scaleX = f3;
                this.scaleY = f3;
            }
        }
        f3 = 1.0f;
        float f72 = f - (f2 * f3);
        float f82 = 2.0f * f3;
        this.translateX = f72 / f82;
        this.translateY = (f4 - (f5 * f3)) / f82;
        this.scaleX = f3;
        this.scaleY = f3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (r0 > 1.0f) goto L_0x001b;
     */
    private void centerCrop(int i, int i2, int i3, int i4) {
        float f = (float) i3;
        float f2 = (float) i;
        float f3 = f / f2;
        float f4 = (float) i4;
        float f5 = (float) i2;
        float f6 = f4 / f5;
        if (f3 <= f6) {
            if (f6 > 1.0f) {
                f3 = f6;
                float f7 = f - (f2 * f3);
                float f8 = 2.0f * f3;
                this.translateX = f7 / f8;
                this.translateY = (f4 - (f5 * f3)) / f8;
                this.scaleX = f3;
                this.scaleY = f3;
            }
        }
        f3 = 1.0f;
        float f72 = f - (f2 * f3);
        float f82 = 2.0f * f3;
        this.translateX = f72 / f82;
        this.translateY = (f4 - (f5 * f3)) / f82;
        this.scaleX = f3;
        this.scaleY = f3;
    }

    private void setBounds(RectF rectF) {
        setBounds(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    private void setBounds(float f, float f2, float f3, float f4) {
        setBounds((int) f, (int) f2, (int) f3, (int) f4);
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        DrawableSizeHolder drawableSizeHolder;
        super.setBounds(i, i2, i3, i4);
        if (!this.hasCache && (drawableSizeHolder = this.sizeHolder) != null) {
            drawableSizeHolder.border.set((float) i, (float) i2, (float) i3, (float) i4);
        }
    }

    public void setBounds(@NonNull Rect rect) {
        DrawableSizeHolder drawableSizeHolder;
        super.setBounds(rect);
        if (!this.hasCache && (drawableSizeHolder = this.sizeHolder) != null) {
            drawableSizeHolder.border.set(rect);
        }
    }

    public void setScaleType(ImageHolder.ScaleType scaleType) {
        DrawableSizeHolder drawableSizeHolder;
        if (!this.hasCache && (drawableSizeHolder = this.sizeHolder) != null) {
            drawableSizeHolder.scaleType = scaleType;
        }
    }

    public void setBorderHolder(DrawableBorderHolder drawableBorderHolder) {
        DrawableSizeHolder drawableSizeHolder;
        if (!this.hasCache && (drawableSizeHolder = this.sizeHolder) != null) {
            drawableSizeHolder.borderHolder.set(drawableBorderHolder);
        }
    }

    public boolean isHasCache() {
        return this.hasCache;
    }
}
