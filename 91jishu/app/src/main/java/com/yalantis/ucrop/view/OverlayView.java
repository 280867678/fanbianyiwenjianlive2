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
import com.yalantis.ucrop.C6836a;
import com.yalantis.ucrop.C6837b;
import com.yalantis.ucrop.C6843h;
import com.yalantis.ucrop.p387k.AbstractC6849d;
import com.yalantis.ucrop.p390n.C6867g;

/* loaded from: classes2.dex */
public class OverlayView extends View {

    /* renamed from: A */
    private AbstractC6849d f28575A;

    /* renamed from: B */
    private boolean f28576B;

    /* renamed from: a */
    private final RectF f28577a;

    /* renamed from: b */
    private final RectF f28578b;

    /* renamed from: c */
    protected int f28579c;

    /* renamed from: d */
    protected int f28580d;

    /* renamed from: e */
    protected float[] f28581e;

    /* renamed from: f */
    protected float[] f28582f;

    /* renamed from: g */
    private int f28583g;

    /* renamed from: h */
    private int f28584h;

    /* renamed from: i */
    private float f28585i;

    /* renamed from: j */
    private float[] f28586j;

    /* renamed from: k */
    private boolean f28587k;

    /* renamed from: l */
    private boolean f28588l;

    /* renamed from: m */
    private boolean f28589m;

    /* renamed from: n */
    private int f28590n;

    /* renamed from: o */
    private Path f28591o;

    /* renamed from: p */
    private Paint f28592p;

    /* renamed from: q */
    private Paint f28593q;

    /* renamed from: r */
    private Paint f28594r;

    /* renamed from: s */
    private Paint f28595s;

    /* renamed from: t */
    private int f28596t;

    /* renamed from: u */
    private float f28597u;

    /* renamed from: v */
    private float f28598v;

    /* renamed from: w */
    private int f28599w;

    /* renamed from: x */
    private int f28600x;

    /* renamed from: y */
    private int f28601y;

    /* renamed from: z */
    private int f28602z;

    public OverlayView(Context context) {
        this(context, null);
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28577a = new RectF();
        this.f28578b = new RectF();
        this.f28586j = null;
        this.f28591o = new Path();
        this.f28592p = new Paint(1);
        this.f28593q = new Paint(1);
        this.f28594r = new Paint(1);
        this.f28595s = new Paint(1);
        this.f28596t = 0;
        this.f28597u = -1.0f;
        this.f28598v = -1.0f;
        this.f28599w = -1;
        this.f28600x = getResources().getDimensionPixelSize(C6837b.f28373d);
        this.f28601y = getResources().getDimensionPixelSize(C6837b.f28374e);
        this.f28602z = getResources().getDimensionPixelSize(C6837b.f28372c);
        m2614d();
    }

    /* renamed from: c */
    private int m2615c(float f, float f2) {
        double d = this.f28600x;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double sqrt = Math.sqrt(Math.pow(f - this.f28581e[i2], 2.0d) + Math.pow(f2 - this.f28581e[i2 + 1], 2.0d));
            if (sqrt < d) {
                i = i2 / 2;
                d = sqrt;
            }
        }
        if (this.f28596t != 1 || i >= 0 || !this.f28577a.contains(f, f2)) {
            return i;
        }
        return 4;
    }

    /* renamed from: e */
    private void m2613e(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C6843h.f28436U, getResources().getDimensionPixelSize(C6837b.f28370a));
        int color = typedArray.getColor(C6843h.f28435T, getResources().getColor(C6836a.f28360b));
        this.f28594r.setStrokeWidth(dimensionPixelSize);
        this.f28594r.setColor(color);
        this.f28594r.setStyle(Paint.Style.STROKE);
        this.f28595s.setStrokeWidth(dimensionPixelSize * 3);
        this.f28595s.setColor(color);
        this.f28595s.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: f */
    private void m2612f(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C6843h.f28440Y, getResources().getDimensionPixelSize(C6837b.f28371b));
        int color = typedArray.getColor(C6843h.f28437V, getResources().getColor(C6836a.f28361c));
        this.f28593q.setStrokeWidth(dimensionPixelSize);
        this.f28593q.setColor(color);
        this.f28583g = typedArray.getInt(C6843h.f28439X, 2);
        this.f28584h = typedArray.getInt(C6843h.f28438W, 2);
    }

    /* renamed from: i */
    private void m2609i(float f, float f2) {
        this.f28578b.set(this.f28577a);
        int i = this.f28599w;
        boolean z = true;
        if (i == 0) {
            RectF rectF = this.f28578b;
            RectF rectF2 = this.f28577a;
            rectF.set(f, f2, rectF2.right, rectF2.bottom);
        } else if (i == 1) {
            RectF rectF3 = this.f28578b;
            RectF rectF4 = this.f28577a;
            rectF3.set(rectF4.left, f2, f, rectF4.bottom);
        } else if (i == 2) {
            RectF rectF5 = this.f28578b;
            RectF rectF6 = this.f28577a;
            rectF5.set(rectF6.left, rectF6.top, f, f2);
        } else if (i == 3) {
            RectF rectF7 = this.f28578b;
            RectF rectF8 = this.f28577a;
            rectF7.set(f, rectF8.top, rectF8.right, f2);
        } else if (i == 4) {
            this.f28578b.offset(f - this.f28597u, f2 - this.f28598v);
            if (this.f28578b.left <= getLeft() || this.f28578b.top <= getTop() || this.f28578b.right >= getRight() || this.f28578b.bottom >= getBottom()) {
                return;
            }
            this.f28577a.set(this.f28578b);
            m2608j();
            postInvalidate();
            return;
        }
        boolean z2 = this.f28578b.height() >= ((float) this.f28601y);
        if (this.f28578b.width() < this.f28601y) {
            z = false;
        }
        RectF rectF9 = this.f28577a;
        rectF9.set(z ? this.f28578b.left : rectF9.left, z2 ? this.f28578b.top : rectF9.top, z ? this.f28578b.right : rectF9.right, z2 ? this.f28578b.bottom : rectF9.bottom);
        if (z2 || z) {
            m2608j();
            postInvalidate();
        }
    }

    /* renamed from: j */
    private void m2608j() {
        this.f28581e = C6867g.m2646b(this.f28577a);
        this.f28582f = C6867g.m2647a(this.f28577a);
        this.f28586j = null;
        this.f28591o.reset();
        this.f28591o.addCircle(this.f28577a.centerX(), this.f28577a.centerY(), Math.min(this.f28577a.width(), this.f28577a.height()) / 2.0f, Path.Direction.CW);
    }

    /* renamed from: a */
    protected void m2617a(Canvas canvas) {
        if (this.f28588l) {
            if (this.f28586j == null && !this.f28577a.isEmpty()) {
                this.f28586j = new float[(this.f28583g * 4) + (this.f28584h * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.f28583g; i2++) {
                    float[] fArr = this.f28586j;
                    int i3 = i + 1;
                    RectF rectF = this.f28577a;
                    fArr[i] = rectF.left;
                    int i4 = i3 + 1;
                    float f = i2 + 1.0f;
                    float height = rectF.height() * (f / (this.f28583g + 1));
                    RectF rectF2 = this.f28577a;
                    fArr[i3] = height + rectF2.top;
                    float[] fArr2 = this.f28586j;
                    int i5 = i4 + 1;
                    fArr2[i4] = rectF2.right;
                    i = i5 + 1;
                    fArr2[i5] = (rectF2.height() * (f / (this.f28583g + 1))) + this.f28577a.top;
                }
                for (int i6 = 0; i6 < this.f28584h; i6++) {
                    float[] fArr3 = this.f28586j;
                    int i7 = i + 1;
                    float f2 = i6 + 1.0f;
                    float width = this.f28577a.width() * (f2 / (this.f28584h + 1));
                    RectF rectF3 = this.f28577a;
                    fArr3[i] = width + rectF3.left;
                    float[] fArr4 = this.f28586j;
                    int i8 = i7 + 1;
                    fArr4[i7] = rectF3.top;
                    int i9 = i8 + 1;
                    float width2 = rectF3.width() * (f2 / (this.f28584h + 1));
                    RectF rectF4 = this.f28577a;
                    fArr4[i8] = width2 + rectF4.left;
                    i = i9 + 1;
                    this.f28586j[i9] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.f28586j;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.f28593q);
            }
        }
        if (this.f28587k) {
            canvas.drawRect(this.f28577a, this.f28594r);
        }
        if (this.f28596t != 0) {
            canvas.save();
            this.f28578b.set(this.f28577a);
            RectF rectF5 = this.f28578b;
            int i10 = this.f28602z;
            rectF5.inset(i10, -i10);
            canvas.clipRect(this.f28578b, Region.Op.DIFFERENCE);
            this.f28578b.set(this.f28577a);
            RectF rectF6 = this.f28578b;
            int i11 = this.f28602z;
            rectF6.inset(-i11, i11);
            canvas.clipRect(this.f28578b, Region.Op.DIFFERENCE);
            canvas.drawRect(this.f28577a, this.f28595s);
            canvas.restore();
        }
    }

    /* renamed from: b */
    protected void m2616b(Canvas canvas) {
        canvas.save();
        if (this.f28589m) {
            canvas.clipPath(this.f28591o, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f28577a, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.f28590n);
        canvas.restore();
        if (this.f28589m) {
            canvas.drawCircle(this.f28577a.centerX(), this.f28577a.centerY(), Math.min(this.f28577a.width(), this.f28577a.height()) / 2.0f, this.f28592p);
        }
    }

    /* renamed from: d */
    protected void m2614d() {
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void m2611g(TypedArray typedArray) {
        this.f28589m = typedArray.getBoolean(C6843h.f28433R, false);
        int color = typedArray.getColor(C6843h.f28434S, getResources().getColor(C6836a.f28362d));
        this.f28590n = color;
        this.f28592p.setColor(color);
        this.f28592p.setStyle(Paint.Style.STROKE);
        this.f28592p.setStrokeWidth(1.0f);
        m2613e(typedArray);
        this.f28587k = typedArray.getBoolean(C6843h.f28441Z, true);
        m2612f(typedArray);
        this.f28588l = typedArray.getBoolean(C6843h.f28443a0, true);
    }

    public RectF getCropViewRect() {
        return this.f28577a;
    }

    public int getFreestyleCropMode() {
        return this.f28596t;
    }

    public AbstractC6849d getOverlayViewChangeListener() {
        return this.f28575A;
    }

    /* renamed from: h */
    public void m2610h() {
        int i = this.f28579c;
        float f = this.f28585i;
        int i2 = (int) (i / f);
        int i3 = this.f28580d;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.f28577a.set(getPaddingLeft() + i5, getPaddingTop(), getPaddingLeft() + i4 + i5, getPaddingTop() + this.f28580d);
        } else {
            int i6 = (i3 - i2) / 2;
            this.f28577a.set(getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + this.f28579c, getPaddingTop() + i2 + i6);
        }
        AbstractC6849d abstractC6849d = this.f28575A;
        if (abstractC6849d != null) {
            abstractC6849d.mo2584a(this.f28577a);
        }
        m2608j();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m2616b(canvas);
        m2617a(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f28579c = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f28580d = (getHeight() - getPaddingBottom()) - paddingTop;
            if (!this.f28576B) {
                return;
            }
            this.f28576B = false;
            setTargetAspectRatio(this.f28585i);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.f28577a.isEmpty() && this.f28596t != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                int m2615c = m2615c(x, y);
                this.f28599w = m2615c;
                if (m2615c != -1) {
                    z = true;
                }
                if (!z) {
                    this.f28597u = -1.0f;
                    this.f28598v = -1.0f;
                } else if (this.f28597u < 0.0f) {
                    this.f28597u = x;
                    this.f28598v = y;
                }
                return z;
            } else if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.f28599w != -1) {
                float min = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float min2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                m2609i(min, min2);
                this.f28597u = min;
                this.f28598v = min2;
                return true;
            } else if ((motionEvent.getAction() & 255) == 1) {
                this.f28597u = -1.0f;
                this.f28598v = -1.0f;
                this.f28599w = -1;
                AbstractC6849d abstractC6849d = this.f28575A;
                if (abstractC6849d != null) {
                    abstractC6849d.mo2584a(this.f28577a);
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.f28589m = z;
    }

    public void setCropFrameColor(int i) {
        this.f28594r.setColor(i);
    }

    public void setCropFrameStrokeWidth(int i) {
        this.f28594r.setStrokeWidth(i);
    }

    public void setCropGridColor(int i) {
        this.f28593q.setColor(i);
    }

    public void setCropGridColumnCount(int i) {
        this.f28584h = i;
        this.f28586j = null;
    }

    public void setCropGridRowCount(int i) {
        this.f28583g = i;
        this.f28586j = null;
    }

    public void setCropGridStrokeWidth(int i) {
        this.f28593q.setStrokeWidth(i);
    }

    public void setDimmedColor(int i) {
        this.f28590n = i;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.f28596t = z ? 1 : 0;
    }

    public void setFreestyleCropMode(int i) {
        this.f28596t = i;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(AbstractC6849d abstractC6849d) {
        this.f28575A = abstractC6849d;
    }

    public void setShowCropFrame(boolean z) {
        this.f28587k = z;
    }

    public void setShowCropGrid(boolean z) {
        this.f28588l = z;
    }

    public void setTargetAspectRatio(float f) {
        this.f28585i = f;
        if (this.f28579c <= 0) {
            this.f28576B = true;
            return;
        }
        m2610h();
        postInvalidate();
    }
}
