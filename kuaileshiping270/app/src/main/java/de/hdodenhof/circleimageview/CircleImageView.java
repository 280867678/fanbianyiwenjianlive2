package de.hdodenhof.circleimageview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;

/* loaded from: classes5.dex */
public class CircleImageView extends ImageView {
    public static final ImageView.ScaleType OooOo = ImageView.ScaleType.CENTER_CROP;
    public static final Bitmap.Config OooOoO0 = Bitmap.Config.ARGB_8888;
    public final Paint OooO;
    public final RectF OooO0Oo;
    public final Matrix OooO0o;
    public final RectF OooO0o0;
    public final Paint OooO0oO;
    public final Paint OooO0oo;
    public int OooOO0;
    public int OooOO0O;
    public int OooOO0o;
    public BitmapShader OooOOO;
    public Bitmap OooOOO0;
    public int OooOOOO;
    public int OooOOOo;
    public float OooOOo;
    public float OooOOo0;
    public ColorFilter OooOOoo;
    public boolean OooOo0;
    public boolean OooOo00;
    public boolean OooOo0O;
    public boolean OooOo0o;

    @RequiresApi(api = 21)
    /* loaded from: classes5.dex */
    public class OooO0O0 extends ViewOutlineProvider {
        public OooO0O0() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (CircleImageView.this.OooOo0o) {
                ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                return;
            }
            Rect rect = new Rect();
            CircleImageView.this.OooO0o0.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void OooO() {
        int i;
        if (!this.OooOo00) {
            this.OooOo0 = true;
        } else if (getWidth() != 0 || getHeight() != 0) {
            if (this.OooOOO0 == null) {
                invalidate();
                return;
            }
            Bitmap bitmap = this.OooOOO0;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.OooOOO = new BitmapShader(bitmap, tileMode, tileMode);
            this.OooO0oO.setAntiAlias(true);
            this.OooO0oO.setDither(true);
            this.OooO0oO.setFilterBitmap(true);
            this.OooO0oO.setShader(this.OooOOO);
            this.OooO0oo.setStyle(Paint.Style.STROKE);
            this.OooO0oo.setAntiAlias(true);
            this.OooO0oo.setColor(this.OooOO0);
            this.OooO0oo.setStrokeWidth(this.OooOO0O);
            this.OooO.setStyle(Paint.Style.FILL);
            this.OooO.setAntiAlias(true);
            this.OooO.setColor(this.OooOO0o);
            this.OooOOOo = this.OooOOO0.getHeight();
            this.OooOOOO = this.OooOOO0.getWidth();
            this.OooO0o0.set(OooO0Oo());
            this.OooOOo = Math.min((this.OooO0o0.height() - this.OooOO0O) / 2.0f, (this.OooO0o0.width() - this.OooOO0O) / 2.0f);
            this.OooO0Oo.set(this.OooO0o0);
            if (!this.OooOo0O && (i = this.OooOO0O) > 0) {
                this.OooO0Oo.inset(i - 1.0f, i - 1.0f);
            }
            this.OooOOo0 = Math.min(this.OooO0Oo.height() / 2.0f, this.OooO0Oo.width() / 2.0f);
            OooO0OO();
            OooOO0();
            invalidate();
        }
    }

    public final void OooO0OO() {
        Paint paint = this.OooO0oO;
        if (paint != null) {
            paint.setColorFilter(this.OooOOoo);
        }
    }

    public final RectF OooO0Oo() {
        int width;
        int height;
        int min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((width - min) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - min) / 2.0f);
        float f = min;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
    }

    public final boolean OooO0o(float f, float f2) {
        return this.OooO0o0.isEmpty() || Math.pow((double) (f - this.OooO0o0.centerX()), 2.0d) + Math.pow((double) (f2 - this.OooO0o0.centerY()), 2.0d) <= Math.pow((double) this.OooOOo, 2.0d);
    }

    public final Bitmap OooO0o0(Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                bitmap = Bitmap.createBitmap(2, 2, OooOoO0);
            } else {
                bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), OooOoO0);
            }
            Canvas canvas = new Canvas(bitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void OooO0oO() {
        super.setScaleType(OooOo);
        this.OooOo00 = true;
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new OooO0O0());
        }
        if (this.OooOo0) {
            OooO();
            this.OooOo0 = false;
        }
    }

    public final void OooO0oo() {
        if (this.OooOo0o) {
            this.OooOOO0 = null;
        } else {
            this.OooOOO0 = OooO0o0(getDrawable());
        }
        OooO();
    }

    public final void OooOO0() {
        float f;
        float f2;
        this.OooO0o.set(null);
        float f3 = 0.0f;
        if (this.OooOOOO * this.OooO0Oo.height() > this.OooO0Oo.width() * this.OooOOOo) {
            f2 = this.OooO0Oo.height() / this.OooOOOo;
            f3 = (this.OooO0Oo.width() - (this.OooOOOO * f2)) * 0.5f;
            f = 0.0f;
        } else {
            f2 = this.OooO0Oo.width() / this.OooOOOO;
            f = (this.OooO0Oo.height() - (this.OooOOOo * f2)) * 0.5f;
        }
        this.OooO0o.setScale(f2, f2);
        Matrix matrix = this.OooO0o;
        RectF rectF = this.OooO0Oo;
        matrix.postTranslate(((int) (f3 + 0.5f)) + rectF.left, ((int) (f + 0.5f)) + rectF.top);
        this.OooOOO.setLocalMatrix(this.OooO0o);
    }

    public int getBorderColor() {
        return this.OooOO0;
    }

    public int getBorderWidth() {
        return this.OooOO0O;
    }

    public int getCircleBackgroundColor() {
        return this.OooOO0o;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.OooOOoo;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return OooOo;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.OooOo0o) {
            super.onDraw(canvas);
        } else if (this.OooOOO0 != null) {
            if (this.OooOO0o != 0) {
                canvas.drawCircle(this.OooO0Oo.centerX(), this.OooO0Oo.centerY(), this.OooOOo0, this.OooO);
            }
            canvas.drawCircle(this.OooO0Oo.centerX(), this.OooO0Oo.centerY(), this.OooOOo0, this.OooO0oO);
            if (this.OooOO0O > 0) {
                canvas.drawCircle(this.OooO0o0.centerX(), this.OooO0o0.centerY(), this.OooOOo, this.OooO0oo);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        OooO();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.OooOo0o) {
            return super.onTouchEvent(motionEvent);
        }
        return OooO0o(motionEvent.getX(), motionEvent.getY()) && super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (z) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(@ColorInt int i) {
        if (i != this.OooOO0) {
            this.OooOO0 = i;
            this.OooO0oo.setColor(i);
            invalidate();
        }
    }

    public void setBorderOverlay(boolean z) {
        if (z != this.OooOo0O) {
            this.OooOo0O = z;
            OooO();
        }
    }

    public void setBorderWidth(int i) {
        if (i != this.OooOO0O) {
            this.OooOO0O = i;
            OooO();
        }
    }

    public void setCircleBackgroundColor(@ColorInt int i) {
        if (i != this.OooOO0o) {
            this.OooOO0o = i;
            this.OooO.setColor(i);
            invalidate();
        }
    }

    public void setCircleBackgroundColorResource(@ColorRes int i) {
        setCircleBackgroundColor(getContext().getResources().getColor(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.OooOOoo) {
            this.OooOOoo = colorFilter;
            OooO0OO();
            invalidate();
        }
    }

    public void setDisableCircularTransformation(boolean z) {
        if (this.OooOo0o != z) {
            this.OooOo0o = z;
            OooO0oo();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        OooO0oo();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        OooO0oo();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        super.setImageResource(i);
        OooO0oo();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        OooO0oo();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        OooO();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        OooO();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != OooOo) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooO0Oo = new RectF();
        this.OooO0o0 = new RectF();
        this.OooO0o = new Matrix();
        this.OooO0oO = new Paint();
        this.OooO0oo = new Paint();
        this.OooO = new Paint();
        this.OooOO0 = -16777216;
        this.OooOO0O = 0;
        this.OooOO0o = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CircleImageView, i, 0);
        this.OooOO0O = obtainStyledAttributes.getDimensionPixelSize(R$styleable.CircleImageView_civ_border_width, 0);
        this.OooOO0 = obtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_border_color, -16777216);
        this.OooOo0O = obtainStyledAttributes.getBoolean(R$styleable.CircleImageView_civ_border_overlay, false);
        this.OooOO0o = obtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_circle_background_color, 0);
        obtainStyledAttributes.recycle();
        OooO0oO();
    }
}
