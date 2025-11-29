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
import com.yalantis.ucrop.C6927R;
import com.yalantis.ucrop.p337a.OverlayViewChangeListener;
import com.yalantis.ucrop.p339c.RectUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes2.dex */
public class OverlayView extends View {

    /* renamed from: a */
    public static final int f35111a = 0;

    /* renamed from: b */
    public static final int f35112b = 1;

    /* renamed from: c */
    public static final int f35113c = 2;

    /* renamed from: d */
    public static final boolean f35114d = true;

    /* renamed from: e */
    public static final boolean f35115e = true;

    /* renamed from: f */
    public static final boolean f35116f = false;

    /* renamed from: g */
    public static final int f35117g = 0;

    /* renamed from: h */
    public static final int f35118h = 2;

    /* renamed from: i */
    public static final int f35119i = 2;

    /* renamed from: A */
    private Paint f35120A;

    /* renamed from: B */
    private Paint f35121B;

    /* renamed from: C */
    private int f35122C;

    /* renamed from: D */
    private float f35123D;

    /* renamed from: E */
    private float f35124E;

    /* renamed from: F */
    private int f35125F;

    /* renamed from: G */
    private int f35126G;

    /* renamed from: H */
    private int f35127H;

    /* renamed from: I */
    private int f35128I;

    /* renamed from: J */
    private OverlayViewChangeListener f35129J;

    /* renamed from: K */
    private boolean f35130K;

    /* renamed from: j */
    protected int f35131j;

    /* renamed from: k */
    protected int f35132k;

    /* renamed from: l */
    protected float[] f35133l;

    /* renamed from: m */
    protected float[] f35134m;

    /* renamed from: n */
    private final RectF f35135n;

    /* renamed from: o */
    private final RectF f35136o;

    /* renamed from: p */
    private int f35137p;

    /* renamed from: q */
    private int f35138q;

    /* renamed from: r */
    private float f35139r;

    /* renamed from: s */
    private float[] f35140s;

    /* renamed from: t */
    private boolean f35141t;

    /* renamed from: u */
    private boolean f35142u;

    /* renamed from: v */
    private boolean f35143v;

    /* renamed from: w */
    private int f35144w;

    /* renamed from: x */
    private Path f35145x;

    /* renamed from: y */
    private Paint f35146y;

    /* renamed from: z */
    private Paint f35147z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface FreestyleMode {
    }

    public OverlayView(Context context) {
        this(context, null);
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f35135n = new RectF();
        this.f35136o = new RectF();
        this.f35140s = null;
        this.f35145x = new Path();
        this.f35146y = new Paint(1);
        this.f35147z = new Paint(1);
        this.f35120A = new Paint(1);
        this.f35121B = new Paint(1);
        this.f35122C = 0;
        this.f35123D = -1.0f;
        this.f35124E = -1.0f;
        this.f35125F = -1;
        this.f35126G = getResources().getDimensionPixelSize(C6927R.dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.f35127H = getResources().getDimensionPixelSize(C6927R.dimen.ucrop_default_crop_rect_min_size);
        this.f35128I = getResources().getDimensionPixelSize(C6927R.dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        m4063c();
    }

    public OverlayViewChangeListener getOverlayViewChangeListener() {
        return this.f35129J;
    }

    public void setOverlayViewChangeListener(OverlayViewChangeListener dVar) {
        this.f35129J = dVar;
    }

    @NonNull
    public RectF getCropViewRect() {
        return this.f35135n;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m4071a() {
        return this.f35122C == 1;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.f35122C = z ? 1 : 0;
    }

    public int getFreestyleCropMode() {
        return this.f35122C;
    }

    public void setFreestyleCropMode(int i) {
        this.f35122C = i;
        postInvalidate();
    }

    public void setCircleDimmedLayer(boolean z) {
        this.f35143v = z;
    }

    public void setCropGridRowCount(@IntRange(from = 0) int i) {
        this.f35137p = i;
        this.f35140s = null;
    }

    public void setCropGridColumnCount(@IntRange(from = 0) int i) {
        this.f35138q = i;
        this.f35140s = null;
    }

    public void setShowCropFrame(boolean z) {
        this.f35141t = z;
    }

    public void setShowCropGrid(boolean z) {
        this.f35142u = z;
    }

    public void setDimmedColor(@ColorInt int i) {
        this.f35144w = i;
    }

    public void setCropFrameStrokeWidth(@IntRange(from = 0) int i) {
        this.f35120A.setStrokeWidth(i);
    }

    public void setCropGridStrokeWidth(@IntRange(from = 0) int i) {
        this.f35147z.setStrokeWidth(i);
    }

    public void setCropFrameColor(@ColorInt int i) {
        this.f35120A.setColor(i);
    }

    public void setCropGridColor(@ColorInt int i) {
        this.f35147z.setColor(i);
    }

    public void setTargetAspectRatio(float f) {
        this.f35139r = f;
        if (this.f35131j > 0) {
            m4067b();
            postInvalidate();
            return;
        }
        this.f35130K = true;
    }

    /* renamed from: b */
    public void m4067b() {
        int i = this.f35131j;
        float f = this.f35139r;
        int i2 = (int) (i / f);
        int i3 = this.f35132k;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.f35135n.set(getPaddingLeft() + i5, getPaddingTop(), getPaddingLeft() + i4 + i5, getPaddingTop() + this.f35132k);
        } else {
            int i6 = (i3 - i2) / 2;
            this.f35135n.set(getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + this.f35131j, getPaddingTop() + i2 + i6);
        }
        OverlayViewChangeListener dVar = this.f35129J;
        if (dVar != null) {
            dVar.mo4035a(this.f35135n);
        }
        m4061d();
    }

    /* renamed from: d */
    private void m4061d() {
        this.f35133l = RectUtils.m4124a(this.f35135n);
        this.f35134m = RectUtils.m4122b(this.f35135n);
        this.f35140s = null;
        this.f35145x.reset();
        this.f35145x.addCircle(this.f35135n.centerX(), this.f35135n.centerY(), Math.min(this.f35135n.width(), this.f35135n.height()) / 2.0f, Path.Direction.CW);
    }

    /* renamed from: c */
    protected void m4063c() {
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f35131j = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f35132k = (getHeight() - getPaddingBottom()) - paddingTop;
            if (this.f35130K) {
                this.f35130K = false;
                setTargetAspectRatio(this.f35139r);
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m4068a(canvas);
        m4064b(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.f35135n.isEmpty() || this.f35122C == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if ((motionEvent.getAction() & 255) == 0) {
            this.f35125F = m4066b(x, y);
            if (this.f35125F != -1) {
                z = true;
            }
            if (!z) {
                this.f35123D = -1.0f;
                this.f35124E = -1.0f;
            } else if (this.f35123D < 0.0f) {
                this.f35123D = x;
                this.f35124E = y;
            }
            return z;
        } else if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.f35125F != -1) {
            float min = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
            float min2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
            m4070a(min, min2);
            this.f35123D = min;
            this.f35124E = min2;
            return true;
        } else {
            if ((motionEvent.getAction() & 255) == 1) {
                this.f35123D = -1.0f;
                this.f35124E = -1.0f;
                this.f35125F = -1;
                OverlayViewChangeListener dVar = this.f35129J;
                if (dVar != null) {
                    dVar.mo4035a(this.f35135n);
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    private void m4070a(float f, float f2) {
        this.f35136o.set(this.f35135n);
        switch (this.f35125F) {
            case 0:
                this.f35136o.set(f, f2, this.f35135n.right, this.f35135n.bottom);
                break;
            case 1:
                this.f35136o.set(this.f35135n.left, f2, f, this.f35135n.bottom);
                break;
            case 2:
                this.f35136o.set(this.f35135n.left, this.f35135n.top, f, f2);
                break;
            case 3:
                this.f35136o.set(f, this.f35135n.top, this.f35135n.right, f2);
                break;
            case 4:
                this.f35136o.offset(f - this.f35123D, f2 - this.f35124E);
                if (this.f35136o.left > getLeft() && this.f35136o.top > getTop() && this.f35136o.right < getRight() && this.f35136o.bottom < getBottom()) {
                    this.f35135n.set(this.f35136o);
                    m4061d();
                    postInvalidate();
                    return;
                }
                return;
        }
        boolean z = true;
        boolean z2 = this.f35136o.height() >= ((float) this.f35127H);
        if (this.f35136o.width() < this.f35127H) {
            z = false;
        }
        RectF rectF = this.f35135n;
        rectF.set(z ? this.f35136o.left : rectF.left, (z2 ? this.f35136o : this.f35135n).top, (z ? this.f35136o : this.f35135n).right, (z2 ? this.f35136o : this.f35135n).bottom);
        if (z2 || z) {
            m4061d();
            postInvalidate();
        }
    }

    /* renamed from: b */
    private int m4066b(float f, float f2) {
        double d = this.f35126G;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double sqrt = Math.sqrt(Math.pow(f - this.f35133l[i2], 2.0d) + Math.pow(f2 - this.f35133l[i2 + 1], 2.0d));
            if (sqrt < d) {
                i = i2 / 2;
                d = sqrt;
            }
        }
        if (this.f35122C != 1 || i >= 0 || !this.f35135n.contains(f, f2)) {
            return i;
        }
        return 4;
    }

    /* renamed from: a */
    protected void m4068a(@NonNull Canvas canvas) {
        canvas.save();
        if (this.f35143v) {
            canvas.clipPath(this.f35145x, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f35135n, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.f35144w);
        canvas.restore();
        if (this.f35143v) {
            canvas.drawCircle(this.f35135n.centerX(), this.f35135n.centerY(), Math.min(this.f35135n.width(), this.f35135n.height()) / 2.0f, this.f35146y);
        }
    }

    /* renamed from: b */
    protected void m4064b(@NonNull Canvas canvas) {
        if (this.f35142u) {
            if (this.f35140s == null && !this.f35135n.isEmpty()) {
                this.f35140s = new float[(this.f35137p * 4) + (this.f35138q * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.f35137p; i2++) {
                    int i3 = i + 1;
                    this.f35140s[i] = this.f35135n.left;
                    int i4 = i3 + 1;
                    float f = i2 + 1.0f;
                    this.f35140s[i3] = (this.f35135n.height() * (f / (this.f35137p + 1))) + this.f35135n.top;
                    int i5 = i4 + 1;
                    this.f35140s[i4] = this.f35135n.right;
                    i = i5 + 1;
                    this.f35140s[i5] = (this.f35135n.height() * (f / (this.f35137p + 1))) + this.f35135n.top;
                }
                for (int i6 = 0; i6 < this.f35138q; i6++) {
                    int i7 = i + 1;
                    float f2 = i6 + 1.0f;
                    this.f35140s[i] = (this.f35135n.width() * (f2 / (this.f35138q + 1))) + this.f35135n.left;
                    int i8 = i7 + 1;
                    this.f35140s[i7] = this.f35135n.top;
                    int i9 = i8 + 1;
                    this.f35140s[i8] = (this.f35135n.width() * (f2 / (this.f35138q + 1))) + this.f35135n.left;
                    i = i9 + 1;
                    this.f35140s[i9] = this.f35135n.bottom;
                }
            }
            float[] fArr = this.f35140s;
            if (fArr != null) {
                canvas.drawLines(fArr, this.f35147z);
            }
        }
        if (this.f35141t) {
            canvas.drawRect(this.f35135n, this.f35120A);
        }
        if (this.f35122C != 0) {
            canvas.save();
            this.f35136o.set(this.f35135n);
            RectF rectF = this.f35136o;
            int i10 = this.f35128I;
            rectF.inset(i10, -i10);
            canvas.clipRect(this.f35136o, Region.Op.DIFFERENCE);
            this.f35136o.set(this.f35135n);
            RectF rectF2 = this.f35136o;
            int i11 = this.f35128I;
            rectF2.inset(-i11, i11);
            canvas.clipRect(this.f35136o, Region.Op.DIFFERENCE);
            canvas.drawRect(this.f35135n, this.f35121B);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4069a(@NonNull TypedArray typedArray) {
        this.f35143v = typedArray.getBoolean(C6927R.styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        this.f35144w = typedArray.getColor(C6927R.styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(C6927R.color.ucrop_color_default_dimmed));
        this.f35146y.setColor(this.f35144w);
        this.f35146y.setStyle(Paint.Style.STROKE);
        this.f35146y.setStrokeWidth(1.0f);
        m4065b(typedArray);
        this.f35141t = typedArray.getBoolean(C6927R.styleable.ucrop_UCropView_ucrop_show_frame, true);
        m4062c(typedArray);
        this.f35142u = typedArray.getBoolean(C6927R.styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    /* renamed from: b */
    private void m4065b(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C6927R.styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(C6927R.dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(C6927R.styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(C6927R.color.ucrop_color_default_crop_frame));
        this.f35120A.setStrokeWidth(dimensionPixelSize);
        this.f35120A.setColor(color);
        this.f35120A.setStyle(Paint.Style.STROKE);
        this.f35121B.setStrokeWidth(dimensionPixelSize * 3);
        this.f35121B.setColor(color);
        this.f35121B.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: c */
    private void m4062c(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C6927R.styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(C6927R.dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(C6927R.styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(C6927R.color.ucrop_color_default_crop_grid));
        this.f35147z.setStrokeWidth(dimensionPixelSize);
        this.f35147z.setColor(color);
        this.f35137p = typedArray.getInt(C6927R.styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.f35138q = typedArray.getInt(C6927R.styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }
}
