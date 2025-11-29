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
import androidx.core.content.C0453b;
import p063c.p219j.p220a.C3087c;

/* loaded from: classes.dex */
public class DegreeSeekBar extends View {

    /* renamed from: a */
    private Paint f19773a;

    /* renamed from: b */
    private Paint f19774b;

    /* renamed from: c */
    private Paint.FontMetricsInt f19775c;

    /* renamed from: d */
    private int f19776d;

    /* renamed from: e */
    private float[] f19777e;

    /* renamed from: f */
    private final Rect f19778f;

    /* renamed from: g */
    private AbstractC5081a f19779g;

    /* renamed from: h */
    private float f19780h;

    /* renamed from: i */
    private Paint f19781i;

    /* renamed from: j */
    private float f19782j;

    /* renamed from: k */
    private boolean f19783k;

    /* renamed from: l */
    private int f19784l;

    /* renamed from: m */
    private Path f19785m;

    /* renamed from: n */
    private int f19786n;

    /* renamed from: o */
    private int f19787o;

    /* renamed from: p */
    private int f19788p;

    /* renamed from: q */
    private int f19789q;

    /* renamed from: r */
    private int f19790r;

    /* renamed from: s */
    private float f19791s;

    /* renamed from: t */
    private int f19792t;

    /* renamed from: u */
    private int f19793u;

    /* renamed from: v */
    private String f19794v;

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar$a */
    /* loaded from: classes.dex */
    public interface AbstractC5081a {
        /* renamed from: a */
        void mo18499a();

        /* renamed from: b */
        void mo18500b();

        /* renamed from: c */
        void mo18501c(int i);
    }

    public DegreeSeekBar(Context context) {
        this(context, null);
    }

    public DegreeSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DegreeSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19778f = new Rect();
        this.f19785m = new Path();
        this.f19786n = 0;
        this.f19787o = 51;
        this.f19791s = 2.1f;
        this.f19792t = -45;
        this.f19793u = 45;
        this.f19794v = "";
        m22785b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        r5.f19773a.setAlpha(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (java.lang.Math.abs(r6 - r5.f19786n) <= 7) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002a, code lost:
        if (java.lang.Math.abs(r6 - r5.f19786n) <= 7) goto L19;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m22784a(int i, Canvas canvas, boolean z) {
        if (!z) {
            this.f19773a.setAlpha(100);
        } else if (this.f19783k) {
            this.f19773a.setAlpha(Math.min(255, (Math.abs(i - this.f19786n) * 255) / 15));
        } else {
            this.f19773a.setAlpha(100);
        }
        if (i == 0) {
            if (Math.abs(this.f19786n) >= 15 && !this.f19783k) {
                this.f19773a.setAlpha(180);
            }
            canvas.drawText("0°", ((getWidth() / 2) - (this.f19777e[0] / 2.0f)) - ((this.f19786n / 2) * this.f19782j), (getHeight() / 2) - 10, this.f19773a);
            return;
        }
        float f = this.f19782j;
        canvas.drawText(i + this.f19794v, (((getWidth() / 2) + ((i * f) / 2.0f)) - ((this.f19777e[0] / 2.0f) * 3.0f)) - ((this.f19786n / 2) * f), (getHeight() / 2) - 10, this.f19773a);
    }

    /* renamed from: b */
    private void m22785b() {
        Context context = getContext();
        int i = C3087c.f12853c;
        this.f19788p = C0453b.m2466b(context, i);
        this.f19789q = C0453b.m2466b(getContext(), i);
        this.f19790r = C0453b.m2466b(getContext(), C3087c.f12852b);
        Paint paint = new Paint(1);
        this.f19781i = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f19781i.setColor(this.f19788p);
        this.f19781i.setStrokeWidth(2.0f);
        Paint paint2 = new Paint();
        this.f19773a = paint2;
        paint2.setColor(this.f19789q);
        this.f19773a.setStyle(Paint.Style.STROKE);
        this.f19773a.setAntiAlias(true);
        this.f19773a.setTextSize(24.0f);
        this.f19773a.setTextAlign(Paint.Align.LEFT);
        this.f19773a.setAlpha(100);
        this.f19775c = this.f19773a.getFontMetricsInt();
        float[] fArr = new float[1];
        this.f19777e = fArr;
        this.f19773a.getTextWidths("0", fArr);
        Paint paint3 = new Paint();
        this.f19774b = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.f19774b.setAlpha(255);
        this.f19774b.setAntiAlias(true);
    }

    /* renamed from: c */
    private void m22786c(MotionEvent motionEvent, float f) {
        this.f19784l = (int) (this.f19784l - f);
        postInvalidate();
        this.f19780h = motionEvent.getX();
        int i = (int) ((this.f19784l * this.f19791s) / this.f19782j);
        this.f19786n = i;
        AbstractC5081a abstractC5081a = this.f19779g;
        if (abstractC5081a != null) {
            abstractC5081a.mo18501c(i);
        }
    }

    /* renamed from: d */
    public void mo18484d(int i, int i2) {
        if (i > i2) {
            Log.e("DegreeSeekBar", "setDegreeRange: error, max must greater than min");
            return;
        }
        this.f19792t = i;
        this.f19793u = i2;
        int i3 = this.f19786n;
        if (i3 > i2 || i3 < i) {
            this.f19786n = (i + i2) / 2;
        }
        this.f19784l = (int) ((this.f19786n * this.f19782j) / this.f19791s);
        invalidate();
    }

    public int getCenterTextColor() {
        return this.f19790r;
    }

    public float getDragFactor() {
        return this.f19791s;
    }

    public int getPointColor() {
        return this.f19788p;
    }

    public int getTextColor() {
        return this.f19789q;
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
        canvas.getClipBounds(this.f19778f);
        int i = (this.f19787o / 2) + ((0 - this.f19786n) / 2);
        this.f19781i.setColor(this.f19788p);
        int i2 = 0;
        while (true) {
            int i3 = 255;
            if (i2 >= this.f19787o) {
                break;
            }
            if (i2 <= i - (Math.abs(this.f19792t) / 2) || i2 >= (Math.abs(this.f19793u) / 2) + i || !this.f19783k) {
                this.f19781i.setAlpha(100);
            } else {
                this.f19781i.setAlpha(255);
            }
            int i4 = this.f19787o;
            if (i2 > (i4 / 2) - 8 && i2 < (i4 / 2) + 8 && i2 > i - (Math.abs(this.f19792t) / 2) && i2 < (Math.abs(this.f19793u) / 2) + i) {
                if (this.f19783k) {
                    paint2 = this.f19781i;
                    abs = Math.abs((this.f19787o / 2) - i2) * 255;
                } else {
                    paint2 = this.f19781i;
                    abs = Math.abs((this.f19787o / 2) - i2) * 100;
                }
                paint2.setAlpha(abs / 8);
            }
            canvas.drawPoint(this.f19778f.centerX() + ((i2 - (this.f19787o / 2)) * this.f19782j), this.f19778f.centerY(), this.f19781i);
            if (this.f19786n != 0 && i2 == i) {
                if (this.f19783k) {
                    paint = this.f19773a;
                } else {
                    paint = this.f19773a;
                    i3 = 192;
                }
                paint.setAlpha(i3);
                this.f19781i.setStrokeWidth(4.0f);
                canvas.drawPoint(this.f19778f.centerX() + ((i2 - (this.f19787o / 2)) * this.f19782j), this.f19778f.centerY(), this.f19781i);
                this.f19781i.setStrokeWidth(2.0f);
                this.f19773a.setAlpha(100);
            }
            i2++;
        }
        for (int i5 = -180; i5 <= 180; i5 += 15) {
            if (i5 < this.f19792t || i5 > this.f19793u) {
                m22784a(i5, canvas, false);
            } else {
                m22784a(i5, canvas, true);
            }
        }
        this.f19773a.setTextSize(28.0f);
        this.f19773a.setAlpha(255);
        this.f19773a.setColor(this.f19790r);
        int i6 = this.f19786n;
        if (i6 >= 10) {
            str = this.f19786n + this.f19794v;
            width = getWidth() / 2;
            f = this.f19777e[0];
        } else if (i6 <= -10) {
            str = this.f19786n + this.f19794v;
            width = getWidth() / 2;
            f = (this.f19777e[0] / 2.0f) * 3.0f;
        } else if (i6 < 0) {
            str = this.f19786n + this.f19794v;
            width = getWidth() / 2;
            f = this.f19777e[0];
        } else {
            str = this.f19786n + this.f19794v;
            width = getWidth() / 2;
            f = this.f19777e[0] / 2.0f;
        }
        canvas.drawText(str, width - f, this.f19776d, this.f19773a);
        this.f19773a.setAlpha(100);
        this.f19773a.setTextSize(24.0f);
        this.f19773a.setColor(this.f19789q);
        this.f19774b.setColor(this.f19790r);
        canvas.drawPath(this.f19785m, this.f19774b);
        this.f19774b.setColor(this.f19790r);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f19782j = i / this.f19787o;
        Paint.FontMetricsInt fontMetricsInt = this.f19775c;
        int i5 = fontMetricsInt.top;
        this.f19776d = (((i2 - fontMetricsInt.bottom) + i5) / 2) - i5;
        this.f19785m.moveTo(i / 2, ((i2 / 2) + (i5 / 2)) - 18);
        this.f19785m.rLineTo(-8.0f, -8.0f);
        this.f19785m.rLineTo(16.0f, 0.0f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.f19783k = false;
                AbstractC5081a abstractC5081a = this.f19779g;
                if (abstractC5081a != null) {
                    abstractC5081a.mo18499a();
                }
            } else if (action == 2) {
                float x = motionEvent.getX() - this.f19780h;
                int i = this.f19786n;
                int i2 = this.f19793u;
                if ((i >= i2 && x < 0.0f) || (i <= (i2 = this.f19792t) && x > 0.0f)) {
                    this.f19786n = i2;
                } else if (x != 0.0f) {
                    m22786c(motionEvent, x);
                }
            }
            invalidate();
        } else {
            this.f19780h = motionEvent.getX();
            if (!this.f19783k) {
                this.f19783k = true;
                AbstractC5081a abstractC5081a2 = this.f19779g;
                if (abstractC5081a2 != null) {
                    abstractC5081a2.mo18500b();
                }
            }
        }
        return true;
    }

    public void setCenterTextColor(int i) {
        this.f19790r = i;
        postInvalidate();
    }

    public void setCurrentDegrees(int i) {
        if (i > this.f19793u || i < this.f19792t) {
            return;
        }
        this.f19786n = i;
        this.f19784l = (int) ((i * this.f19782j) / this.f19791s);
        invalidate();
    }

    public void setDragFactor(float f) {
        this.f19791s = f;
    }

    public void setPointColor(int i) {
        this.f19788p = i;
        this.f19781i.setColor(i);
        postInvalidate();
    }

    public void setScrollingListener(AbstractC5081a abstractC5081a) {
        this.f19779g = abstractC5081a;
    }

    public void setSuffix(String str) {
        this.f19794v = str;
    }

    public void setTextColor(int i) {
        this.f19789q = i;
        this.f19773a.setColor(i);
        postInvalidate();
    }
}
