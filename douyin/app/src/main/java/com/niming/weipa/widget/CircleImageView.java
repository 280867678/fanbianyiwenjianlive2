package com.niming.weipa.widget;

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
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;
import com.niming.weipa.R;

/* loaded from: classes2.dex */
public class CircleImageView extends ImageView {
    private static final ImageView.ScaleType I0 = ImageView.ScaleType.CENTER_CROP;
    private static final Bitmap.Config J0 = Bitmap.Config.ARGB_8888;
    private static final int K0 = 2;
    private static final int L0 = 0;
    private static final int M0 = -16777216;
    private static final int N0 = 0;
    private static final boolean O0 = false;
    private int A0;
    private float B0;
    private float C0;
    private ColorFilter D0;
    private boolean E0;
    private boolean F0;
    private boolean G0;
    private boolean H0;
    private final RectF o0;
    private final RectF p0;
    private final Matrix q0;
    private final Paint r0;
    private final Paint s0;
    private final Paint t0;
    private int u0;
    private int v0;
    private int w0;
    private Bitmap x0;
    private BitmapShader y0;
    private int z0;

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 21)
    /* loaded from: classes2.dex */
    public class b extends ViewOutlineProvider {
        private b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Rect rect = new Rect();
            CircleImageView.this.p0.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }

    public CircleImageView(Context context) {
        super(context);
        this.o0 = new RectF();
        this.p0 = new RectF();
        this.q0 = new Matrix();
        this.r0 = new Paint();
        this.s0 = new Paint();
        this.t0 = new Paint();
        this.u0 = -16777216;
        this.v0 = 0;
        this.w0 = 0;
        e();
    }

    private void c() {
        Paint paint = this.r0;
        if (paint != null) {
            paint.setColorFilter(this.D0);
        }
    }

    private RectF d() {
        int width;
        int height;
        int min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((width - min) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - min) / 2.0f);
        float f = min;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
    }

    private void e() {
        super.setScaleType(I0);
        this.E0 = true;
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new b());
        }
        if (this.F0) {
            g();
            this.F0 = false;
        }
    }

    private void f() {
        if (this.H0) {
            this.x0 = null;
        } else {
            this.x0 = a(getDrawable());
        }
        g();
    }

    private void g() {
        int i;
        if (!this.E0) {
            this.F0 = true;
        } else if (getWidth() != 0 || getHeight() != 0) {
            Bitmap bitmap = this.x0;
            if (bitmap == null) {
                invalidate();
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.y0 = new BitmapShader(bitmap, tileMode, tileMode);
            this.r0.setAntiAlias(true);
            this.r0.setShader(this.y0);
            this.s0.setStyle(Paint.Style.STROKE);
            this.s0.setAntiAlias(true);
            this.s0.setColor(this.u0);
            this.s0.setStrokeWidth(this.v0);
            this.t0.setStyle(Paint.Style.FILL);
            this.t0.setAntiAlias(true);
            this.t0.setColor(this.w0);
            this.A0 = this.x0.getHeight();
            this.z0 = this.x0.getWidth();
            this.p0.set(d());
            this.C0 = Math.min((this.p0.height() - this.v0) / 2.0f, (this.p0.width() - this.v0) / 2.0f);
            this.o0.set(this.p0);
            if (!this.G0 && (i = this.v0) > 0) {
                this.o0.inset(i - 1.0f, i - 1.0f);
            }
            this.B0 = Math.min(this.o0.height() / 2.0f, this.o0.width() / 2.0f);
            c();
            h();
            invalidate();
        }
    }

    private void h() {
        float f;
        float f2;
        this.q0.set(null);
        float f3 = 0.0f;
        if (this.z0 * this.o0.height() > this.o0.width() * this.A0) {
            f2 = this.o0.height() / this.A0;
            f = (this.o0.width() - (this.z0 * f2)) * 0.5f;
        } else {
            f2 = this.o0.width() / this.z0;
            f3 = (this.o0.height() - (this.A0 * f2)) * 0.5f;
            f = 0.0f;
        }
        this.q0.setScale(f2, f2);
        Matrix matrix = this.q0;
        RectF rectF = this.o0;
        matrix.postTranslate(((int) (f + 0.5f)) + rectF.left, ((int) (f3 + 0.5f)) + rectF.top);
        this.y0.setLocalMatrix(this.q0);
    }

    public boolean b() {
        return this.H0;
    }

    public int getBorderColor() {
        return this.u0;
    }

    public int getBorderWidth() {
        return this.v0;
    }

    public int getCircleBackgroundColor() {
        return this.w0;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.D0;
    }

    @Deprecated
    public int getFillColor() {
        return getCircleBackgroundColor();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return I0;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.H0) {
            super.onDraw(canvas);
        } else if (this.x0 != null) {
            if (this.w0 != 0) {
                canvas.drawCircle(this.o0.centerX(), this.o0.centerY(), this.B0, this.t0);
            }
            canvas.drawCircle(this.o0.centerX(), this.o0.centerY(), this.B0, this.r0);
            if (this.v0 > 0) {
                canvas.drawCircle(this.p0.centerX(), this.p0.centerY(), this.C0, this.s0);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        g();
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (z) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(@ColorInt int i) {
        if (i != this.u0) {
            this.u0 = i;
            this.s0.setColor(this.u0);
            invalidate();
        }
    }

    @Deprecated
    public void setBorderColorResource(@ColorRes int i) {
        setBorderColor(getContext().getResources().getColor(i));
    }

    public void setBorderOverlay(boolean z) {
        if (z != this.G0) {
            this.G0 = z;
            g();
        }
    }

    public void setBorderWidth(int i) {
        if (i != this.v0) {
            this.v0 = i;
            g();
        }
    }

    public void setCircleBackgroundColor(@ColorInt int i) {
        if (i != this.w0) {
            this.w0 = i;
            this.t0.setColor(i);
            invalidate();
        }
    }

    public void setCircleBackgroundColorResource(@ColorRes int i) {
        setCircleBackgroundColor(getContext().getResources().getColor(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.D0) {
            this.D0 = colorFilter;
            c();
            invalidate();
        }
    }

    public void setDisableCircularTransformation(boolean z) {
        if (this.H0 != z) {
            this.H0 = z;
            f();
        }
    }

    @Deprecated
    public void setFillColor(@ColorInt int i) {
        setCircleBackgroundColor(i);
    }

    @Deprecated
    public void setFillColorResource(@ColorRes int i) {
        setCircleBackgroundColorResource(i);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        f();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        f();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        super.setImageResource(i);
        f();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        f();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        g();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        g();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != I0) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public boolean a() {
        return this.G0;
    }

    private Bitmap a(Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                bitmap = Bitmap.createBitmap(2, 2, J0);
            } else {
                bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), J0);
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

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = new RectF();
        this.p0 = new RectF();
        this.q0 = new Matrix();
        this.r0 = new Paint();
        this.s0 = new Paint();
        this.t0 = new Paint();
        this.u0 = -16777216;
        this.v0 = 0;
        this.w0 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircleImageView, i, 0);
        this.v0 = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.u0 = obtainStyledAttributes.getColor(0, -16777216);
        this.G0 = obtainStyledAttributes.getBoolean(1, false);
        if (obtainStyledAttributes.hasValue(3)) {
            this.w0 = obtainStyledAttributes.getColor(3, 0);
        } else if (obtainStyledAttributes.hasValue(4)) {
            this.w0 = obtainStyledAttributes.getColor(4, 0);
        }
        obtainStyledAttributes.recycle();
        e();
    }
}
