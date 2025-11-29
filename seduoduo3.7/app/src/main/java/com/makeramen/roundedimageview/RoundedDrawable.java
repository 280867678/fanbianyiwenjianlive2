package com.makeramen.roundedimageview;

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
import androidx.annotation.NonNull;
import com.tencent.smtt.sdk.WebView;
import java.util.HashSet;

/* loaded from: classes2.dex */
public class RoundedDrawable extends Drawable {

    /* renamed from: d */
    public final Bitmap f32536d;

    /* renamed from: f */
    public final int f32538f;

    /* renamed from: g */
    public final int f32539g;

    /* renamed from: l */
    public Shader.TileMode f32544l;

    /* renamed from: m */
    public Shader.TileMode f32545m;

    /* renamed from: a */
    public final RectF f32533a = new RectF();

    /* renamed from: b */
    public final RectF f32534b = new RectF();

    /* renamed from: c */
    public final RectF f32535c = new RectF();

    /* renamed from: h */
    public final RectF f32540h = new RectF();

    /* renamed from: j */
    public final Matrix f32542j = new Matrix();

    /* renamed from: k */
    public final RectF f32543k = new RectF();

    /* renamed from: n */
    public boolean f32546n = true;

    /* renamed from: o */
    public float f32547o = 0.0f;

    /* renamed from: p */
    public final boolean[] f32548p = {true, true, true, true};

    /* renamed from: q */
    public boolean f32549q = false;

    /* renamed from: r */
    public float f32550r = 0.0f;

    /* renamed from: s */
    public ColorStateList f32551s = ColorStateList.valueOf(WebView.NIGHT_MODE_COLOR);

    /* renamed from: t */
    public ImageView.ScaleType f32552t = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: e */
    public final Paint f32537e = new Paint();

    /* renamed from: i */
    public final Paint f32541i = new Paint();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.makeramen.roundedimageview.RoundedDrawable$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C45931 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f32553a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f32553a[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32553a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32553a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32553a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32553a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32553a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32553a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundedDrawable(Bitmap bitmap) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f32544l = tileMode;
        this.f32545m = tileMode;
        this.f32536d = bitmap;
        this.f32538f = bitmap.getWidth();
        this.f32539g = bitmap.getHeight();
        this.f32535c.set(0.0f, 0.0f, this.f32538f, this.f32539g);
        this.f32537e.setStyle(Paint.Style.FILL);
        this.f32537e.setAntiAlias(true);
        this.f32541i.setStyle(Paint.Style.STROKE);
        this.f32541i.setAntiAlias(true);
        this.f32541i.setColor(this.f32551s.getColorForState(getState(), WebView.NIGHT_MODE_COLOR));
        this.f32541i.setStrokeWidth(this.f32550r);
    }

    /* renamed from: a */
    public static RoundedDrawable m8604a(Bitmap bitmap) {
        if (bitmap != null) {
            return new RoundedDrawable(bitmap);
        }
        return null;
    }

    /* renamed from: b */
    public static Drawable m8595b(Drawable drawable) {
        if (drawable == null || (drawable instanceof RoundedDrawable)) {
            return drawable;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), m8595b(layerDrawable.getDrawable(i)));
            }
            return layerDrawable;
        }
        Bitmap a = m8601a(drawable);
        return a != null ? new RoundedDrawable(a) : drawable;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f32546n) {
            BitmapShader bitmapShader = new BitmapShader(this.f32536d, this.f32544l, this.f32545m);
            Shader.TileMode tileMode = this.f32544l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f32545m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f32542j);
            }
            this.f32537e.setShader(bitmapShader);
            this.f32546n = false;
        }
        if (this.f32549q) {
            if (this.f32550r > 0.0f) {
                canvas.drawOval(this.f32534b, this.f32537e);
                canvas.drawOval(this.f32540h, this.f32541i);
                return;
            }
            canvas.drawOval(this.f32534b, this.f32537e);
        } else if (m8594b(this.f32548p)) {
            float f = this.f32547o;
            if (this.f32550r > 0.0f) {
                canvas.drawRoundRect(this.f32534b, f, f, this.f32537e);
                canvas.drawRoundRect(this.f32540h, f, f, this.f32541i);
                m8603a(canvas);
                m8597b(canvas);
                return;
            }
            canvas.drawRoundRect(this.f32534b, f, f, this.f32537e);
            m8603a(canvas);
        } else {
            canvas.drawRect(this.f32534b, this.f32537e);
            if (this.f32550r > 0.0f) {
                canvas.drawRect(this.f32540h, this.f32541i);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f32537e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f32537e.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f32539g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f32538f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f32551s.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.f32533a.set(rect);
        m8608a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.f32551s.getColorForState(iArr, 0);
        if (this.f32541i.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.f32541i.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f32537e.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f32537e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f32537e.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f32537e.setFilterBitmap(z);
        invalidateSelf();
    }

    /* renamed from: a */
    public static Bitmap m8601a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    /* renamed from: b */
    public final void m8597b(Canvas canvas) {
        float f;
        if (!m8598a(this.f32548p) && this.f32547o != 0.0f) {
            RectF rectF = this.f32534b;
            float f2 = rectF.left;
            float f3 = rectF.top;
            float width = rectF.width() + f2;
            float height = f3 + this.f32534b.height();
            float f4 = this.f32547o;
            float f5 = this.f32550r / 2.0f;
            if (!this.f32548p[0]) {
                canvas.drawLine(f2 - f5, f3, f2 + f4, f3, this.f32541i);
                canvas.drawLine(f2, f3 - f5, f2, f3 + f4, this.f32541i);
            }
            if (!this.f32548p[1]) {
                canvas.drawLine((width - f4) - f5, f3, width, f3, this.f32541i);
                canvas.drawLine(width, f3 - f5, width, f3 + f4, this.f32541i);
            }
            if (!this.f32548p[2]) {
                f = f4;
                canvas.drawLine((width - f4) - f5, height, width + f5, height, this.f32541i);
                canvas.drawLine(width, height - f, width, height, this.f32541i);
            } else {
                f = f4;
            }
            if (!this.f32548p[3]) {
                canvas.drawLine(f2 - f5, height, f2 + f, height, this.f32541i);
                canvas.drawLine(f2, height - f, f2, height, this.f32541i);
            }
        }
    }

    /* renamed from: a */
    public final void m8608a() {
        float f;
        float f2;
        int i = C45931.f32553a[this.f32552t.ordinal()];
        if (i == 1) {
            this.f32540h.set(this.f32533a);
            RectF rectF = this.f32540h;
            float f3 = this.f32550r;
            rectF.inset(f3 / 2.0f, f3 / 2.0f);
            this.f32542j.reset();
            this.f32542j.setTranslate((int) (((this.f32540h.width() - this.f32538f) * 0.5f) + 0.5f), (int) (((this.f32540h.height() - this.f32539g) * 0.5f) + 0.5f));
        } else if (i == 2) {
            this.f32540h.set(this.f32533a);
            RectF rectF2 = this.f32540h;
            float f4 = this.f32550r;
            rectF2.inset(f4 / 2.0f, f4 / 2.0f);
            this.f32542j.reset();
            float f5 = 0.0f;
            if (this.f32538f * this.f32540h.height() > this.f32540h.width() * this.f32539g) {
                f2 = this.f32540h.height() / this.f32539g;
                f = (this.f32540h.width() - (this.f32538f * f2)) * 0.5f;
            } else {
                f2 = this.f32540h.width() / this.f32538f;
                f5 = (this.f32540h.height() - (this.f32539g * f2)) * 0.5f;
                f = 0.0f;
            }
            this.f32542j.setScale(f2, f2);
            Matrix matrix = this.f32542j;
            float f6 = this.f32550r;
            matrix.postTranslate(((int) (f + 0.5f)) + (f6 / 2.0f), ((int) (f5 + 0.5f)) + (f6 / 2.0f));
        } else if (i == 3) {
            this.f32542j.reset();
            float min = (((float) this.f32538f) > this.f32533a.width() || ((float) this.f32539g) > this.f32533a.height()) ? Math.min(this.f32533a.width() / this.f32538f, this.f32533a.height() / this.f32539g) : 1.0f;
            this.f32542j.setScale(min, min);
            this.f32542j.postTranslate((int) (((this.f32533a.width() - (this.f32538f * min)) * 0.5f) + 0.5f), (int) (((this.f32533a.height() - (this.f32539g * min)) * 0.5f) + 0.5f));
            this.f32540h.set(this.f32535c);
            this.f32542j.mapRect(this.f32540h);
            RectF rectF3 = this.f32540h;
            float f7 = this.f32550r;
            rectF3.inset(f7 / 2.0f, f7 / 2.0f);
            this.f32542j.setRectToRect(this.f32535c, this.f32540h, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.f32540h.set(this.f32535c);
            this.f32542j.setRectToRect(this.f32535c, this.f32533a, Matrix.ScaleToFit.END);
            this.f32542j.mapRect(this.f32540h);
            RectF rectF4 = this.f32540h;
            float f8 = this.f32550r;
            rectF4.inset(f8 / 2.0f, f8 / 2.0f);
            this.f32542j.setRectToRect(this.f32535c, this.f32540h, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.f32540h.set(this.f32535c);
            this.f32542j.setRectToRect(this.f32535c, this.f32533a, Matrix.ScaleToFit.START);
            this.f32542j.mapRect(this.f32540h);
            RectF rectF5 = this.f32540h;
            float f9 = this.f32550r;
            rectF5.inset(f9 / 2.0f, f9 / 2.0f);
            this.f32542j.setRectToRect(this.f32535c, this.f32540h, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.f32540h.set(this.f32535c);
            this.f32542j.setRectToRect(this.f32535c, this.f32533a, Matrix.ScaleToFit.CENTER);
            this.f32542j.mapRect(this.f32540h);
            RectF rectF6 = this.f32540h;
            float f10 = this.f32550r;
            rectF6.inset(f10 / 2.0f, f10 / 2.0f);
            this.f32542j.setRectToRect(this.f32535c, this.f32540h, Matrix.ScaleToFit.FILL);
        } else {
            this.f32540h.set(this.f32533a);
            RectF rectF7 = this.f32540h;
            float f11 = this.f32550r;
            rectF7.inset(f11 / 2.0f, f11 / 2.0f);
            this.f32542j.reset();
            this.f32542j.setRectToRect(this.f32535c, this.f32540h, Matrix.ScaleToFit.FILL);
        }
        this.f32534b.set(this.f32540h);
    }

    /* renamed from: b */
    public RoundedDrawable m8596b(Shader.TileMode tileMode) {
        if (this.f32545m != tileMode) {
            this.f32545m = tileMode;
            this.f32546n = true;
            invalidateSelf();
        }
        return this;
    }

    /* renamed from: b */
    public static boolean m8594b(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m8603a(Canvas canvas) {
        if (!m8598a(this.f32548p) && this.f32547o != 0.0f) {
            RectF rectF = this.f32534b;
            float f = rectF.left;
            float f2 = rectF.top;
            float width = rectF.width() + f;
            float height = this.f32534b.height() + f2;
            float f3 = this.f32547o;
            if (!this.f32548p[0]) {
                this.f32543k.set(f, f2, f + f3, f2 + f3);
                canvas.drawRect(this.f32543k, this.f32537e);
            }
            if (!this.f32548p[1]) {
                this.f32543k.set(width - f3, f2, width, f3);
                canvas.drawRect(this.f32543k, this.f32537e);
            }
            if (!this.f32548p[2]) {
                this.f32543k.set(width - f3, height - f3, width, height);
                canvas.drawRect(this.f32543k, this.f32537e);
            }
            if (!this.f32548p[3]) {
                this.f32543k.set(f, height - f3, f3 + f, height);
                canvas.drawRect(this.f32543k, this.f32537e);
            }
        }
    }

    /* renamed from: a */
    public RoundedDrawable m8606a(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float floatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (Float.isInfinite(floatValue) || Float.isNaN(floatValue) || floatValue < 0.0f) {
                    throw new IllegalArgumentException("Invalid radius value: " + floatValue);
                }
                this.f32547o = floatValue;
            } else {
                this.f32547o = 0.0f;
            }
            boolean z = false;
            this.f32548p[0] = f > 0.0f;
            this.f32548p[1] = f2 > 0.0f;
            this.f32548p[2] = f3 > 0.0f;
            boolean[] zArr = this.f32548p;
            if (f4 > 0.0f) {
                z = true;
            }
            zArr[3] = z;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    /* renamed from: a */
    public RoundedDrawable m8607a(float f) {
        this.f32550r = f;
        this.f32541i.setStrokeWidth(this.f32550r);
        return this;
    }

    /* renamed from: a */
    public RoundedDrawable m8605a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f32551s = colorStateList;
        this.f32541i.setColor(this.f32551s.getColorForState(getState(), WebView.NIGHT_MODE_COLOR));
        return this;
    }

    /* renamed from: a */
    public RoundedDrawable m8599a(boolean z) {
        this.f32549q = z;
        return this;
    }

    /* renamed from: a */
    public RoundedDrawable m8600a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.f32552t != scaleType) {
            this.f32552t = scaleType;
            m8608a();
        }
        return this;
    }

    /* renamed from: a */
    public RoundedDrawable m8602a(Shader.TileMode tileMode) {
        if (this.f32544l != tileMode) {
            this.f32544l = tileMode;
            this.f32546n = true;
            invalidateSelf();
        }
        return this;
    }

    /* renamed from: a */
    public static boolean m8598a(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }
}
