package com.fanchen.imovie.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import com.tencent.smtt.sdk.WebView;
import us.ljj.vip01.C5413R;

/* loaded from: classes.dex */
public class CircleImageView extends ImageView {

    /* renamed from: a */
    public static final ImageView.ScaleType f12871a = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: b */
    public static final Bitmap.Config f12872b = Bitmap.Config.ARGB_8888;

    /* renamed from: c */
    public final RectF f12873c;

    /* renamed from: d */
    public final RectF f12874d;

    /* renamed from: e */
    public final Matrix f12875e;

    /* renamed from: f */
    public final Paint f12876f;

    /* renamed from: g */
    public final Paint f12877g;

    /* renamed from: h */
    public int f12878h;

    /* renamed from: i */
    public int f12879i;

    /* renamed from: j */
    public Bitmap f12880j;

    /* renamed from: k */
    public BitmapShader f12881k;

    /* renamed from: l */
    public int f12882l;

    /* renamed from: m */
    public int f12883m;

    /* renamed from: n */
    public float f12884n;

    /* renamed from: o */
    public float f12885o;

    /* renamed from: p */
    public ColorFilter f12886p;

    /* renamed from: q */
    public boolean f12887q;

    /* renamed from: r */
    public boolean f12888r;

    /* renamed from: s */
    public boolean f12889s;

    public CircleImageView(Context context) {
        super(context);
        this.f12873c = new RectF();
        this.f12874d = new RectF();
        this.f12875e = new Matrix();
        this.f12876f = new Paint();
        this.f12877g = new Paint();
        this.f12878h = WebView.NIGHT_MODE_COLOR;
        this.f12879i = 0;
        m31503a();
    }

    /* renamed from: a */
    public final void m31503a() {
        super.setScaleType(f12871a);
        this.f12887q = true;
        if (this.f12888r) {
            m31501b();
            this.f12888r = false;
        }
    }

    /* renamed from: b */
    public final void m31501b() {
        if (!this.f12887q) {
            this.f12888r = true;
            return;
        }
        Bitmap bitmap = this.f12880j;
        if (bitmap != null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f12881k = new BitmapShader(bitmap, tileMode, tileMode);
            this.f12876f.setAntiAlias(true);
            this.f12876f.setShader(this.f12881k);
            this.f12877g.setStyle(Paint.Style.STROKE);
            this.f12877g.setAntiAlias(true);
            this.f12877g.setColor(this.f12878h);
            this.f12877g.setStrokeWidth(this.f12879i);
            this.f12883m = this.f12880j.getHeight();
            this.f12882l = this.f12880j.getWidth();
            this.f12874d.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f12885o = Math.min((this.f12874d.height() - this.f12879i) / 2.0f, (this.f12874d.width() - this.f12879i) / 2.0f);
            this.f12873c.set(this.f12874d);
            if (!this.f12889s) {
                RectF rectF = this.f12873c;
                int i = this.f12879i;
                rectF.inset(i, i);
            }
            this.f12884n = Math.min(this.f12873c.height() / 2.0f, this.f12873c.width() / 2.0f);
            m31500c();
            invalidate();
        }
    }

    /* renamed from: c */
    public final void m31500c() {
        float f;
        float f2;
        this.f12875e.set(null);
        float f3 = 0.0f;
        if (this.f12882l * this.f12873c.height() > this.f12873c.width() * this.f12883m) {
            f2 = this.f12873c.height() / this.f12883m;
            f = (this.f12873c.width() - (this.f12882l * f2)) * 0.5f;
        } else {
            f2 = this.f12873c.width() / this.f12882l;
            f3 = (this.f12873c.height() - (this.f12883m * f2)) * 0.5f;
            f = 0.0f;
        }
        this.f12875e.setScale(f2, f2);
        Matrix matrix = this.f12875e;
        RectF rectF = this.f12873c;
        matrix.postTranslate(((int) (f + 0.5f)) + rectF.left, ((int) (f3 + 0.5f)) + rectF.top);
        this.f12881k.setLocalMatrix(this.f12875e);
    }

    public int getBorderColor() {
        return this.f12878h;
    }

    public int getBorderWidth() {
        return this.f12879i;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f12871a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getDrawable() != null) {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f12884n, this.f12876f);
            if (this.f12879i != 0) {
                canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f12885o, this.f12877g);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m31501b();
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (z) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(int i) {
        if (i != this.f12878h) {
            this.f12878h = i;
            this.f12877g.setColor(this.f12878h);
            invalidate();
        }
    }

    public void setBorderColorResource(@ColorRes int i) {
        setBorderColor(getContext().getResources().getColor(i));
    }

    public void setBorderOverlay(boolean z) {
        if (z != this.f12889s) {
            this.f12889s = z;
            m31501b();
        }
    }

    public void setBorderWidth(int i) {
        if (i != this.f12879i) {
            this.f12879i = i;
            m31501b();
        }
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.f12886p) {
            this.f12886p = colorFilter;
            this.f12876f.setColorFilter(this.f12886p);
            invalidate();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.f12880j = bitmap;
        m31501b();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.f12880j = m31502a(drawable);
        m31501b();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        super.setImageResource(i);
        this.f12880j = m31502a(getDrawable());
        m31501b();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        this.f12880j = m31502a(getDrawable());
        m31501b();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != f12871a) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    /* renamed from: a */
    public final Bitmap m31502a(Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                bitmap = Bitmap.createBitmap(2, 2, f12872b);
            } else {
                bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f12872b);
            }
            Canvas canvas = new Canvas(bitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmap;
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12873c = new RectF();
        this.f12874d = new RectF();
        this.f12875e = new Matrix();
        this.f12876f = new Paint();
        this.f12877g = new Paint();
        this.f12878h = WebView.NIGHT_MODE_COLOR;
        this.f12879i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.CircleImageView, i, 0);
        this.f12879i = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f12878h = obtainStyledAttributes.getColor(0, WebView.NIGHT_MODE_COLOR);
        this.f12889s = obtainStyledAttributes.getBoolean(1, false);
        obtainStyledAttributes.recycle();
        m31503a();
    }
}
