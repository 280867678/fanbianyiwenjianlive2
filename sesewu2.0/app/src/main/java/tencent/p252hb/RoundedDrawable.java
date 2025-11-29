package tencent.p252hb;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.widget.ImageView;
import tencent.p583s1.outline;

/* renamed from: tencent.hb.b */
/* loaded from: classes.dex */
public class RoundedDrawable extends Drawable {

    /* renamed from: u */
    public static final /* synthetic */ int f10203u = 0;

    /* renamed from: c */
    public final RectF f10206c;

    /* renamed from: d */
    public final Bitmap f10207d;

    /* renamed from: e */
    public final Paint f10208e;

    /* renamed from: f */
    public final int f10209f;

    /* renamed from: g */
    public final int f10210g;

    /* renamed from: i */
    public final Paint f10212i;

    /* renamed from: l */
    public Shader.TileMode f10215l;

    /* renamed from: m */
    public Shader.TileMode f10216m;

    /* renamed from: a */
    public final RectF f10204a = new RectF();

    /* renamed from: b */
    public final RectF f10205b = new RectF();

    /* renamed from: h */
    public final RectF f10211h = new RectF();

    /* renamed from: j */
    public final Matrix f10213j = new Matrix();

    /* renamed from: k */
    public final RectF f10214k = new RectF();

    /* renamed from: n */
    public boolean f10217n = true;

    /* renamed from: o */
    public float f10218o = 0.0f;

    /* renamed from: p */
    public final boolean[] f10219p = {true, true, true, true};

    /* renamed from: q */
    public boolean f10220q = false;

    /* renamed from: r */
    public float f10221r = 0.0f;

    /* renamed from: s */
    public ColorStateList f10222s = ColorStateList.valueOf(-16777216);

    /* renamed from: t */
    public ImageView.ScaleType f10223t = ImageView.ScaleType.FIT_CENTER;

    /* compiled from: RoundedDrawable.java */
    /* renamed from: tencent.hb.b$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C2250a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10224a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f10224a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10224a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10224a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10224a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10224a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10224a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10224a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundedDrawable(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f10206c = rectF;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f10215l = tileMode;
        this.f10216m = tileMode;
        this.f10207d = bitmap;
        int width = bitmap.getWidth();
        this.f10209f = width;
        int height = bitmap.getHeight();
        this.f10210g = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f10208e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f10212i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f10222s.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.f10221r);
    }

    /* renamed from: a */
    public static boolean m8300a(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static Drawable m8299b(Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null || (drawable instanceof RoundedDrawable)) {
            return drawable;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), m8299b(layerDrawable.getDrawable(i)));
            }
            return layerDrawable;
        }
        if (drawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable).getBitmap();
        } else {
            try {
                bitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
            } catch (Exception e) {
                e.printStackTrace();
                Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
                bitmap = null;
            }
        }
        return bitmap != null ? new RoundedDrawable(bitmap) : drawable;
    }

    /* renamed from: c */
    public final void m8298c(Canvas canvas) {
        if (!m8300a(this.f10219p) && this.f10218o != 0.0f) {
            RectF rectF = this.f10205b;
            float f = rectF.left;
            float f2 = rectF.top;
            float width = rectF.width() + f;
            float height = this.f10205b.height() + f2;
            float f3 = this.f10218o;
            if (!this.f10219p[0]) {
                this.f10214k.set(f, f2, f + f3, f2 + f3);
                canvas.drawRect(this.f10214k, this.f10208e);
            }
            if (!this.f10219p[1]) {
                this.f10214k.set(width - f3, f2, width, f3);
                canvas.drawRect(this.f10214k, this.f10208e);
            }
            if (!this.f10219p[2]) {
                this.f10214k.set(width - f3, height - f3, width, height);
                canvas.drawRect(this.f10214k, this.f10208e);
            }
            if (!this.f10219p[3]) {
                this.f10214k.set(f, height - f3, f3 + f, height);
                canvas.drawRect(this.f10214k, this.f10208e);
            }
        }
    }

    /* renamed from: d */
    public final void m8297d() {
        float f;
        float f2;
        int i = C2250a.f10224a[this.f10223t.ordinal()];
        if (i == 1) {
            this.f10211h.set(this.f10204a);
            RectF rectF = this.f10211h;
            float f3 = this.f10221r;
            rectF.inset(f3 / 2.0f, f3 / 2.0f);
            this.f10213j.reset();
            this.f10213j.setTranslate((int) outline.m3639a(this.f10211h.width(), this.f10209f, 0.5f, 0.5f), (int) outline.m3639a(this.f10211h.height(), this.f10210g, 0.5f, 0.5f));
        } else if (i == 2) {
            this.f10211h.set(this.f10204a);
            RectF rectF2 = this.f10211h;
            float f4 = this.f10221r;
            rectF2.inset(f4 / 2.0f, f4 / 2.0f);
            this.f10213j.reset();
            float f5 = 0.0f;
            if (this.f10211h.height() * this.f10209f > this.f10211h.width() * this.f10210g) {
                f2 = this.f10211h.height() / this.f10210g;
                f5 = (this.f10211h.width() - (this.f10209f * f2)) * 0.5f;
                f = 0.0f;
            } else {
                f2 = this.f10211h.width() / this.f10209f;
                f = (this.f10211h.height() - (this.f10210g * f2)) * 0.5f;
            }
            this.f10213j.setScale(f2, f2);
            Matrix matrix = this.f10213j;
            float f6 = this.f10221r;
            matrix.postTranslate((f6 / 2.0f) + ((int) (f5 + 0.5f)), (f6 / 2.0f) + ((int) (f + 0.5f)));
        } else if (i == 3) {
            this.f10213j.reset();
            float min = (((float) this.f10209f) > this.f10204a.width() || ((float) this.f10210g) > this.f10204a.height()) ? Math.min(this.f10204a.width() / this.f10209f, this.f10204a.height() / this.f10210g) : 1.0f;
            this.f10213j.setScale(min, min);
            this.f10213j.postTranslate((int) (((this.f10204a.width() - (this.f10209f * min)) * 0.5f) + 0.5f), (int) (((this.f10204a.height() - (this.f10210g * min)) * 0.5f) + 0.5f));
            this.f10211h.set(this.f10206c);
            this.f10213j.mapRect(this.f10211h);
            RectF rectF3 = this.f10211h;
            float f7 = this.f10221r;
            rectF3.inset(f7 / 2.0f, f7 / 2.0f);
            this.f10213j.setRectToRect(this.f10206c, this.f10211h, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.f10211h.set(this.f10206c);
            this.f10213j.setRectToRect(this.f10206c, this.f10204a, Matrix.ScaleToFit.END);
            this.f10213j.mapRect(this.f10211h);
            RectF rectF4 = this.f10211h;
            float f8 = this.f10221r;
            rectF4.inset(f8 / 2.0f, f8 / 2.0f);
            this.f10213j.setRectToRect(this.f10206c, this.f10211h, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.f10211h.set(this.f10206c);
            this.f10213j.setRectToRect(this.f10206c, this.f10204a, Matrix.ScaleToFit.START);
            this.f10213j.mapRect(this.f10211h);
            RectF rectF5 = this.f10211h;
            float f9 = this.f10221r;
            rectF5.inset(f9 / 2.0f, f9 / 2.0f);
            this.f10213j.setRectToRect(this.f10206c, this.f10211h, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.f10211h.set(this.f10206c);
            this.f10213j.setRectToRect(this.f10206c, this.f10204a, Matrix.ScaleToFit.CENTER);
            this.f10213j.mapRect(this.f10211h);
            RectF rectF6 = this.f10211h;
            float f10 = this.f10221r;
            rectF6.inset(f10 / 2.0f, f10 / 2.0f);
            this.f10213j.setRectToRect(this.f10206c, this.f10211h, Matrix.ScaleToFit.FILL);
        } else {
            this.f10211h.set(this.f10204a);
            RectF rectF7 = this.f10211h;
            float f11 = this.f10221r;
            rectF7.inset(f11 / 2.0f, f11 / 2.0f);
            this.f10213j.reset();
            this.f10213j.setRectToRect(this.f10206c, this.f10211h, Matrix.ScaleToFit.FILL);
        }
        this.f10205b.set(this.f10211h);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        if (this.f10217n) {
            BitmapShader bitmapShader = new BitmapShader(this.f10207d, this.f10215l, this.f10216m);
            Shader.TileMode tileMode = this.f10215l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f10216m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f10213j);
            }
            this.f10208e.setShader(bitmapShader);
            this.f10217n = false;
        }
        if (!this.f10220q) {
            boolean[] zArr = this.f10219p;
            int length = zArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                } else if (zArr[i]) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (z) {
                float f = this.f10218o;
                if (this.f10221r > 0.0f) {
                    canvas.drawRoundRect(this.f10205b, f, f, this.f10208e);
                    canvas.drawRoundRect(this.f10211h, f, f, this.f10212i);
                    m8298c(canvas);
                    if (!m8300a(this.f10219p) && this.f10218o != 0.0f) {
                        RectF rectF = this.f10205b;
                        float f2 = rectF.left;
                        float f3 = rectF.top;
                        float width = rectF.width() + f2;
                        float height = this.f10205b.height() + f3;
                        float f4 = this.f10218o;
                        float f5 = this.f10221r / 2.0f;
                        if (!this.f10219p[0]) {
                            canvas.drawLine(f2 - f5, f3, f2 + f4, f3, this.f10212i);
                            canvas.drawLine(f2, f3 - f5, f2, f3 + f4, this.f10212i);
                        }
                        if (!this.f10219p[1]) {
                            canvas.drawLine((width - f4) - f5, f3, width, f3, this.f10212i);
                            canvas.drawLine(width, f3 - f5, width, f3 + f4, this.f10212i);
                        }
                        if (!this.f10219p[2]) {
                            canvas.drawLine((width - f4) - f5, height, width + f5, height, this.f10212i);
                            canvas.drawLine(width, height - f4, width, height, this.f10212i);
                        }
                        if (!this.f10219p[3]) {
                            canvas.drawLine(f2 - f5, height, f2 + f4, height, this.f10212i);
                            canvas.drawLine(f2, height - f4, f2, height, this.f10212i);
                            return;
                        }
                        return;
                    }
                    return;
                }
                canvas.drawRoundRect(this.f10205b, f, f, this.f10208e);
                m8298c(canvas);
                return;
            }
            canvas.drawRect(this.f10205b, this.f10208e);
            if (this.f10221r > 0.0f) {
                canvas.drawRect(this.f10211h, this.f10212i);
            }
        } else if (this.f10221r > 0.0f) {
            canvas.drawOval(this.f10205b, this.f10208e);
            canvas.drawOval(this.f10211h, this.f10212i);
        } else {
            canvas.drawOval(this.f10205b, this.f10208e);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10208e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f10208e.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10210g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10209f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f10222s.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f10204a.set(rect);
        m8297d();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.f10222s.getColorForState(iArr, 0);
        if (this.f10212i.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.f10212i.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f10208e.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10208e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f10208e.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f10208e.setFilterBitmap(z);
        invalidateSelf();
    }
}
