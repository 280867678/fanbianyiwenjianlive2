package com.tomato.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.support.annotation.ColorInt;
import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.one.tomato.ucrop.R$color;
import com.one.tomato.ucrop.R$dimen;
import com.one.tomato.ucrop.R$styleable;

/* loaded from: classes2.dex */
public class OverlayView extends View {
    private pn A;
    private boolean B;
    private boolean a;
    private final RectF b;
    private final RectF c;
    private int d;
    private int e;
    private float f;
    private float[] g;
    private boolean h;
    private boolean i;
    private boolean j;
    private int k;
    private Path l;
    private Paint m;
    private Paint n;
    private Paint o;
    private Paint p;

    /* renamed from: q  reason: collision with root package name */
    protected int f261q;
    protected int r;
    private boolean s;
    protected float[] t;
    private float u;
    private float v;
    private int w;
    private int x;
    private int y;
    private int z;

    public OverlayView(Context context) {
        this(context, null);
    }

    private void b() {
        this.t = yn.b(this.b);
        yn.a(this.b);
        this.g = null;
        this.l.reset();
        this.l.addCircle(this.b.centerX(), this.b.centerY(), Math.min(this.b.width(), this.b.height()) / 2.0f, Path.Direction.CW);
    }

    private void c(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R$color.ucrop_color_default_crop_grid));
        this.n.setStrokeWidth(dimensionPixelSize);
        this.n.setColor(color);
        this.d = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.e = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    protected void a() {
        int i = Build.VERSION.SDK_INT;
        if (i < 18 && i >= 11) {
            setLayerType(1, null);
        }
    }

    @NonNull
    public RectF getCropViewRect() {
        return this.b;
    }

    public pn getOverlayViewChangeListener() {
        return this.A;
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
            this.f261q = (getWidth() - getPaddingRight()) - paddingLeft;
            this.r = (getHeight() - getPaddingBottom()) - paddingTop;
            if (this.B) {
                this.B = false;
                setTargetAspectRatio(this.f);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.b.isEmpty() && this.s) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                if (this.u < 0.0f) {
                    this.u = x;
                    this.v = y;
                }
                this.w = a(x, y);
                return this.w != -1;
            } else if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.w != -1) {
                float min = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float min2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                b(min, min2);
                this.u = min;
                this.v = min2;
                return true;
            } else if ((motionEvent.getAction() & 255) == 1) {
                this.u = -1.0f;
                this.v = -1.0f;
                this.w = -1;
                pn pnVar = this.A;
                if (pnVar != null) {
                    pnVar.onCropRectUpdated(this.b);
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.j = z;
    }

    public void setCropFrameColor(@ColorInt int i) {
        this.o.setColor(i);
    }

    public void setCropFrameStrokeWidth(@IntRange(from = 0) int i) {
        this.o.setStrokeWidth(i);
    }

    public void setCropGridColor(@ColorInt int i) {
        this.n.setColor(i);
    }

    public void setCropGridColumnCount(@IntRange(from = 0) int i) {
        this.e = i;
        this.g = null;
    }

    public void setCropGridRowCount(@IntRange(from = 0) int i) {
        this.d = i;
        this.g = null;
    }

    public void setCropGridStrokeWidth(@IntRange(from = 0) int i) {
        this.n.setStrokeWidth(i);
    }

    public void setDimmedColor(@ColorInt int i) {
        this.k = i;
    }

    public void setDragFrame(boolean z) {
        this.a = z;
    }

    public void setFreestyleCropEnabled(boolean z) {
        this.s = z;
    }

    public void setOverlayViewChangeListener(pn pnVar) {
        this.A = pnVar;
    }

    public void setShowCropFrame(boolean z) {
        this.h = z;
    }

    public void setShowCropGrid(boolean z) {
        this.i = z;
    }

    public void setTargetAspectRatio(float f) {
        this.f = f;
        if (this.f261q > 0) {
            setupCropBounds();
            postInvalidate();
            return;
        }
        this.B = true;
    }

    public void setupCropBounds() {
        int i = this.f261q;
        float f = this.f;
        int i2 = (int) (i / f);
        int i3 = this.r;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.b.set(getPaddingLeft() + i5, getPaddingTop(), getPaddingLeft() + i4 + i5, getPaddingTop() + this.r);
        } else {
            int i6 = (i3 - i2) / 2;
            this.b.set(getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + this.f261q, getPaddingTop() + i2 + i6);
        }
        pn pnVar = this.A;
        if (pnVar != null) {
            pnVar.onCropRectUpdated(this.b);
        }
        b();
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = true;
        this.b = new RectF();
        this.c = new RectF();
        this.g = null;
        this.l = new Path();
        this.m = new Paint(1);
        this.n = new Paint(1);
        this.o = new Paint(1);
        this.p = new Paint(1);
        this.s = false;
        this.u = -1.0f;
        this.v = -1.0f;
        this.w = -1;
        this.x = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.y = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_min_size);
        this.z = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        a();
    }

    private int a(float f, float f2) {
        double d = this.x;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double sqrt = Math.sqrt(Math.pow(f - this.t[i2], 2.0d) + Math.pow(f2 - this.t[i2 + 1], 2.0d));
            if (sqrt < d) {
                i = i2 / 2;
                d = sqrt;
            }
        }
        if (i >= 0 || !this.b.contains(f, f2)) {
            return i;
        }
        return 4;
    }

    private void b(float f, float f2) {
        this.c.set(this.b);
        int i = this.w;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.c.offset(f - this.u, f2 - this.v);
                            if (this.c.left > getLeft() && this.c.top > getTop() && this.c.right < getRight() && this.c.bottom < getBottom()) {
                                this.b.set(this.c);
                                b();
                                postInvalidate();
                                return;
                            }
                            return;
                        }
                    } else if (this.a) {
                        RectF rectF = this.c;
                        RectF rectF2 = this.b;
                        rectF.set(f, rectF2.top, rectF2.right, f2);
                    }
                } else if (this.a) {
                    RectF rectF3 = this.c;
                    RectF rectF4 = this.b;
                    rectF3.set(rectF4.left, rectF4.top, f, f2);
                }
            } else if (this.a) {
                RectF rectF5 = this.c;
                RectF rectF6 = this.b;
                rectF5.set(rectF6.left, f2, f, rectF6.bottom);
            }
        } else if (this.a) {
            RectF rectF7 = this.c;
            RectF rectF8 = this.b;
            rectF7.set(f, f2, rectF8.right, rectF8.bottom);
        }
        boolean z = false;
        boolean z2 = this.c.height() >= ((float) this.y);
        if (this.c.width() >= this.y) {
            z = true;
        }
        RectF rectF9 = this.b;
        rectF9.set(z ? this.c.left : rectF9.left, (z2 ? this.c : this.b).top, (z ? this.c : this.b).right, (z2 ? this.c : this.b).bottom);
        if (z2 || z) {
            b();
            postInvalidate();
        }
    }

    protected void a(@NonNull Canvas canvas) {
        if (this.i) {
            if (this.g == null && !this.b.isEmpty()) {
                this.g = new float[(this.d * 4) + (this.e * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.d; i2++) {
                    float[] fArr = this.g;
                    int i3 = i + 1;
                    RectF rectF = this.b;
                    fArr[i] = rectF.left;
                    int i4 = i3 + 1;
                    float f = i2 + 1.0f;
                    float height = rectF.height() * (f / (this.d + 1));
                    RectF rectF2 = this.b;
                    fArr[i3] = height + rectF2.top;
                    float[] fArr2 = this.g;
                    int i5 = i4 + 1;
                    fArr2[i4] = rectF2.right;
                    i = i5 + 1;
                    fArr2[i5] = (rectF2.height() * (f / (this.d + 1))) + this.b.top;
                }
                for (int i6 = 0; i6 < this.e; i6++) {
                    float[] fArr3 = this.g;
                    int i7 = i + 1;
                    float f2 = i6 + 1.0f;
                    float width = this.b.width() * (f2 / (this.e + 1));
                    RectF rectF3 = this.b;
                    fArr3[i] = width + rectF3.left;
                    float[] fArr4 = this.g;
                    int i8 = i7 + 1;
                    fArr4[i7] = rectF3.top;
                    int i9 = i8 + 1;
                    float width2 = rectF3.width() * (f2 / (this.e + 1));
                    RectF rectF4 = this.b;
                    fArr4[i8] = width2 + rectF4.left;
                    i = i9 + 1;
                    this.g[i9] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.g;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.n);
            }
        }
        if (this.h) {
            canvas.drawRect(this.b, this.o);
        }
        if (this.s) {
            canvas.save();
            this.c.set(this.b);
            RectF rectF5 = this.c;
            int i10 = this.z;
            rectF5.inset(i10, -i10);
            canvas.clipRect(this.c, Region.Op.DIFFERENCE);
            this.c.set(this.b);
            RectF rectF6 = this.c;
            int i11 = this.z;
            rectF6.inset(-i11, i11);
            canvas.clipRect(this.c, Region.Op.DIFFERENCE);
            canvas.drawRect(this.b, this.p);
            canvas.restore();
        }
    }

    protected void b(@NonNull Canvas canvas) {
        canvas.save();
        if (this.j) {
            canvas.clipPath(this.l, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.b, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.k);
        canvas.restore();
        if (this.j) {
            canvas.drawCircle(this.b.centerX(), this.b.centerY(), Math.min(this.b.width(), this.b.height()) / 2.0f, this.m);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(@NonNull TypedArray typedArray) {
        this.j = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        this.k = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R$color.ucrop_color_default_dimmed));
        this.m.setColor(this.k);
        this.m.setStyle(Paint.Style.STROKE);
        this.m.setStrokeWidth(1.0f);
        b(typedArray);
        this.h = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_frame, true);
        c(typedArray);
        this.i = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    private void b(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R$color.ucrop_color_default_crop_frame));
        this.o.setStrokeWidth(dimensionPixelSize);
        this.o.setColor(color);
        this.o.setStyle(Paint.Style.STROKE);
        this.p.setStrokeWidth(dimensionPixelSize * 3);
        this.p.setColor(color);
        this.p.setStyle(Paint.Style.STROKE);
    }
}
