package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.d.d;
import com.yalantis.ucrop.f.g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes2.dex */
public class OverlayView extends View {
    public static final int Q0 = 0;
    public static final int R0 = 1;
    public static final int S0 = 2;
    public static final boolean T0 = true;
    public static final boolean U0 = true;
    public static final boolean V0 = false;
    public static final int W0 = 0;
    public static final int X0 = 2;
    public static final int Y0 = 2;
    private boolean A0;
    private int B0;
    private Path C0;
    private Paint D0;
    private Paint E0;
    private Paint F0;
    private Paint G0;
    private int H0;
    private float I0;
    private float J0;
    private int K0;
    private int L0;
    private int M0;
    private int N0;
    private d O0;
    private boolean P0;
    private final RectF o0;
    private final RectF p0;
    protected int q0;
    protected int r0;
    protected float[] s0;
    protected float[] t0;
    private int u0;
    private int v0;
    private float w0;
    private float[] x0;
    private boolean y0;
    private boolean z0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface FreestyleMode {
    }

    public OverlayView(Context context) {
        this(context, null);
    }

    private void d() {
        this.s0 = g.b(this.o0);
        this.t0 = g.a(this.o0);
        this.x0 = null;
        this.C0.reset();
        this.C0.addCircle(this.o0.centerX(), this.o0.centerY(), Math.min(this.o0.width(), this.o0.height()) / 2.0f, Path.Direction.CW);
    }

    protected void a() {
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    @Deprecated
    public boolean b() {
        return this.H0 == 1;
    }

    public void c() {
        int i = this.q0;
        float f = this.w0;
        int i2 = (int) (i / f);
        int i3 = this.r0;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.o0.set(getPaddingLeft() + i5, getPaddingTop(), getPaddingLeft() + i4 + i5, getPaddingTop() + this.r0);
        } else {
            int i6 = (i3 - i2) / 2;
            this.o0.set(getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + this.q0, getPaddingTop() + i2 + i6);
        }
        d dVar = this.O0;
        if (dVar != null) {
            dVar.a(this.o0);
        }
        d();
    }

    @NonNull
    public RectF getCropViewRect() {
        return this.o0;
    }

    public int getFreestyleCropMode() {
        return this.H0;
    }

    public d getOverlayViewChangeListener() {
        return this.O0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b(canvas);
        a(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.q0 = (getWidth() - getPaddingRight()) - paddingLeft;
            this.r0 = (getHeight() - getPaddingBottom()) - paddingTop;
            if (this.P0) {
                this.P0 = false;
                setTargetAspectRatio(this.w0);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.o0.isEmpty() && this.H0 != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                this.K0 = a(x, y);
                if (this.K0 != -1) {
                    z = true;
                }
                if (!z) {
                    this.I0 = -1.0f;
                    this.J0 = -1.0f;
                } else if (this.I0 < 0.0f) {
                    this.I0 = x;
                    this.J0 = y;
                }
                return z;
            } else if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.K0 != -1) {
                float min = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float min2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                b(min, min2);
                this.I0 = min;
                this.J0 = min2;
                return true;
            } else if ((motionEvent.getAction() & 255) == 1) {
                this.I0 = -1.0f;
                this.J0 = -1.0f;
                this.K0 = -1;
                d dVar = this.O0;
                if (dVar != null) {
                    dVar.a(this.o0);
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.A0 = z;
    }

    public void setCropFrameColor(@ColorInt int i) {
        this.F0.setColor(i);
    }

    public void setCropFrameStrokeWidth(@IntRange(from = 0) int i) {
        this.F0.setStrokeWidth(i);
    }

    public void setCropGridColor(@ColorInt int i) {
        this.E0.setColor(i);
    }

    public void setCropGridColumnCount(@IntRange(from = 0) int i) {
        this.v0 = i;
        this.x0 = null;
    }

    public void setCropGridRowCount(@IntRange(from = 0) int i) {
        this.u0 = i;
        this.x0 = null;
    }

    public void setCropGridStrokeWidth(@IntRange(from = 0) int i) {
        this.E0.setStrokeWidth(i);
    }

    public void setDimmedColor(@ColorInt int i) {
        this.B0 = i;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.H0 = z ? 1 : 0;
    }

    public void setFreestyleCropMode(int i) {
        this.H0 = i;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(d dVar) {
        this.O0 = dVar;
    }

    public void setShowCropFrame(boolean z) {
        this.y0 = z;
    }

    public void setShowCropGrid(boolean z) {
        this.z0 = z;
    }

    public void setTargetAspectRatio(float f) {
        this.w0 = f;
        if (this.q0 > 0) {
            c();
            postInvalidate();
            return;
        }
        this.P0 = true;
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b(float f, float f2) {
        this.p0.set(this.o0);
        int i = this.K0;
        if (i == 0) {
            RectF rectF = this.p0;
            RectF rectF2 = this.o0;
            rectF.set(f, f2, rectF2.right, rectF2.bottom);
        } else if (i == 1) {
            RectF rectF3 = this.p0;
            RectF rectF4 = this.o0;
            rectF3.set(rectF4.left, f2, f, rectF4.bottom);
        } else if (i == 2) {
            RectF rectF5 = this.p0;
            RectF rectF6 = this.o0;
            rectF5.set(rectF6.left, rectF6.top, f, f2);
        } else if (i == 3) {
            RectF rectF7 = this.p0;
            RectF rectF8 = this.o0;
            rectF7.set(f, rectF8.top, rectF8.right, f2);
        } else if (i == 4) {
            this.p0.offset(f - this.I0, f2 - this.J0);
            if (this.p0.left > getLeft() && this.p0.top > getTop() && this.p0.right < getRight() && this.p0.bottom < getBottom()) {
                this.o0.set(this.p0);
                d();
                postInvalidate();
                return;
            }
            return;
        }
        boolean z = false;
        boolean z2 = this.p0.height() >= ((float) this.M0);
        if (this.p0.width() >= this.M0) {
            z = true;
        }
        RectF rectF9 = this.o0;
        rectF9.set(z ? this.p0.left : rectF9.left, (z2 ? this.p0 : this.o0).top, (z ? this.p0 : this.o0).right, (z2 ? this.p0 : this.o0).bottom);
        if (z2 || z) {
            d();
            postInvalidate();
        }
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = new RectF();
        this.p0 = new RectF();
        this.x0 = null;
        this.C0 = new Path();
        this.D0 = new Paint(1);
        this.E0 = new Paint(1);
        this.F0 = new Paint(1);
        this.G0 = new Paint(1);
        this.H0 = 0;
        this.I0 = -1.0f;
        this.J0 = -1.0f;
        this.K0 = -1;
        this.L0 = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.M0 = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_min_size);
        this.N0 = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        a();
    }

    private int a(float f, float f2) {
        double d2 = this.L0;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double sqrt = Math.sqrt(Math.pow(f - this.s0[i2], 2.0d) + Math.pow(f2 - this.s0[i2 + 1], 2.0d));
            if (sqrt < d2) {
                i = i2 / 2;
                d2 = sqrt;
            }
        }
        if (this.H0 != 1 || i >= 0 || !this.o0.contains(f, f2)) {
            return i;
        }
        return 4;
    }

    protected void a(@NonNull Canvas canvas) {
        if (this.z0) {
            if (this.x0 == null && !this.o0.isEmpty()) {
                this.x0 = new float[(this.u0 * 4) + (this.v0 * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.u0; i2++) {
                    float[] fArr = this.x0;
                    int i3 = i + 1;
                    RectF rectF = this.o0;
                    fArr[i] = rectF.left;
                    int i4 = i3 + 1;
                    float f = i2 + 1.0f;
                    float height = rectF.height() * (f / (this.u0 + 1));
                    RectF rectF2 = this.o0;
                    fArr[i3] = height + rectF2.top;
                    float[] fArr2 = this.x0;
                    int i5 = i4 + 1;
                    fArr2[i4] = rectF2.right;
                    i = i5 + 1;
                    fArr2[i5] = (rectF2.height() * (f / (this.u0 + 1))) + this.o0.top;
                }
                for (int i6 = 0; i6 < this.v0; i6++) {
                    float[] fArr3 = this.x0;
                    int i7 = i + 1;
                    float f2 = i6 + 1.0f;
                    float width = this.o0.width() * (f2 / (this.v0 + 1));
                    RectF rectF3 = this.o0;
                    fArr3[i] = width + rectF3.left;
                    float[] fArr4 = this.x0;
                    int i8 = i7 + 1;
                    fArr4[i7] = rectF3.top;
                    int i9 = i8 + 1;
                    float width2 = rectF3.width() * (f2 / (this.v0 + 1));
                    RectF rectF4 = this.o0;
                    fArr4[i8] = width2 + rectF4.left;
                    i = i9 + 1;
                    this.x0[i9] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.x0;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.E0);
            }
        }
        if (this.y0) {
            canvas.drawRect(this.o0, this.F0);
        }
        if (this.H0 != 0) {
            canvas.save();
            this.p0.set(this.o0);
            RectF rectF5 = this.p0;
            int i10 = this.N0;
            rectF5.inset(i10, -i10);
            canvas.clipRect(this.p0, Region.Op.DIFFERENCE);
            this.p0.set(this.o0);
            RectF rectF6 = this.p0;
            int i11 = this.N0;
            rectF6.inset(-i11, i11);
            canvas.clipRect(this.p0, Region.Op.DIFFERENCE);
            canvas.drawRect(this.o0, this.G0);
            canvas.restore();
        }
    }

    private void c(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R.color.ucrop_color_default_crop_grid));
        this.E0.setStrokeWidth(dimensionPixelSize);
        this.E0.setColor(color);
        this.u0 = typedArray.getInt(R.styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.v0 = typedArray.getInt(R.styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    protected void b(@NonNull Canvas canvas) {
        canvas.save();
        if (this.A0) {
            canvas.clipPath(this.C0, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.o0, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.B0);
        canvas.restore();
        if (this.A0) {
            canvas.drawCircle(this.o0.centerX(), this.o0.centerY(), Math.min(this.o0.width(), this.o0.height()) / 2.0f, this.D0);
        }
    }

    private void b(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R.color.ucrop_color_default_crop_frame));
        this.F0.setStrokeWidth(dimensionPixelSize);
        this.F0.setColor(color);
        this.F0.setStyle(Paint.Style.STROKE);
        this.G0.setStrokeWidth(dimensionPixelSize * 3);
        this.G0.setColor(color);
        this.G0.setStyle(Paint.Style.STROKE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(@NonNull TypedArray typedArray) {
        this.A0 = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        this.B0 = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R.color.ucrop_color_default_dimmed));
        this.D0.setColor(this.B0);
        this.D0.setStyle(Paint.Style.STROKE);
        this.D0.setStrokeWidth(1.0f);
        b(typedArray);
        this.y0 = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_frame, true);
        c(typedArray);
        this.z0 = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_grid, true);
    }
}
