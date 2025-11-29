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
import java.util.HashSet;
import tencent.p252hb.C2249a;
import tencent.p252hb.RoundedDrawable;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class RoundedImageView extends ImageView {

    /* renamed from: p */
    public static final Shader.TileMode f2649p = Shader.TileMode.CLAMP;

    /* renamed from: q */
    public static final ImageView.ScaleType[] f2650q = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: a */
    public final float[] f2651a;

    /* renamed from: b */
    public Drawable f2652b;

    /* renamed from: c */
    public ColorStateList f2653c;

    /* renamed from: d */
    public float f2654d;

    /* renamed from: e */
    public ColorFilter f2655e;

    /* renamed from: f */
    public boolean f2656f;

    /* renamed from: g */
    public Drawable f2657g;

    /* renamed from: h */
    public boolean f2658h;

    /* renamed from: i */
    public boolean f2659i;

    /* renamed from: j */
    public boolean f2660j;

    /* renamed from: k */
    public int f2661k;

    /* renamed from: l */
    public int f2662l;

    /* renamed from: m */
    public ImageView.ScaleType f2663m;

    /* renamed from: n */
    public Shader.TileMode f2664n;

    /* renamed from: o */
    public Shader.TileMode f2665o;

    /* renamed from: com.makeramen.roundedimageview.RoundedImageView$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0462a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2666a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f2666a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2666a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2666a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2666a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2666a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2666a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2666a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundedImageView(Context context) {
        super(context);
        this.f2651a = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.f2653c = ColorStateList.valueOf(-16777216);
        this.f2654d = 0.0f;
        this.f2655e = null;
        this.f2656f = false;
        this.f2658h = false;
        this.f2659i = false;
        this.f2660j = false;
        Shader.TileMode tileMode = f2649p;
        this.f2664n = tileMode;
        this.f2665o = tileMode;
    }

    /* renamed from: b */
    public static Shader.TileMode m11626b(int i) {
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

    /* renamed from: a */
    public final void m11627a() {
        Drawable drawable = this.f2657g;
        if (drawable != null && this.f2656f) {
            Drawable mutate = drawable.mutate();
            this.f2657g = mutate;
            if (this.f2658h) {
                mutate.setColorFilter(this.f2655e);
            }
        }
    }

    /* renamed from: c */
    public void m11625c(float f, float f2, float f3, float f4) {
        float[] fArr = this.f2651a;
        if (fArr[0] != f || fArr[1] != f2 || fArr[2] != f4 || fArr[3] != f3) {
            fArr[0] = f;
            fArr[1] = f2;
            fArr[3] = f3;
            fArr[2] = f4;
            m11622f();
            m11623e(false);
            invalidate();
        }
    }

    /* renamed from: d */
    public final void m11624d(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable != null) {
            boolean z = false;
            if (drawable instanceof RoundedDrawable) {
                RoundedDrawable bVar = (RoundedDrawable) drawable;
                if (scaleType == null) {
                    scaleType = ImageView.ScaleType.FIT_CENTER;
                }
                if (bVar.f10223t != scaleType) {
                    bVar.f10223t = scaleType;
                    bVar.m8297d();
                }
                float f = this.f2654d;
                bVar.f10221r = f;
                bVar.f10212i.setStrokeWidth(f);
                ColorStateList colorStateList = this.f2653c;
                if (colorStateList == null) {
                    colorStateList = ColorStateList.valueOf(0);
                }
                bVar.f10222s = colorStateList;
                bVar.f10212i.setColor(colorStateList.getColorForState(bVar.getState(), -16777216));
                bVar.f10220q = this.f2659i;
                Shader.TileMode tileMode = this.f2664n;
                if (bVar.f10215l != tileMode) {
                    bVar.f10215l = tileMode;
                    bVar.f10217n = true;
                    bVar.invalidateSelf();
                }
                Shader.TileMode tileMode2 = this.f2665o;
                if (bVar.f10216m != tileMode2) {
                    bVar.f10216m = tileMode2;
                    bVar.f10217n = true;
                    bVar.invalidateSelf();
                }
                float[] fArr = this.f2651a;
                if (fArr != null) {
                    float f2 = fArr[0];
                    float f3 = fArr[1];
                    float f4 = fArr[2];
                    float f5 = fArr[3];
                    HashSet hashSet = new HashSet(4);
                    hashSet.add(Float.valueOf(f2));
                    hashSet.add(Float.valueOf(f3));
                    hashSet.add(Float.valueOf(f4));
                    hashSet.add(Float.valueOf(f5));
                    hashSet.remove(Float.valueOf(0.0f));
                    if (hashSet.size() <= 1) {
                        if (!hashSet.isEmpty()) {
                            float floatValue = ((Float) hashSet.iterator().next()).floatValue();
                            if (Float.isInfinite(floatValue) || Float.isNaN(floatValue) || floatValue < 0.0f) {
                                throw new IllegalArgumentException("Invalid radius value: " + floatValue);
                            }
                            bVar.f10218o = floatValue;
                        } else {
                            bVar.f10218o = 0.0f;
                        }
                        boolean[] zArr = bVar.f10219p;
                        zArr[0] = f2 > 0.0f;
                        zArr[1] = f3 > 0.0f;
                        zArr[2] = f4 > 0.0f;
                        if (f5 > 0.0f) {
                            z = true;
                        }
                        zArr[3] = z;
                    } else {
                        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
                    }
                }
                m11627a();
            } else if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    m11624d(layerDrawable.getDrawable(i), scaleType);
                }
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    /* renamed from: e */
    public final void m11623e(boolean z) {
        if (this.f2660j) {
            if (z) {
                this.f2652b = RoundedDrawable.m8299b(this.f2652b);
            }
            m11624d(this.f2652b, ImageView.ScaleType.FIT_XY);
        }
    }

    /* renamed from: f */
    public final void m11622f() {
        m11624d(this.f2657g, this.f2663m);
    }

    public int getBorderColor() {
        return this.f2653c.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f2653c;
    }

    public float getBorderWidth() {
        return this.f2654d;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float f = 0.0f;
        for (float f2 : this.f2651a) {
            f = Math.max(f2, f);
        }
        return f;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f2663m;
    }

    public Shader.TileMode getTileModeX() {
        return this.f2664n;
    }

    public Shader.TileMode getTileModeY() {
        return this.f2665o;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.f2652b = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.f2652b = drawable;
        m11623e(true);
        super.setBackgroundDrawable(this.f2652b);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.f2662l != i) {
            this.f2662l = i;
            Resources resources = getResources();
            Drawable drawable = null;
            if (resources != null) {
                int i2 = this.f2662l;
                if (i2 != 0) {
                    try {
                        drawable = resources.getDrawable(i2);
                    } catch (Exception e) {
                        StringBuilder T = outline.m3646T("Unable to find resource: ");
                        T.append(this.f2662l);
                        Log.w("RoundedImageView", T.toString(), e);
                        this.f2662l = 0;
                    }
                }
                drawable = RoundedDrawable.m8299b(drawable);
            }
            this.f2652b = drawable;
            setBackgroundDrawable(drawable);
        }
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f2655e != colorFilter) {
            this.f2655e = colorFilter;
            this.f2658h = true;
            this.f2656f = true;
            m11627a();
            invalidate();
        }
    }

    public void setCornerRadius(float f) {
        m11625c(f, f, f, f);
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        m11625c(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f2661k = 0;
        int i = RoundedDrawable.f10203u;
        this.f2657g = bitmap != null ? new RoundedDrawable(bitmap) : null;
        m11622f();
        super.setImageDrawable(this.f2657g);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f2661k = 0;
        this.f2657g = RoundedDrawable.m8299b(drawable);
        m11622f();
        super.setImageDrawable(this.f2657g);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (this.f2661k != i) {
            this.f2661k = i;
            Resources resources = getResources();
            Drawable drawable = null;
            if (resources != null) {
                int i2 = this.f2661k;
                if (i2 != 0) {
                    try {
                        drawable = resources.getDrawable(i2);
                    } catch (Exception e) {
                        StringBuilder T = outline.m3646T("Unable to find resource: ");
                        T.append(this.f2661k);
                        Log.w("RoundedImageView", T.toString(), e);
                        this.f2661k = 0;
                    }
                }
                drawable = RoundedDrawable.m8299b(drawable);
            }
            this.f2657g = drawable;
            m11622f();
            super.setImageDrawable(this.f2657g);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z) {
        this.f2659i = z;
        m11622f();
        m11623e(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.f2663m != scaleType) {
            this.f2663m = scaleType;
            switch (C0462a.f2666a[scaleType.ordinal()]) {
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
            m11622f();
            m11623e(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.f2664n != tileMode) {
            this.f2664n = tileMode;
            m11622f();
            m11623e(false);
            invalidate();
        }
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.f2665o != tileMode) {
            this.f2665o = tileMode;
            m11622f();
            m11623e(false);
            invalidate();
        }
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (!this.f2653c.equals(colorStateList)) {
            if (colorStateList == null) {
                colorStateList = ColorStateList.valueOf(-16777216);
            }
            this.f2653c = colorStateList;
            m11622f();
            m11623e(false);
            if (this.f2654d > 0.0f) {
                invalidate();
            }
        }
    }

    public void setBorderWidth(float f) {
        if (this.f2654d != f) {
            this.f2654d = f;
            m11622f();
            m11623e(false);
            invalidate();
        }
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        this.f2651a = fArr;
        this.f2653c = ColorStateList.valueOf(-16777216);
        this.f2654d = 0.0f;
        this.f2655e = null;
        this.f2656f = false;
        this.f2658h = false;
        this.f2659i = false;
        this.f2660j = false;
        Shader.TileMode tileMode = f2649p;
        this.f2664n = tileMode;
        this.f2665o = tileMode;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2249a.f10202a, i, 0);
        int i2 = obtainStyledAttributes.getInt(0, -1);
        if (i2 >= 0) {
            setScaleType(f2650q[i2]);
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(3, -1);
        fArr[0] = obtainStyledAttributes.getDimensionPixelSize(6, -1);
        fArr[1] = obtainStyledAttributes.getDimensionPixelSize(7, -1);
        fArr[2] = obtainStyledAttributes.getDimensionPixelSize(5, -1);
        fArr[3] = obtainStyledAttributes.getDimensionPixelSize(4, -1);
        int length = fArr.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            float[] fArr2 = this.f2651a;
            if (fArr2[i3] < 0.0f) {
                fArr2[i3] = 0.0f;
            } else {
                z = true;
            }
        }
        if (!z) {
            dimensionPixelSize = dimensionPixelSize < 0.0f ? 0.0f : dimensionPixelSize;
            int length2 = this.f2651a.length;
            for (int i4 = 0; i4 < length2; i4++) {
                this.f2651a[i4] = dimensionPixelSize;
            }
        }
        float dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(2, -1);
        this.f2654d = dimensionPixelSize2;
        if (dimensionPixelSize2 < 0.0f) {
            this.f2654d = 0.0f;
        }
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(1);
        this.f2653c = colorStateList;
        if (colorStateList == null) {
            this.f2653c = ColorStateList.valueOf(-16777216);
        }
        this.f2660j = obtainStyledAttributes.getBoolean(8, false);
        this.f2659i = obtainStyledAttributes.getBoolean(9, false);
        int i5 = obtainStyledAttributes.getInt(10, -2);
        if (i5 != -2) {
            setTileModeX(m11626b(i5));
            setTileModeY(m11626b(i5));
        }
        int i6 = obtainStyledAttributes.getInt(11, -2);
        if (i6 != -2) {
            setTileModeX(m11626b(i6));
        }
        int i7 = obtainStyledAttributes.getInt(12, -2);
        if (i7 != -2) {
            setTileModeY(m11626b(i7));
        }
        m11622f();
        m11623e(true);
        if (this.f2660j) {
            super.setBackgroundDrawable(this.f2652b);
        }
        obtainStyledAttributes.recycle();
    }
}
