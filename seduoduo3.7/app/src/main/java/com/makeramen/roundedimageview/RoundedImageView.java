package com.makeramen.roundedimageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes2.dex */
public class RoundedImageView extends ImageView {

    /* renamed from: a */
    public static final Shader.TileMode f32554a = Shader.TileMode.CLAMP;

    /* renamed from: b */
    public static final ImageView.ScaleType[] f32555b = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: c */
    public final float[] f32556c;

    /* renamed from: d */
    public Drawable f32557d;

    /* renamed from: e */
    public ColorStateList f32558e;

    /* renamed from: f */
    public float f32559f;

    /* renamed from: g */
    public ColorFilter f32560g;

    /* renamed from: h */
    public boolean f32561h;

    /* renamed from: i */
    public Drawable f32562i;

    /* renamed from: j */
    public boolean f32563j;

    /* renamed from: k */
    public boolean f32564k;

    /* renamed from: l */
    public boolean f32565l;

    /* renamed from: m */
    public int f32566m;

    /* renamed from: n */
    public int f32567n;

    /* renamed from: o */
    public ImageView.ScaleType f32568o;

    /* renamed from: p */
    public Shader.TileMode f32569p;

    /* renamed from: q */
    public Shader.TileMode f32570q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.makeramen.roundedimageview.RoundedImageView$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C45941 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f32571a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f32571a[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32571a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32571a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32571a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32571a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32571a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32571a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundedImageView(Context context) {
        super(context);
        this.f32556c = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.f32558e = ColorStateList.valueOf(WebView.NIGHT_MODE_COLOR);
        this.f32559f = 0.0f;
        this.f32560g = null;
        this.f32561h = false;
        this.f32563j = false;
        this.f32564k = false;
        this.f32565l = false;
        Shader.TileMode tileMode = f32554a;
        this.f32569p = tileMode;
        this.f32570q = tileMode;
    }

    /* renamed from: a */
    public static Shader.TileMode m8591a(int i) {
        if (i == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i != 2) {
            return null;
        }
        return Shader.TileMode.MIRROR;
    }

    /* renamed from: b */
    public final Drawable m8588b() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.f32567n;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f32567n, e);
                this.f32567n = 0;
            }
        }
        return RoundedDrawable.m8595b(drawable);
    }

    /* renamed from: c */
    public final Drawable m8587c() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.f32566m;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f32566m, e);
                this.f32566m = 0;
            }
        }
        return RoundedDrawable.m8595b(drawable);
    }

    /* renamed from: d */
    public final void m8586d() {
        m8590a(this.f32562i, this.f32568o);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @ColorInt
    public int getBorderColor() {
        return this.f32558e.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f32558e;
    }

    public float getBorderWidth() {
        return this.f32559f;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float f = 0.0f;
        for (float f2 : this.f32556c) {
            f = Math.max(f2, f);
        }
        return f;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f32568o;
    }

    public Shader.TileMode getTileModeX() {
        return this.f32569p;
    }

    public Shader.TileMode getTileModeY() {
        return this.f32570q;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f32557d = new ColorDrawable(i);
        setBackgroundDrawable(this.f32557d);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.f32557d = drawable;
        m8589a(true);
        super.setBackgroundDrawable(this.f32557d);
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        if (this.f32567n != i) {
            this.f32567n = i;
            this.f32557d = m8588b();
            setBackgroundDrawable(this.f32557d);
        }
    }

    public void setBorderColor(@ColorInt int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderWidth(@DimenRes int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f32560g != colorFilter) {
            this.f32560g = colorFilter;
            this.f32563j = true;
            this.f32561h = true;
            m8593a();
            invalidate();
        }
    }

    public void setCornerRadius(float f) {
        m8592a(f, f, f, f);
    }

    public void setCornerRadiusDimen(@DimenRes int i) {
        float dimension = getResources().getDimension(i);
        m8592a(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f32566m = 0;
        this.f32562i = RoundedDrawable.m8604a(bitmap);
        m8586d();
        super.setImageDrawable(this.f32562i);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f32566m = 0;
        this.f32562i = RoundedDrawable.m8595b(drawable);
        m8586d();
        super.setImageDrawable(this.f32562i);
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        if (this.f32566m != i) {
            this.f32566m = i;
            this.f32562i = m8587c();
            m8586d();
            super.setImageDrawable(this.f32562i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z) {
        this.f32564k = z;
        m8586d();
        m8589a(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.f32568o != scaleType) {
            this.f32568o = scaleType;
            switch (C45941.f32571a[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            m8586d();
            m8589a(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.f32569p != tileMode) {
            this.f32569p = tileMode;
            m8586d();
            m8589a(false);
            invalidate();
        }
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.f32570q != tileMode) {
            this.f32570q = tileMode;
            m8586d();
            m8589a(false);
            invalidate();
        }
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (!this.f32558e.equals(colorStateList)) {
            if (colorStateList == null) {
                colorStateList = ColorStateList.valueOf(WebView.NIGHT_MODE_COLOR);
            }
            this.f32558e = colorStateList;
            m8586d();
            m8589a(false);
            if (this.f32559f > 0.0f) {
                invalidate();
            }
        }
    }

    public void setBorderWidth(float f) {
        if (this.f32559f != f) {
            this.f32559f = f;
            m8586d();
            m8589a(false);
            invalidate();
        }
    }

    /* renamed from: a */
    public final void m8589a(boolean z) {
        if (this.f32565l) {
            if (z) {
                this.f32557d = RoundedDrawable.m8595b(this.f32557d);
            }
            m8590a(this.f32557d, ImageView.ScaleType.FIT_XY);
        }
    }

    /* renamed from: a */
    public final void m8593a() {
        Drawable drawable = this.f32562i;
        if (drawable != null && this.f32561h) {
            this.f32562i = drawable.mutate();
            if (this.f32563j) {
                this.f32562i.setColorFilter(this.f32560g);
            }
        }
    }

    /* renamed from: a */
    public final void m8590a(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable != null) {
            if (drawable instanceof RoundedDrawable) {
                RoundedDrawable roundedDrawable = (RoundedDrawable) drawable;
                roundedDrawable.m8600a(scaleType).m8607a(this.f32559f).m8605a(this.f32558e).m8599a(this.f32564k).m8602a(this.f32569p).m8596b(this.f32570q);
                float[] fArr = this.f32556c;
                if (fArr != null) {
                    roundedDrawable.m8606a(fArr[0], fArr[1], fArr[2], fArr[3]);
                }
                m8593a();
            } else if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    m8590a(layerDrawable.getDrawable(i), scaleType);
                }
            }
        }
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32556c = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.f32558e = ColorStateList.valueOf(WebView.NIGHT_MODE_COLOR);
        this.f32559f = 0.0f;
        this.f32560g = null;
        this.f32561h = false;
        this.f32563j = false;
        this.f32564k = false;
        this.f32565l = false;
        Shader.TileMode tileMode = f32554a;
        this.f32569p = tileMode;
        this.f32570q = tileMode;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4591R.styleable.RoundedImageView, i, 0);
        int i2 = obtainStyledAttributes.getInt(C4591R.styleable.RoundedImageView_android_scaleType, -1);
        if (i2 >= 0) {
            setScaleType(f32555b[i2]);
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C4591R.styleable.RoundedImageView_riv_corner_radius, -1);
        this.f32556c[0] = obtainStyledAttributes.getDimensionPixelSize(C4591R.styleable.RoundedImageView_riv_corner_radius_top_left, -1);
        this.f32556c[1] = obtainStyledAttributes.getDimensionPixelSize(C4591R.styleable.RoundedImageView_riv_corner_radius_top_right, -1);
        this.f32556c[2] = obtainStyledAttributes.getDimensionPixelSize(C4591R.styleable.RoundedImageView_riv_corner_radius_bottom_right, -1);
        this.f32556c[3] = obtainStyledAttributes.getDimensionPixelSize(C4591R.styleable.RoundedImageView_riv_corner_radius_bottom_left, -1);
        int length = this.f32556c.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            float[] fArr = this.f32556c;
            if (fArr[i3] < 0.0f) {
                fArr[i3] = 0.0f;
            } else {
                z = true;
            }
        }
        if (!z) {
            dimensionPixelSize = dimensionPixelSize < 0.0f ? 0.0f : dimensionPixelSize;
            int length2 = this.f32556c.length;
            for (int i4 = 0; i4 < length2; i4++) {
                this.f32556c[i4] = dimensionPixelSize;
            }
        }
        this.f32559f = obtainStyledAttributes.getDimensionPixelSize(C4591R.styleable.RoundedImageView_riv_border_width, -1);
        if (this.f32559f < 0.0f) {
            this.f32559f = 0.0f;
        }
        this.f32558e = obtainStyledAttributes.getColorStateList(C4591R.styleable.RoundedImageView_riv_border_color);
        if (this.f32558e == null) {
            this.f32558e = ColorStateList.valueOf(WebView.NIGHT_MODE_COLOR);
        }
        this.f32565l = obtainStyledAttributes.getBoolean(C4591R.styleable.RoundedImageView_riv_mutate_background, false);
        this.f32564k = obtainStyledAttributes.getBoolean(C4591R.styleable.RoundedImageView_riv_oval, false);
        int i5 = obtainStyledAttributes.getInt(C4591R.styleable.RoundedImageView_riv_tile_mode, -2);
        if (i5 != -2) {
            setTileModeX(m8591a(i5));
            setTileModeY(m8591a(i5));
        }
        int i6 = obtainStyledAttributes.getInt(C4591R.styleable.RoundedImageView_riv_tile_mode_x, -2);
        if (i6 != -2) {
            setTileModeX(m8591a(i6));
        }
        int i7 = obtainStyledAttributes.getInt(C4591R.styleable.RoundedImageView_riv_tile_mode_y, -2);
        if (i7 != -2) {
            setTileModeY(m8591a(i7));
        }
        m8586d();
        m8589a(true);
        if (this.f32565l) {
            super.setBackgroundDrawable(this.f32557d);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m8592a(float f, float f2, float f3, float f4) {
        float[] fArr = this.f32556c;
        if (fArr[0] != f || fArr[1] != f2 || fArr[2] != f4 || fArr[3] != f3) {
            float[] fArr2 = this.f32556c;
            fArr2[0] = f;
            fArr2[1] = f2;
            fArr2[3] = f3;
            fArr2[2] = f4;
            m8586d();
            m8589a(false);
            invalidate();
        }
    }
}
