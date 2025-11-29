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
import com.yalantis.ucrop.C7178a;
import com.yalantis.ucrop.C7179b;
import com.yalantis.ucrop.C7185h;
import com.yalantis.ucrop.p392k.AbstractC7191d;
import com.yalantis.ucrop.p395n.C7209g;

/* loaded from: classes2.dex */
public class OverlayView extends View {

    /* renamed from: A */
    private AbstractC7191d f29333A;

    /* renamed from: B */
    private boolean f29334B;

    /* renamed from: a */
    private final RectF f29335a;

    /* renamed from: b */
    private final RectF f29336b;

    /* renamed from: c */
    protected int f29337c;

    /* renamed from: d */
    protected int f29338d;

    /* renamed from: e */
    protected float[] f29339e;

    /* renamed from: f */
    protected float[] f29340f;

    /* renamed from: g */
    private int f29341g;

    /* renamed from: h */
    private int f29342h;

    /* renamed from: i */
    private float f29343i;

    /* renamed from: j */
    private float[] f29344j;

    /* renamed from: k */
    private boolean f29345k;

    /* renamed from: l */
    private boolean f29346l;

    /* renamed from: m */
    private boolean f29347m;

    /* renamed from: n */
    private int f29348n;

    /* renamed from: o */
    private Path f29349o;

    /* renamed from: p */
    private Paint f29350p;

    /* renamed from: q */
    private Paint f29351q;

    /* renamed from: r */
    private Paint f29352r;

    /* renamed from: s */
    private Paint f29353s;

    /* renamed from: t */
    private int f29354t;

    /* renamed from: u */
    private float f29355u;

    /* renamed from: v */
    private float f29356v;

    /* renamed from: w */
    private int f29357w;

    /* renamed from: x */
    private int f29358x;

    /* renamed from: y */
    private int f29359y;

    /* renamed from: z */
    private int f29360z;

    public OverlayView(Context context) {
        this(context, null);
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29335a = new RectF();
        this.f29336b = new RectF();
        this.f29344j = null;
        this.f29349o = new Path();
        this.f29350p = new Paint(1);
        this.f29351q = new Paint(1);
        this.f29352r = new Paint(1);
        this.f29353s = new Paint(1);
        this.f29354t = 0;
        this.f29355u = -1.0f;
        this.f29356v = -1.0f;
        this.f29357w = -1;
        this.f29358x = getResources().getDimensionPixelSize(C7179b.f29131d);
        this.f29359y = getResources().getDimensionPixelSize(C7179b.f29132e);
        this.f29360z = getResources().getDimensionPixelSize(C7179b.f29130c);
        m2743d();
    }

    /* renamed from: c */
    private int m2744c(float f, float f2) {
        double d = this.f29358x;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double sqrt = Math.sqrt(Math.pow(f - this.f29339e[i2], 2.0d) + Math.pow(f2 - this.f29339e[i2 + 1], 2.0d));
            if (sqrt < d) {
                i = i2 / 2;
                d = sqrt;
            }
        }
        if (this.f29354t != 1 || i >= 0 || !this.f29335a.contains(f, f2)) {
            return i;
        }
        return 4;
    }

    /* renamed from: e */
    private void m2742e(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C7185h.f29194U, getResources().getDimensionPixelSize(C7179b.f29128a));
        int color = typedArray.getColor(C7185h.f29193T, getResources().getColor(C7178a.f29118b));
        this.f29352r.setStrokeWidth(dimensionPixelSize);
        this.f29352r.setColor(color);
        this.f29352r.setStyle(Paint.Style.STROKE);
        this.f29353s.setStrokeWidth(dimensionPixelSize * 3);
        this.f29353s.setColor(color);
        this.f29353s.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: f */
    private void m2741f(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C7185h.f29198Y, getResources().getDimensionPixelSize(C7179b.f29129b));
        int color = typedArray.getColor(C7185h.f29195V, getResources().getColor(C7178a.f29119c));
        this.f29351q.setStrokeWidth(dimensionPixelSize);
        this.f29351q.setColor(color);
        this.f29341g = typedArray.getInt(C7185h.f29197X, 2);
        this.f29342h = typedArray.getInt(C7185h.f29196W, 2);
    }

    /* renamed from: i */
    private void m2738i(float f, float f2) {
        this.f29336b.set(this.f29335a);
        int i = this.f29357w;
        boolean z = true;
        if (i == 0) {
            RectF rectF = this.f29336b;
            RectF rectF2 = this.f29335a;
            rectF.set(f, f2, rectF2.right, rectF2.bottom);
        } else if (i == 1) {
            RectF rectF3 = this.f29336b;
            RectF rectF4 = this.f29335a;
            rectF3.set(rectF4.left, f2, f, rectF4.bottom);
        } else if (i == 2) {
            RectF rectF5 = this.f29336b;
            RectF rectF6 = this.f29335a;
            rectF5.set(rectF6.left, rectF6.top, f, f2);
        } else if (i == 3) {
            RectF rectF7 = this.f29336b;
            RectF rectF8 = this.f29335a;
            rectF7.set(f, rectF8.top, rectF8.right, f2);
        } else if (i == 4) {
            this.f29336b.offset(f - this.f29355u, f2 - this.f29356v);
            if (this.f29336b.left <= getLeft() || this.f29336b.top <= getTop() || this.f29336b.right >= getRight() || this.f29336b.bottom >= getBottom()) {
                return;
            }
            this.f29335a.set(this.f29336b);
            m2737j();
            postInvalidate();
            return;
        }
        boolean z2 = this.f29336b.height() >= ((float) this.f29359y);
        if (this.f29336b.width() < this.f29359y) {
            z = false;
        }
        RectF rectF9 = this.f29335a;
        rectF9.set(z ? this.f29336b.left : rectF9.left, z2 ? this.f29336b.top : rectF9.top, z ? this.f29336b.right : rectF9.right, z2 ? this.f29336b.bottom : rectF9.bottom);
        if (z2 || z) {
            m2737j();
            postInvalidate();
        }
    }

    /* renamed from: j */
    private void m2737j() {
        this.f29339e = C7209g.m2775b(this.f29335a);
        this.f29340f = C7209g.m2776a(this.f29335a);
        this.f29344j = null;
        this.f29349o.reset();
        this.f29349o.addCircle(this.f29335a.centerX(), this.f29335a.centerY(), Math.min(this.f29335a.width(), this.f29335a.height()) / 2.0f, Path.Direction.CW);
    }

    /* renamed from: a */
    protected void m2746a(Canvas canvas) {
        if (this.f29346l) {
            if (this.f29344j == null && !this.f29335a.isEmpty()) {
                this.f29344j = new float[(this.f29341g * 4) + (this.f29342h * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.f29341g; i2++) {
                    float[] fArr = this.f29344j;
                    int i3 = i + 1;
                    RectF rectF = this.f29335a;
                    fArr[i] = rectF.left;
                    int i4 = i3 + 1;
                    float f = i2 + 1.0f;
                    float height = rectF.height() * (f / (this.f29341g + 1));
                    RectF rectF2 = this.f29335a;
                    fArr[i3] = height + rectF2.top;
                    float[] fArr2 = this.f29344j;
                    int i5 = i4 + 1;
                    fArr2[i4] = rectF2.right;
                    i = i5 + 1;
                    fArr2[i5] = (rectF2.height() * (f / (this.f29341g + 1))) + this.f29335a.top;
                }
                for (int i6 = 0; i6 < this.f29342h; i6++) {
                    float[] fArr3 = this.f29344j;
                    int i7 = i + 1;
                    float f2 = i6 + 1.0f;
                    float width = this.f29335a.width() * (f2 / (this.f29342h + 1));
                    RectF rectF3 = this.f29335a;
                    fArr3[i] = width + rectF3.left;
                    float[] fArr4 = this.f29344j;
                    int i8 = i7 + 1;
                    fArr4[i7] = rectF3.top;
                    int i9 = i8 + 1;
                    float width2 = rectF3.width() * (f2 / (this.f29342h + 1));
                    RectF rectF4 = this.f29335a;
                    fArr4[i8] = width2 + rectF4.left;
                    i = i9 + 1;
                    this.f29344j[i9] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.f29344j;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.f29351q);
            }
        }
        if (this.f29345k) {
            canvas.drawRect(this.f29335a, this.f29352r);
        }
        if (this.f29354t != 0) {
            canvas.save();
            this.f29336b.set(this.f29335a);
            RectF rectF5 = this.f29336b;
            int i10 = this.f29360z;
            rectF5.inset(i10, -i10);
            canvas.clipRect(this.f29336b, Region.Op.DIFFERENCE);
            this.f29336b.set(this.f29335a);
            RectF rectF6 = this.f29336b;
            int i11 = this.f29360z;
            rectF6.inset(-i11, i11);
            canvas.clipRect(this.f29336b, Region.Op.DIFFERENCE);
            canvas.drawRect(this.f29335a, this.f29353s);
            canvas.restore();
        }
    }

    /* renamed from: b */
    protected void m2745b(Canvas canvas) {
        canvas.save();
        if (this.f29347m) {
            canvas.clipPath(this.f29349o, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f29335a, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.f29348n);
        canvas.restore();
        if (this.f29347m) {
            canvas.drawCircle(this.f29335a.centerX(), this.f29335a.centerY(), Math.min(this.f29335a.width(), this.f29335a.height()) / 2.0f, this.f29350p);
        }
    }

    /* renamed from: d */
    protected void m2743d() {
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void m2740g(TypedArray typedArray) {
        this.f29347m = typedArray.getBoolean(C7185h.f29191R, false);
        int color = typedArray.getColor(C7185h.f29192S, getResources().getColor(C7178a.f29120d));
        this.f29348n = color;
        this.f29350p.setColor(color);
        this.f29350p.setStyle(Paint.Style.STROKE);
        this.f29350p.setStrokeWidth(1.0f);
        m2742e(typedArray);
        this.f29345k = typedArray.getBoolean(C7185h.f29199Z, true);
        m2741f(typedArray);
        this.f29346l = typedArray.getBoolean(C7185h.f29201a0, true);
    }

    public RectF getCropViewRect() {
        return this.f29335a;
    }

    public int getFreestyleCropMode() {
        return this.f29354t;
    }

    public AbstractC7191d getOverlayViewChangeListener() {
        return this.f29333A;
    }

    /* renamed from: h */
    public void m2739h() {
        int i = this.f29337c;
        float f = this.f29343i;
        int i2 = (int) (i / f);
        int i3 = this.f29338d;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.f29335a.set(getPaddingLeft() + i5, getPaddingTop(), getPaddingLeft() + i4 + i5, getPaddingTop() + this.f29338d);
        } else {
            int i6 = (i3 - i2) / 2;
            this.f29335a.set(getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + this.f29337c, getPaddingTop() + i2 + i6);
        }
        AbstractC7191d abstractC7191d = this.f29333A;
        if (abstractC7191d != null) {
            abstractC7191d.mo2713a(this.f29335a);
        }
        m2737j();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m2745b(canvas);
        m2746a(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f29337c = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f29338d = (getHeight() - getPaddingBottom()) - paddingTop;
            if (!this.f29334B) {
                return;
            }
            this.f29334B = false;
            setTargetAspectRatio(this.f29343i);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.f29335a.isEmpty() && this.f29354t != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                int m2744c = m2744c(x, y);
                this.f29357w = m2744c;
                if (m2744c != -1) {
                    z = true;
                }
                if (!z) {
                    this.f29355u = -1.0f;
                    this.f29356v = -1.0f;
                } else if (this.f29355u < 0.0f) {
                    this.f29355u = x;
                    this.f29356v = y;
                }
                return z;
            } else if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.f29357w != -1) {
                float min = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float min2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                m2738i(min, min2);
                this.f29355u = min;
                this.f29356v = min2;
                return true;
            } else if ((motionEvent.getAction() & 255) == 1) {
                this.f29355u = -1.0f;
                this.f29356v = -1.0f;
                this.f29357w = -1;
                AbstractC7191d abstractC7191d = this.f29333A;
                if (abstractC7191d != null) {
                    abstractC7191d.mo2713a(this.f29335a);
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.f29347m = z;
    }

    public void setCropFrameColor(int i) {
        this.f29352r.setColor(i);
    }

    public void setCropFrameStrokeWidth(int i) {
        this.f29352r.setStrokeWidth(i);
    }

    public void setCropGridColor(int i) {
        this.f29351q.setColor(i);
    }

    public void setCropGridColumnCount(int i) {
        this.f29342h = i;
        this.f29344j = null;
    }

    public void setCropGridRowCount(int i) {
        this.f29341g = i;
        this.f29344j = null;
    }

    public void setCropGridStrokeWidth(int i) {
        this.f29351q.setStrokeWidth(i);
    }

    public void setDimmedColor(int i) {
        this.f29348n = i;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.f29354t = z ? 1 : 0;
    }

    public void setFreestyleCropMode(int i) {
        this.f29354t = i;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(AbstractC7191d abstractC7191d) {
        this.f29333A = abstractC7191d;
    }

    public void setShowCropFrame(boolean z) {
        this.f29345k = z;
    }

    public void setShowCropGrid(boolean z) {
        this.f29346l = z;
    }

    public void setTargetAspectRatio(float f) {
        this.f29343i = f;
        if (this.f29337c <= 0) {
            this.f29334B = true;
            return;
        }
        m2739h();
        postInvalidate();
    }
}
