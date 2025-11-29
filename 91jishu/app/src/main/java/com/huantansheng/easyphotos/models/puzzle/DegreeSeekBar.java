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
import p063c.p219j.p220a.C3105c;

/* loaded from: classes.dex */
public class DegreeSeekBar extends View {

    /* renamed from: a */
    private Paint f19786a;

    /* renamed from: b */
    private Paint f19787b;

    /* renamed from: c */
    private Paint.FontMetricsInt f19788c;

    /* renamed from: d */
    private int f19789d;

    /* renamed from: e */
    private float[] f19790e;

    /* renamed from: f */
    private final Rect f19791f;

    /* renamed from: g */
    private AbstractC5106a f19792g;

    /* renamed from: h */
    private float f19793h;

    /* renamed from: i */
    private Paint f19794i;

    /* renamed from: j */
    private float f19795j;

    /* renamed from: k */
    private boolean f19796k;

    /* renamed from: l */
    private int f19797l;

    /* renamed from: m */
    private Path f19798m;

    /* renamed from: n */
    private int f19799n;

    /* renamed from: o */
    private int f19800o;

    /* renamed from: p */
    private int f19801p;

    /* renamed from: q */
    private int f19802q;

    /* renamed from: r */
    private int f19803r;

    /* renamed from: s */
    private float f19804s;

    /* renamed from: t */
    private int f19805t;

    /* renamed from: u */
    private int f19806u;

    /* renamed from: v */
    private String f19807v;

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar$a */
    /* loaded from: classes.dex */
    public interface AbstractC5106a {
        /* renamed from: a */
        void mo7986a();

        /* renamed from: b */
        void mo7985b();

        /* renamed from: c */
        void mo7984c(int i);
    }

    public DegreeSeekBar(Context context) {
        this(context, null);
    }

    public DegreeSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DegreeSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19791f = new Rect();
        this.f19798m = new Path();
        this.f19799n = 0;
        this.f19800o = 51;
        this.f19804s = 2.1f;
        this.f19805t = -45;
        this.f19806u = 45;
        this.f19807v = "";
        m8321b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        r5.f19786a.setAlpha(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (java.lang.Math.abs(r6 - r5.f19799n) <= 7) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002a, code lost:
        if (java.lang.Math.abs(r6 - r5.f19799n) <= 7) goto L19;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m8322a(int i, Canvas canvas, boolean z) {
        if (!z) {
            this.f19786a.setAlpha(100);
        } else if (this.f19796k) {
            this.f19786a.setAlpha(Math.min(255, (Math.abs(i - this.f19799n) * 255) / 15));
        } else {
            this.f19786a.setAlpha(100);
        }
        if (i == 0) {
            if (Math.abs(this.f19799n) >= 15 && !this.f19796k) {
                this.f19786a.setAlpha(180);
            }
            canvas.drawText("0°", ((getWidth() / 2) - (this.f19790e[0] / 2.0f)) - ((this.f19799n / 2) * this.f19795j), (getHeight() / 2) - 10, this.f19786a);
            return;
        }
        float f = this.f19795j;
        canvas.drawText(i + this.f19807v, (((getWidth() / 2) + ((i * f) / 2.0f)) - ((this.f19790e[0] / 2.0f) * 3.0f)) - ((this.f19799n / 2) * f), (getHeight() / 2) - 10, this.f19786a);
    }

    /* renamed from: b */
    private void m8321b() {
        Context context = getContext();
        int i = C3105c.f12859c;
        this.f19801p = C0464b.m24647b(context, i);
        this.f19802q = C0464b.m24647b(getContext(), i);
        this.f19803r = C0464b.m24647b(getContext(), C3105c.f12858b);
        Paint paint = new Paint(1);
        this.f19794i = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f19794i.setColor(this.f19801p);
        this.f19794i.setStrokeWidth(2.0f);
        Paint paint2 = new Paint();
        this.f19786a = paint2;
        paint2.setColor(this.f19802q);
        this.f19786a.setStyle(Paint.Style.STROKE);
        this.f19786a.setAntiAlias(true);
        this.f19786a.setTextSize(24.0f);
        this.f19786a.setTextAlign(Paint.Align.LEFT);
        this.f19786a.setAlpha(100);
        this.f19788c = this.f19786a.getFontMetricsInt();
        float[] fArr = new float[1];
        this.f19790e = fArr;
        this.f19786a.getTextWidths("0", fArr);
        Paint paint3 = new Paint();
        this.f19787b = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.f19787b.setAlpha(255);
        this.f19787b.setAntiAlias(true);
    }

    /* renamed from: c */
    private void m8320c(MotionEvent motionEvent, float f) {
        this.f19797l = (int) (this.f19797l - f);
        postInvalidate();
        this.f19793h = motionEvent.getX();
        int i = (int) ((this.f19797l * this.f19804s) / this.f19795j);
        this.f19799n = i;
        AbstractC5106a abstractC5106a = this.f19792g;
        if (abstractC5106a != null) {
            abstractC5106a.mo7984c(i);
        }
    }

    /* renamed from: d */
    public void m8319d(int i, int i2) {
        if (i > i2) {
            Log.e("DegreeSeekBar", "setDegreeRange: error, max must greater than min");
            return;
        }
        this.f19805t = i;
        this.f19806u = i2;
        int i3 = this.f19799n;
        if (i3 > i2 || i3 < i) {
            this.f19799n = (i + i2) / 2;
        }
        this.f19797l = (int) ((this.f19799n * this.f19795j) / this.f19804s);
        invalidate();
    }

    public int getCenterTextColor() {
        return this.f19803r;
    }

    public float getDragFactor() {
        return this.f19804s;
    }

    public int getPointColor() {
        return this.f19801p;
    }

    public int getTextColor() {
        return this.f19802q;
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
        canvas.getClipBounds(this.f19791f);
        int i = (this.f19800o / 2) + ((0 - this.f19799n) / 2);
        this.f19794i.setColor(this.f19801p);
        int i2 = 0;
        while (true) {
            int i3 = 255;
            if (i2 >= this.f19800o) {
                break;
            }
            if (i2 <= i - (Math.abs(this.f19805t) / 2) || i2 >= (Math.abs(this.f19806u) / 2) + i || !this.f19796k) {
                this.f19794i.setAlpha(100);
            } else {
                this.f19794i.setAlpha(255);
            }
            int i4 = this.f19800o;
            if (i2 > (i4 / 2) - 8 && i2 < (i4 / 2) + 8 && i2 > i - (Math.abs(this.f19805t) / 2) && i2 < (Math.abs(this.f19806u) / 2) + i) {
                if (this.f19796k) {
                    paint2 = this.f19794i;
                    abs = Math.abs((this.f19800o / 2) - i2) * 255;
                } else {
                    paint2 = this.f19794i;
                    abs = Math.abs((this.f19800o / 2) - i2) * 100;
                }
                paint2.setAlpha(abs / 8);
            }
            canvas.drawPoint(this.f19791f.centerX() + ((i2 - (this.f19800o / 2)) * this.f19795j), this.f19791f.centerY(), this.f19794i);
            if (this.f19799n != 0 && i2 == i) {
                if (this.f19796k) {
                    paint = this.f19786a;
                } else {
                    paint = this.f19786a;
                    i3 = 192;
                }
                paint.setAlpha(i3);
                this.f19794i.setStrokeWidth(4.0f);
                canvas.drawPoint(this.f19791f.centerX() + ((i2 - (this.f19800o / 2)) * this.f19795j), this.f19791f.centerY(), this.f19794i);
                this.f19794i.setStrokeWidth(2.0f);
                this.f19786a.setAlpha(100);
            }
            i2++;
        }
        for (int i5 = -180; i5 <= 180; i5 += 15) {
            if (i5 < this.f19805t || i5 > this.f19806u) {
                m8322a(i5, canvas, false);
            } else {
                m8322a(i5, canvas, true);
            }
        }
        this.f19786a.setTextSize(28.0f);
        this.f19786a.setAlpha(255);
        this.f19786a.setColor(this.f19803r);
        int i6 = this.f19799n;
        if (i6 >= 10) {
            str = this.f19799n + this.f19807v;
            width = getWidth() / 2;
            f = this.f19790e[0];
        } else if (i6 <= -10) {
            str = this.f19799n + this.f19807v;
            width = getWidth() / 2;
            f = (this.f19790e[0] / 2.0f) * 3.0f;
        } else if (i6 < 0) {
            str = this.f19799n + this.f19807v;
            width = getWidth() / 2;
            f = this.f19790e[0];
        } else {
            str = this.f19799n + this.f19807v;
            width = getWidth() / 2;
            f = this.f19790e[0] / 2.0f;
        }
        canvas.drawText(str, width - f, this.f19789d, this.f19786a);
        this.f19786a.setAlpha(100);
        this.f19786a.setTextSize(24.0f);
        this.f19786a.setColor(this.f19802q);
        this.f19787b.setColor(this.f19803r);
        canvas.drawPath(this.f19798m, this.f19787b);
        this.f19787b.setColor(this.f19803r);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f19795j = i / this.f19800o;
        Paint.FontMetricsInt fontMetricsInt = this.f19788c;
        int i5 = fontMetricsInt.top;
        this.f19789d = (((i2 - fontMetricsInt.bottom) + i5) / 2) - i5;
        this.f19798m.moveTo(i / 2, ((i2 / 2) + (i5 / 2)) - 18);
        this.f19798m.rLineTo(-8.0f, -8.0f);
        this.f19798m.rLineTo(16.0f, 0.0f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.f19796k = false;
                AbstractC5106a abstractC5106a = this.f19792g;
                if (abstractC5106a != null) {
                    abstractC5106a.mo7986a();
                }
            } else if (action == 2) {
                float x = motionEvent.getX() - this.f19793h;
                int i = this.f19799n;
                int i2 = this.f19806u;
                if ((i >= i2 && x < 0.0f) || (i <= (i2 = this.f19805t) && x > 0.0f)) {
                    this.f19799n = i2;
                } else if (x != 0.0f) {
                    m8320c(motionEvent, x);
                }
            }
            invalidate();
        } else {
            this.f19793h = motionEvent.getX();
            if (!this.f19796k) {
                this.f19796k = true;
                AbstractC5106a abstractC5106a2 = this.f19792g;
                if (abstractC5106a2 != null) {
                    abstractC5106a2.mo7985b();
                }
            }
        }
        return true;
    }

    public void setCenterTextColor(int i) {
        this.f19803r = i;
        postInvalidate();
    }

    public void setCurrentDegrees(int i) {
        if (i > this.f19806u || i < this.f19805t) {
            return;
        }
        this.f19799n = i;
        this.f19797l = (int) ((i * this.f19795j) / this.f19804s);
        invalidate();
    }

    public void setDragFactor(float f) {
        this.f19804s = f;
    }

    public void setPointColor(int i) {
        this.f19801p = i;
        this.f19794i.setColor(i);
        postInvalidate();
    }

    public void setScrollingListener(AbstractC5106a abstractC5106a) {
        this.f19792g = abstractC5106a;
    }

    public void setSuffix(String str) {
        this.f19807v = str;
    }

    public void setTextColor(int i) {
        this.f19802q = i;
        this.f19786a.setColor(i);
        postInvalidate();
    }
}
