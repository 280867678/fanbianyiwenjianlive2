package com.huantansheng.easyphotos.models.puzzle;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.C0464b;
import p063c.p221k.p222a.C3129c;

/* loaded from: classes.dex */
public class DegreeSeekBar extends View {

    /* renamed from: a */
    private Paint f19959a;

    /* renamed from: b */
    private Paint f19960b;

    /* renamed from: c */
    private Paint.FontMetricsInt f19961c;

    /* renamed from: d */
    private int f19962d;

    /* renamed from: e */
    private float[] f19963e;

    /* renamed from: f */
    private final Rect f19964f;

    /* renamed from: g */
    private AbstractC5179a f19965g;

    /* renamed from: h */
    private float f19966h;

    /* renamed from: i */
    private Paint f19967i;

    /* renamed from: j */
    private float f19968j;

    /* renamed from: k */
    private boolean f19969k;

    /* renamed from: l */
    private int f19970l;

    /* renamed from: m */
    private Path f19971m;

    /* renamed from: n */
    private int f19972n;

    /* renamed from: o */
    private int f19973o;

    /* renamed from: p */
    private int f19974p;

    /* renamed from: q */
    private int f19975q;

    /* renamed from: r */
    private int f19976r;

    /* renamed from: s */
    private float f19977s;

    /* renamed from: t */
    private int f19978t;

    /* renamed from: u */
    private int f19979u;

    /* renamed from: v */
    private String f19980v;

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar$a */
    /* loaded from: classes.dex */
    public interface AbstractC5179a {
        /* renamed from: a */
        void mo8896a();

        /* renamed from: b */
        void mo8895b();

        /* renamed from: c */
        void mo8894c(int i);
    }

    public DegreeSeekBar(Context context) {
        this(context, null);
    }

    public DegreeSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DegreeSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19964f = new Rect();
        this.f19971m = new Path();
        this.f19972n = 0;
        this.f19973o = 51;
        this.f19977s = 2.1f;
        this.f19978t = -45;
        this.f19979u = 45;
        this.f19980v = "";
        m9231b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        r5.f19959a.setAlpha(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (java.lang.Math.abs(r6 - r5.f19972n) <= 7) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002a, code lost:
        if (java.lang.Math.abs(r6 - r5.f19972n) <= 7) goto L19;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m9232a(int i, Canvas canvas, boolean z) {
        if (!z) {
            this.f19959a.setAlpha(100);
        } else if (this.f19969k) {
            this.f19959a.setAlpha(Math.min(255, (Math.abs(i - this.f19972n) * 255) / 15));
        } else {
            this.f19959a.setAlpha(100);
        }
        if (i == 0) {
            if (Math.abs(this.f19972n) >= 15 && !this.f19969k) {
                this.f19959a.setAlpha(180);
            }
            canvas.drawText("0°", ((getWidth() / 2) - (this.f19963e[0] / 2.0f)) - ((this.f19972n / 2) * this.f19968j), (getHeight() / 2) - 10, this.f19959a);
            return;
        }
        float f = this.f19968j;
        canvas.drawText(i + this.f19980v, (((getWidth() / 2) + ((i * f) / 2.0f)) - ((this.f19963e[0] / 2.0f) * 3.0f)) - ((this.f19972n / 2) * f), (getHeight() / 2) - 10, this.f19959a);
    }

    /* renamed from: b */
    private void m9231b() {
        Context context = getContext();
        int i = C3129c.f12887c;
        this.f19974p = C0464b.m25682b(context, i);
        this.f19975q = C0464b.m25682b(getContext(), i);
        this.f19976r = C0464b.m25682b(getContext(), C3129c.f12886b);
        Paint paint = new Paint(1);
        this.f19967i = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f19967i.setColor(this.f19974p);
        this.f19967i.setStrokeWidth(2.0f);
        Paint paint2 = new Paint();
        this.f19959a = paint2;
        paint2.setColor(this.f19975q);
        this.f19959a.setStyle(Paint.Style.STROKE);
        this.f19959a.setAntiAlias(true);
        this.f19959a.setTextSize(24.0f);
        this.f19959a.setTextAlign(Paint.Align.LEFT);
        this.f19959a.setAlpha(100);
        this.f19961c = this.f19959a.getFontMetricsInt();
        float[] fArr = new float[1];
        this.f19963e = fArr;
        this.f19959a.getTextWidths("0", fArr);
        Paint paint3 = new Paint();
        this.f19960b = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.f19960b.setAlpha(255);
        this.f19960b.setAntiAlias(true);
    }

    /* renamed from: c */
    private void m9230c(MotionEvent motionEvent, float f) {
        this.f19970l = (int) (this.f19970l - f);
        postInvalidate();
        this.f19966h = motionEvent.getX();
        int i = (int) ((this.f19970l * this.f19977s) / this.f19968j);
        this.f19972n = i;
        AbstractC5179a abstractC5179a = this.f19965g;
        if (abstractC5179a != null) {
            abstractC5179a.mo8894c(i);
        }
    }

    /* renamed from: d */
    public void m9229d(int i, int i2) {
        if (i > i2) {
            Log.e("DegreeSeekBar", "setDegreeRange: error, max must greater than min");
            return;
        }
        this.f19978t = i;
        this.f19979u = i2;
        int i3 = this.f19972n;
        if (i3 > i2 || i3 < i) {
            this.f19972n = (i + i2) / 2;
        }
        this.f19970l = (int) ((this.f19972n * this.f19968j) / this.f19977s);
        invalidate();
    }

    public int getCenterTextColor() {
        return this.f19976r;
    }

    public float getDragFactor() {
        return this.f19977s;
    }

    public int getPointColor() {
        return this.f19974p;
    }

    public int getTextColor() {
        return this.f19975q;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        String str;
        float width;
        float f;
        Paint paint;
        Paint paint2;
        int abs;
        super.onDraw(canvas);
        canvas.getClipBounds(this.f19964f);
        int i = (this.f19973o / 2) + ((0 - this.f19972n) / 2);
        this.f19967i.setColor(this.f19974p);
        int i2 = 0;
        while (true) {
            int i3 = 255;
            if (i2 >= this.f19973o) {
                break;
            }
            if (i2 <= i - (Math.abs(this.f19978t) / 2) || i2 >= (Math.abs(this.f19979u) / 2) + i || !this.f19969k) {
                this.f19967i.setAlpha(100);
            } else {
                this.f19967i.setAlpha(255);
            }
            int i4 = this.f19973o;
            if (i2 > (i4 / 2) - 8 && i2 < (i4 / 2) + 8 && i2 > i - (Math.abs(this.f19978t) / 2) && i2 < (Math.abs(this.f19979u) / 2) + i) {
                if (this.f19969k) {
                    paint2 = this.f19967i;
                    abs = Math.abs((this.f19973o / 2) - i2) * 255;
                } else {
                    paint2 = this.f19967i;
                    abs = Math.abs((this.f19973o / 2) - i2) * 100;
                }
                paint2.setAlpha(abs / 8);
            }
            canvas.drawPoint(this.f19964f.centerX() + ((i2 - (this.f19973o / 2)) * this.f19968j), this.f19964f.centerY(), this.f19967i);
            if (this.f19972n != 0 && i2 == i) {
                if (this.f19969k) {
                    paint = this.f19959a;
                } else {
                    paint = this.f19959a;
                    i3 = 192;
                }
                paint.setAlpha(i3);
                this.f19967i.setStrokeWidth(4.0f);
                canvas.drawPoint(this.f19964f.centerX() + ((i2 - (this.f19973o / 2)) * this.f19968j), this.f19964f.centerY(), this.f19967i);
                this.f19967i.setStrokeWidth(2.0f);
                this.f19959a.setAlpha(100);
            }
            i2++;
        }
        for (int i5 = -180; i5 <= 180; i5 += 15) {
            if (i5 < this.f19978t || i5 > this.f19979u) {
                m9232a(i5, canvas, false);
            } else {
                m9232a(i5, canvas, true);
            }
        }
        this.f19959a.setTextSize(28.0f);
        this.f19959a.setAlpha(255);
        this.f19959a.setColor(this.f19976r);
        int i6 = this.f19972n;
        if (i6 >= 10) {
            str = this.f19972n + this.f19980v;
            width = getWidth() / 2;
            f = this.f19963e[0];
        } else if (i6 <= -10) {
            str = this.f19972n + this.f19980v;
            width = getWidth() / 2;
            f = (this.f19963e[0] / 2.0f) * 3.0f;
        } else if (i6 < 0) {
            str = this.f19972n + this.f19980v;
            width = getWidth() / 2;
            f = this.f19963e[0];
        } else {
            str = this.f19972n + this.f19980v;
            width = getWidth() / 2;
            f = this.f19963e[0] / 2.0f;
        }
        canvas.drawText(str, width - f, this.f19962d, this.f19959a);
        this.f19959a.setAlpha(100);
        this.f19959a.setTextSize(24.0f);
        this.f19959a.setColor(this.f19975q);
        this.f19960b.setColor(this.f19976r);
        canvas.drawPath(this.f19971m, this.f19960b);
        this.f19960b.setColor(this.f19976r);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f19968j = i / this.f19973o;
        Paint.FontMetricsInt fontMetricsInt = this.f19961c;
        int i5 = fontMetricsInt.top;
        this.f19962d = (((i2 - fontMetricsInt.bottom) + i5) / 2) - i5;
        this.f19971m.moveTo(i / 2, ((i2 / 2) + (i5 / 2)) - 18);
        this.f19971m.rLineTo(-8.0f, -8.0f);
        this.f19971m.rLineTo(16.0f, 0.0f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.f19969k = false;
                AbstractC5179a abstractC5179a = this.f19965g;
                if (abstractC5179a != null) {
                    abstractC5179a.mo8896a();
                }
            } else if (action == 2) {
                float x = motionEvent.getX() - this.f19966h;
                int i = this.f19972n;
                int i2 = this.f19979u;
                if ((i >= i2 && x < 0.0f) || (i <= (i2 = this.f19978t) && x > 0.0f)) {
                    this.f19972n = i2;
                } else if (x != 0.0f) {
                    m9230c(motionEvent, x);
                }
            }
            invalidate();
        } else {
            this.f19966h = motionEvent.getX();
            if (!this.f19969k) {
                this.f19969k = true;
                AbstractC5179a abstractC5179a2 = this.f19965g;
                if (abstractC5179a2 != null) {
                    abstractC5179a2.mo8895b();
                }
            }
        }
        return true;
    }

    public void setCenterTextColor(int i) {
        this.f19976r = i;
        postInvalidate();
    }

    public void setCurrentDegrees(int i) {
        if (i > this.f19979u || i < this.f19978t) {
            return;
        }
        this.f19972n = i;
        this.f19970l = (int) ((i * this.f19968j) / this.f19977s);
        invalidate();
    }

    public void setDragFactor(float f) {
        this.f19977s = f;
    }

    public void setPointColor(int i) {
        this.f19974p = i;
        this.f19967i.setColor(i);
        postInvalidate();
    }

    public void setScrollingListener(AbstractC5179a abstractC5179a) {
        this.f19965g = abstractC5179a;
    }

    public void setSuffix(String str) {
        this.f19980v = str;
    }

    public void setTextColor(int i) {
        this.f19975q = i;
        this.f19959a.setColor(i);
        postInvalidate();
    }
}
