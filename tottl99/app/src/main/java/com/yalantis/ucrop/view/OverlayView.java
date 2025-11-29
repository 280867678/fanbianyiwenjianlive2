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
import com.yalantis.ucrop.C6809a;
import com.yalantis.ucrop.C6810b;
import com.yalantis.ucrop.C6816h;
import com.yalantis.ucrop.p388k.AbstractC6822d;
import com.yalantis.ucrop.p391n.C6840g;

/* loaded from: classes2.dex */
public class OverlayView extends View {

    /* renamed from: A */
    private AbstractC6822d f25726A;

    /* renamed from: B */
    private boolean f25727B;

    /* renamed from: a */
    private final RectF f25728a;

    /* renamed from: b */
    private final RectF f25729b;

    /* renamed from: c */
    protected int f25730c;

    /* renamed from: d */
    protected int f25731d;

    /* renamed from: e */
    protected float[] f25732e;

    /* renamed from: f */
    protected float[] f25733f;

    /* renamed from: g */
    private int f25734g;

    /* renamed from: h */
    private int f25735h;

    /* renamed from: i */
    private float f25736i;

    /* renamed from: j */
    private float[] f25737j;

    /* renamed from: k */
    private boolean f25738k;

    /* renamed from: l */
    private boolean f25739l;

    /* renamed from: m */
    private boolean f25740m;

    /* renamed from: n */
    private int f25741n;

    /* renamed from: o */
    private Path f25742o;

    /* renamed from: p */
    private Paint f25743p;

    /* renamed from: q */
    private Paint f25744q;

    /* renamed from: r */
    private Paint f25745r;

    /* renamed from: s */
    private Paint f25746s;

    /* renamed from: t */
    private int f25747t;

    /* renamed from: u */
    private float f25748u;

    /* renamed from: v */
    private float f25749v;

    /* renamed from: w */
    private int f25750w;

    /* renamed from: x */
    private int f25751x;

    /* renamed from: y */
    private int f25752y;

    /* renamed from: z */
    private int f25753z;

    public OverlayView(Context context) {
        this(context, null);
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25728a = new RectF();
        this.f25729b = new RectF();
        this.f25737j = null;
        this.f25742o = new Path();
        this.f25743p = new Paint(1);
        this.f25744q = new Paint(1);
        this.f25745r = new Paint(1);
        this.f25746s = new Paint(1);
        this.f25747t = 0;
        this.f25748u = -1.0f;
        this.f25749v = -1.0f;
        this.f25750w = -1;
        this.f25751x = getResources().getDimensionPixelSize(C6810b.f25524d);
        this.f25752y = getResources().getDimensionPixelSize(C6810b.f25525e);
        this.f25753z = getResources().getDimensionPixelSize(C6810b.f25523c);
        mo24453d();
    }

    /* renamed from: c */
    private int m29731c(float f, float f2) {
        double d = this.f25751x;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double sqrt = Math.sqrt(Math.pow(f - this.f25732e[i2], 2.0d) + Math.pow(f2 - this.f25732e[i2 + 1], 2.0d));
            if (sqrt < d) {
                i = i2 / 2;
                d = sqrt;
            }
        }
        if (this.f25747t != 1 || i >= 0 || !this.f25728a.contains(f, f2)) {
            return i;
        }
        return 4;
    }

    /* renamed from: e */
    private void m29732e(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C6816h.f25587U, getResources().getDimensionPixelSize(C6810b.f25521a));
        int color = typedArray.getColor(C6816h.f25586T, getResources().getColor(C6809a.f25511b));
        this.f25745r.setStrokeWidth(dimensionPixelSize);
        this.f25745r.setColor(color);
        this.f25745r.setStyle(Paint.Style.STROKE);
        this.f25746s.setStrokeWidth(dimensionPixelSize * 3);
        this.f25746s.setColor(color);
        this.f25746s.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: f */
    private void m29733f(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(C6816h.f25591Y, getResources().getDimensionPixelSize(C6810b.f25522b));
        int color = typedArray.getColor(C6816h.f25588V, getResources().getColor(C6809a.f25512c));
        this.f25744q.setStrokeWidth(dimensionPixelSize);
        this.f25744q.setColor(color);
        this.f25734g = typedArray.getInt(C6816h.f25590X, 2);
        this.f25735h = typedArray.getInt(C6816h.f25589W, 2);
    }

    /* renamed from: i */
    private void m29734i(float f, float f2) {
        this.f25729b.set(this.f25728a);
        int i = this.f25750w;
        boolean z = true;
        if (i == 0) {
            RectF rectF = this.f25729b;
            RectF rectF2 = this.f25728a;
            rectF.set(f, f2, rectF2.right, rectF2.bottom);
        } else if (i == 1) {
            RectF rectF3 = this.f25729b;
            RectF rectF4 = this.f25728a;
            rectF3.set(rectF4.left, f2, f, rectF4.bottom);
        } else if (i == 2) {
            RectF rectF5 = this.f25729b;
            RectF rectF6 = this.f25728a;
            rectF5.set(rectF6.left, rectF6.top, f, f2);
        } else if (i == 3) {
            RectF rectF7 = this.f25729b;
            RectF rectF8 = this.f25728a;
            rectF7.set(f, rectF8.top, rectF8.right, f2);
        } else if (i == 4) {
            this.f25729b.offset(f - this.f25748u, f2 - this.f25749v);
            if (this.f25729b.left <= getLeft() || this.f25729b.top <= getTop() || this.f25729b.right >= getRight() || this.f25729b.bottom >= getBottom()) {
                return;
            }
            this.f25728a.set(this.f25729b);
            m29735j();
            postInvalidate();
            return;
        }
        boolean z2 = this.f25729b.height() >= ((float) this.f25752y);
        if (this.f25729b.width() < this.f25752y) {
            z = false;
        }
        RectF rectF9 = this.f25728a;
        rectF9.set(z ? this.f25729b.left : rectF9.left, z2 ? this.f25729b.top : rectF9.top, z ? this.f25729b.right : rectF9.right, z2 ? this.f25729b.bottom : rectF9.bottom);
        if (z2 || z) {
            m29735j();
            postInvalidate();
        }
    }

    /* renamed from: j */
    private void m29735j() {
        this.f25732e = C6840g.m29699b(this.f25728a);
        this.f25733f = C6840g.m29698a(this.f25728a);
        this.f25737j = null;
        this.f25742o.reset();
        this.f25742o.addCircle(this.f25728a.centerX(), this.f25728a.centerY(), Math.min(this.f25728a.width(), this.f25728a.height()) / 2.0f, Path.Direction.CW);
    }

    /* renamed from: a */
    protected void mo24451a(Canvas canvas) {
        if (this.f25739l) {
            if (this.f25737j == null && !this.f25728a.isEmpty()) {
                this.f25737j = new float[(this.f25734g * 4) + (this.f25735h * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.f25734g; i2++) {
                    float[] fArr = this.f25737j;
                    int i3 = i + 1;
                    RectF rectF = this.f25728a;
                    fArr[i] = rectF.left;
                    int i4 = i3 + 1;
                    float f = i2 + 1.0f;
                    float height = rectF.height() * (f / (this.f25734g + 1));
                    RectF rectF2 = this.f25728a;
                    fArr[i3] = height + rectF2.top;
                    float[] fArr2 = this.f25737j;
                    int i5 = i4 + 1;
                    fArr2[i4] = rectF2.right;
                    i = i5 + 1;
                    fArr2[i5] = (rectF2.height() * (f / (this.f25734g + 1))) + this.f25728a.top;
                }
                for (int i6 = 0; i6 < this.f25735h; i6++) {
                    float[] fArr3 = this.f25737j;
                    int i7 = i + 1;
                    float f2 = i6 + 1.0f;
                    float width = this.f25728a.width() * (f2 / (this.f25735h + 1));
                    RectF rectF3 = this.f25728a;
                    fArr3[i] = width + rectF3.left;
                    float[] fArr4 = this.f25737j;
                    int i8 = i7 + 1;
                    fArr4[i7] = rectF3.top;
                    int i9 = i8 + 1;
                    float width2 = rectF3.width() * (f2 / (this.f25735h + 1));
                    RectF rectF4 = this.f25728a;
                    fArr4[i8] = width2 + rectF4.left;
                    i = i9 + 1;
                    this.f25737j[i9] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.f25737j;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.f25744q);
            }
        }
        if (this.f25738k) {
            canvas.drawRect(this.f25728a, this.f25745r);
        }
        if (this.f25747t != 0) {
            canvas.save();
            this.f25729b.set(this.f25728a);
            RectF rectF5 = this.f25729b;
            int i10 = this.f25753z;
            rectF5.inset(i10, -i10);
            canvas.clipRect(this.f25729b, Region.Op.DIFFERENCE);
            this.f25729b.set(this.f25728a);
            RectF rectF6 = this.f25729b;
            int i11 = this.f25753z;
            rectF6.inset(-i11, i11);
            canvas.clipRect(this.f25729b, Region.Op.DIFFERENCE);
            canvas.drawRect(this.f25728a, this.f25746s);
            canvas.restore();
        }
    }

    /* renamed from: b */
    protected void mo24452b(Canvas canvas) {
        canvas.save();
        if (this.f25740m) {
            canvas.clipPath(this.f25742o, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f25728a, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.f25741n);
        canvas.restore();
        if (this.f25740m) {
            canvas.drawCircle(this.f25728a.centerX(), this.f25728a.centerY(), Math.min(this.f25728a.width(), this.f25728a.height()) / 2.0f, this.f25743p);
        }
    }

    /* renamed from: d */
    protected void mo24453d() {
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo24454g(TypedArray typedArray) {
        this.f25740m = typedArray.getBoolean(C6816h.f25584R, false);
        int color = typedArray.getColor(C6816h.f25585S, getResources().getColor(C6809a.f25513d));
        this.f25741n = color;
        this.f25743p.setColor(color);
        this.f25743p.setStyle(Paint.Style.STROKE);
        this.f25743p.setStrokeWidth(1.0f);
        m29732e(typedArray);
        this.f25738k = typedArray.getBoolean(C6816h.f25592Z, true);
        m29733f(typedArray);
        this.f25739l = typedArray.getBoolean(C6816h.f25594a0, true);
    }

    public RectF getCropViewRect() {
        return this.f25728a;
    }

    public int getFreestyleCropMode() {
        return this.f25747t;
    }

    public AbstractC6822d getOverlayViewChangeListener() {
        return this.f25726A;
    }

    /* renamed from: h */
    public void mo24458h() {
        int i = this.f25730c;
        float f = this.f25736i;
        int i2 = (int) (i / f);
        int i3 = this.f25731d;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.f25728a.set(getPaddingLeft() + i5, getPaddingTop(), getPaddingLeft() + i4 + i5, getPaddingTop() + this.f25731d);
        } else {
            int i6 = (i3 - i2) / 2;
            this.f25728a.set(getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + this.f25730c, getPaddingTop() + i2 + i6);
        }
        AbstractC6822d abstractC6822d = this.f25726A;
        if (abstractC6822d != null) {
            abstractC6822d.mo24356a(this.f25728a);
        }
        m29735j();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        mo24452b(canvas);
        mo24451a(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f25730c = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f25731d = (getHeight() - getPaddingBottom()) - paddingTop;
            if (!this.f25727B) {
                return;
            }
            this.f25727B = false;
            setTargetAspectRatio(this.f25736i);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.f25728a.isEmpty() && this.f25747t != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                int m29731c = m29731c(x, y);
                this.f25750w = m29731c;
                if (m29731c != -1) {
                    z = true;
                }
                if (!z) {
                    this.f25748u = -1.0f;
                    this.f25749v = -1.0f;
                } else if (this.f25748u < 0.0f) {
                    this.f25748u = x;
                    this.f25749v = y;
                }
                return z;
            } else if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.f25750w != -1) {
                float min = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float min2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                m29734i(min, min2);
                this.f25748u = min;
                this.f25749v = min2;
                return true;
            } else if ((motionEvent.getAction() & 255) == 1) {
                this.f25748u = -1.0f;
                this.f25749v = -1.0f;
                this.f25750w = -1;
                AbstractC6822d abstractC6822d = this.f25726A;
                if (abstractC6822d != null) {
                    abstractC6822d.mo24356a(this.f25728a);
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.f25740m = z;
    }

    public void setCropFrameColor(int i) {
        this.f25745r.setColor(i);
    }

    public void setCropFrameStrokeWidth(int i) {
        this.f25745r.setStrokeWidth(i);
    }

    public void setCropGridColor(int i) {
        this.f25744q.setColor(i);
    }

    public void setCropGridColumnCount(int i) {
        this.f25735h = i;
        this.f25737j = null;
    }

    public void setCropGridRowCount(int i) {
        this.f25734g = i;
        this.f25737j = null;
    }

    public void setCropGridStrokeWidth(int i) {
        this.f25744q.setStrokeWidth(i);
    }

    public void setDimmedColor(int i) {
        this.f25741n = i;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.f25747t = z ? 1 : 0;
    }

    public void setFreestyleCropMode(int i) {
        this.f25747t = i;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(AbstractC6822d abstractC6822d) {
        this.f25726A = abstractC6822d;
    }

    public void setShowCropFrame(boolean z) {
        this.f25738k = z;
    }

    public void setShowCropGrid(boolean z) {
        this.f25739l = z;
    }

    public void setTargetAspectRatio(float f) {
        this.f25736i = f;
        if (this.f25730c <= 0) {
            this.f25727B = true;
            return;
        }
        mo24458h();
        postInvalidate();
    }
}
