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
import com.yalantis.ucrop.C5857R;
import com.yalantis.ucrop.p308a.OverlayViewChangeListener;
import com.yalantis.ucrop.p310c.RectUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes2.dex */
public class OverlayView extends View {

    /* renamed from: a */
    public static final int f31485a = 0;

    /* renamed from: b */
    public static final int f31486b = 1;

    /* renamed from: c */
    public static final int f31487c = 2;

    /* renamed from: d */
    public static final boolean f31488d = true;

    /* renamed from: e */
    public static final boolean f31489e = true;

    /* renamed from: f */
    public static final boolean f31490f = false;

    /* renamed from: g */
    public static final int f31491g = 0;

    /* renamed from: h */
    public static final int f31492h = 2;

    /* renamed from: i */
    public static final int f31493i = 2;

    /* renamed from: A */
    private Paint f31494A;

    /* renamed from: B */
    private Paint f31495B;

    /* renamed from: C */
    private int f31496C;

    /* renamed from: D */
    private float f31497D;

    /* renamed from: E */
    private float f31498E;

    /* renamed from: F */
    private int f31499F;

    /* renamed from: G */
    private int f31500G;

    /* renamed from: H */
    private int f31501H;

    /* renamed from: I */
    private int f31502I;

    /* renamed from: J */
    private OverlayViewChangeListener f31503J;

    /* renamed from: K */
    private boolean f31504K;

    /* renamed from: j */
    protected int f31505j;

    /* renamed from: k */
    protected int f31506k;

    /* renamed from: l */
    protected float[] f31507l;

    /* renamed from: m */
    protected float[] f31508m;

    /* renamed from: n */
    private final RectF f31509n;

    /* renamed from: o */
    private final RectF f31510o;

    /* renamed from: p */
    private int f31511p;

    /* renamed from: q */
    private int f31512q;

    /* renamed from: r */
    private float f31513r;

    /* renamed from: s */
    private float[] f31514s;

    /* renamed from: t */
    private boolean f31515t;

    /* renamed from: u */
    private boolean f31516u;

    /* renamed from: v */
    private boolean f31517v;

    /* renamed from: w */
    private int f31518w;

    /* renamed from: x */
    private Path f31519x;

    /* renamed from: y */
    private Paint f31520y;

    /* renamed from: z */
    private Paint f31521z;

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
        this.f31509n = new RectF();
        this.f31510o = new RectF();
        this.f31514s = null;
        this.f31519x = new Path();
        this.f31520y = new Paint(1);
        this.f31521z = new Paint(1);
        this.f31494A = new Paint(1);
        this.f31495B = new Paint(1);
        this.f31496C = 0;
        this.f31497D = -1.0f;
        this.f31498E = -1.0f;
        this.f31499F = -1;
        this.f31500G = getResources().getDimensionPixelSize(C5857R.dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.f31501H = getResources().getDimensionPixelSize(C5857R.dimen.ucrop_default_crop_rect_min_size);
        this.f31502I = getResources().getDimensionPixelSize(C5857R.dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        m4136c();
    }

    public OverlayViewChangeListener getOverlayViewChangeListener() {
        return this.f31503J;
    }

    public void setOverlayViewChangeListener(OverlayViewChangeListener dVar) {
        this.f31503J = dVar;
    }

    @NonNull
    public RectF getCropViewRect() {
        return this.f31509n;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m4144a() {
        return this.f31496C == 1;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.f31496C = z ? 1 : 0;
    }

    public int getFreestyleCropMode() {
        return this.f31496C;
    }

    public void setFreestyleCropMode(int i) {
        this.f31496C = i;
        postInvalidate();
    }

    public void setCircleDimmedLayer(boolean z) {
        this.f31517v = z;
    }

    public void setCropGridRowCount(@IntRange(from = 0) int i) {
        this.f31511p = i;
        this.f31514s = null;
    }

    public void setCropGridColumnCount(@IntRange(from = 0) int i) {
        this.f31512q = i;
        this.f31514s = null;
    }

    public void setShowCropFrame(boolean z) {
        this.f31515t = z;
    }

    public void setShowCropGrid(boolean z) {
        this.f31516u = z;
    }

    public void setDimmedColor(@ColorInt int i) {
        this.f31518w = i;
    }

    public void setCropFrameStrokeWidth(@IntRange(from = 0) int i) {
        this.f31494A.setStrokeWidth(i);
    }

    public void setCropGridStrokeWidth(@IntRange(from = 0) int i) {
        this.f31521z.setStrokeWidth(i);
    }

    public void setCropFrameColor(@ColorInt int i) {
        this.f31494A.setColor(i);
    }

    public void setCropGridColor(@ColorInt int i) {
        this.f31521z.setColor(i);
    }

    public void setTargetAspectRatio(float f) {
        this.f31513r = f;
        if (this.f31505j > 0) {
            m4140b();
            postInvalidate();
            return;
        }
        this.f31504K = true;
    }

    /* renamed from: b */
    public void m4140b() {
        int i = this.f31505j;
        float f = this.f31513r;
        int i2 = (int) (i / f);
        int i3 = this.f31506k;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.f31509n.set(getPaddingLeft() + i5, getPaddingTop(), getPaddingLeft() + i4 + i5, getPaddingTop() + this.f31506k);
        } else {
            int i6 = (i3 - i2) / 2;
            this.f31509n.set(getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + this.f31505j, getPaddingTop() + i2 + i6);
        }
        OverlayViewChangeListener dVar = this.f31503J;
        if (dVar != null) {
            dVar.mo4108a(this.f31509n);
        }
        m4134d();
    }

    /* renamed from: d */
    private void m4134d() {
        this.f31507l = RectUtils.m4197a(this.f31509n);
        this.f31508m = RectUtils.m4195b(this.f31509n);
        this.f31514s = null;
        this.f31519x.reset();
        this.f31519x.addCircle(this.f31509n.centerX(), this.f31509n.centerY(), Math.min(this.f31509n.width(), this.f31509n.height()) / 2.0f, Path.Direction.CW);
    }

    /* renamed from: c */
    protected void m4136c() {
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
            this.f31505j = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f31506k = (getHeight() - getPaddingBottom()) - paddingTop;
            if (this.f31504K) {
                this.f31504K = false;
                setTargetAspectRatio(this.f31513r);
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m4141a(canvas);
        m4137b(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.f31509n.isEmpty() || this.f31496C == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if ((motionEvent.getAction() & 255) == 0) {
            this.f31499F = m4139b(x, y);
            if (this.f31499F != -1) {
                z = true;
            }
            if (!z) {
                this.f31497D = -1.0f;
                this.f31498E = -1.0f;
            } else if (this.f31497D < 0.0f) {
                this.f31497D = x;
                this.f31498E = y;
            }
            return z;
        } else if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.f31499F != -1) {
            float min = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
            float min2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
            m4143a(min, min2);
            this.f31497D = min;
            this.f31498E = min2;
            return true;
        } else {
            if ((motionEvent.getAction() & 255) == 1) {
                this.f31497D = -1.0f;
                this.f31498E = -1.0f;
                this.f31499F = -1;
                OverlayViewChangeListener dVar = this.f31503J;
                if (dVar != null) {
                    dVar.mo4108a(this.f31509n);
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    private void m4143a(float f, float f2) {
        this.f31510o.set(this.f31509n);
        switch (this.f31499F) {
            case 0:
                this.f31510o.set(f, f2, this.f31509n.right, this.f31509n.bottom);
                break;
            case 1:
                this.f31510o.set(this.f31509n.left, f2, f, this.f31509n.bottom);
                break;
            case 2:
                this.f31510o.set(this.f31509n.left, this.f31509n.top, f, f2);
                break;
            case 3:
                this.f31510o.set(f, this.f31509n.top, this.f31509n.right, f2);
                break;
            case 4:
                this.f31510o.offset(f - this.f31497D, f2 - this.f31498E);
                if (this.f31510o.left > getLeft() && this.f31510o.top > getTop() && this.f31510o.right < getRight() && this.f31510o.bottom < getBottom()) {
                    this.f31509n.set(this.f31510o);
                    m4134d();
                    postInvalidate();
                    return;
                }
                return;
        }
        boolean z = true;
        boolean z2 = this.f31510o.height() >= ((float) this.f31501H);
        if (this.f31510o.width() < this.f31501H) {
            z = false;
        }
        RectF rectF = this.f31509n;
        rectF.set(z ? this.f31510o.left : rectF.left, (z2 ? this.f31510o : this.f31509n).top, (z ? this.f31510o : this.f31509n).right, (z2 ? this.f31510o : this.f31509n).bottom);
        if (z2 || z) {
            m4134d();
            postInvalidate();
        }
    }

    /* renamed from: b */
    private int m4139b(float f, float f2) {
        double d = this.f31500G;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double sqrt = Math.sqrt(Math.pow(f - this.f31507l[i2], 2.0d) + Math.pow(f2 - this.f31507l[i2 + 1], 2.0d));
            if (sqrt < d) {
                i = i2 / 2;
                d = sqrt;
            }
        }
        if (this.f31496C != 1 || i >= 0 || !this.f31509n.contains(f, f2)) {
            return i;
        }
        return 4;
    }

    /* renamed from: a */
    protected void m4141a(@NonNull Canvas canvas) {
        canvas.save();
        if (this.f31517v) {
            canvas.clipPath(this.f31519x, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f31509n, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.f31518w);
        canvas.restore();
        if (this.f31517v) {
            canvas.drawCircle(this.f31509n.centerX(), this.f31509n.centerY(), Math.min(this.f31509n.width(), this.f31509n.height()) / 2.0f, this.f31520y);
        }
    }

    /* renamed from: b */
    protected void m4137b(@NonNull Canvas canvas) {
        if (this.f31516u) {
            if (this.f31514s == null && !this.f31509n.isEmpty()) {
                this.f31514s = new float[(this.f31511p * 4) + (this.f31512q * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.f31511p; i2++) {
                    int i3 = i + 1;
                    this.f31514s[i] = this.f31509n.left;
                    int i4 = i3 + 1;
                    float f = i2 + 1.0f;
                    this.f31514s[i3] = (this.f31509n.height() * (f / (this.f31511p + 1))) + this.f31509n.top;
                    int i5 = i4 + 1;
                    this.f31514s[i4] = this.f31509n.right;
                    i = i5 + 1;
                    this.f31514s[i5] = (this.f31509n.height() * (f / (this.f31511p + 1))) + this.f31509n.top;
                }
                for (int i6 = 0; i6 < this.f31512q; i6++) {
                    int i7 = i + 1;
                    float f2 = i6 + 1.0f;
                    this.f31514s[i] = (this.f31509n.width() * (f2 / (this.f31512q + 1))) + this.f31509n.left;
                    int i8 = i7 + 1;
                    this.f31514s[i7] = this.f31509n.top;
                    int i9 = i8 + 1;
                    this.f31514s[i8] = (this.f31509n.width() * (f2 / (this.f31512q + 1))) + this.f31509n.left;
                    i = i9 + 1;
                    this.f31514s[i9] = this.f31509n.bottom;
                }
            }
            float[] fArr = this.f31514s;
            if (fArr != null) {
                canvas.drawLines(fArr, this.f31521z);
            }
        }
        if (this.f31515t) {
            canvas.drawRect(this.f31509n, this.f31494A);
        }
        if (this.f31496C != 0) {
            canvas.save();
            this.f31510o.set(this.f31509n);
            RectF rectF = this.f31510o;
            int i10 = this.f31502I;
            rectF.inset(i10, -i10);
            canvas.clipRect(this.f31510o, Region.Op.DIFFERENCE);
            this.f31510o.set(this.f31509n);
            RectF rectF2 = this.f31510o;
            int i11 = this.f31502I;
            rectF2.inset(-i11, i11);
            canvas.clipRect(this.f31510o, Region.Op.DIFFERENCE);
            canvas.drawRect(this.f31509n, this.f31495B);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4142a(@NonNull TypedArray typedArray) {
        this.f31517v = typedArray.getBoolean(C5857R.styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        this.f31518w = typedArray.getColor(C5857R.styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(C5857R.color.ucrop_color_default_dimmed));
        this.f31520y.setColor(this.f31518w);
        this.f31520y.setStyle(Paint.Style.STROKE);
        this.f31520y.setStrokeWidth(1.0f);
        m4138b(typedArray);
        this.f31515t = typedArray.getBoolean(C5857R.styleable.ucrop_UCropView_ucrop_show_frame, true);
        m4135c(typedArray);
        this.f31516u = typedArray.getBoolean(C5857R.styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    /* renamed from: b */
    private void m4138b(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C5857R.styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(C5857R.dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(C5857R.styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(C5857R.color.ucrop_color_default_crop_frame));
        this.f31494A.setStrokeWidth(dimensionPixelSize);
        this.f31494A.setColor(color);
        this.f31494A.setStyle(Paint.Style.STROKE);
        this.f31495B.setStrokeWidth(dimensionPixelSize * 3);
        this.f31495B.setColor(color);
        this.f31495B.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: c */
    private void m4135c(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C5857R.styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(C5857R.dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(C5857R.styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(C5857R.color.ucrop_color_default_crop_grid));
        this.f31521z.setStrokeWidth(dimensionPixelSize);
        this.f31521z.setColor(color);
        this.f31511p = typedArray.getInt(C5857R.styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.f31512q = typedArray.getInt(C5857R.styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }
}
