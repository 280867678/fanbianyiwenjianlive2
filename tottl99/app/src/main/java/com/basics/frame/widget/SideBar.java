package com.basics.frame.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import p006b.p028g.p038l.C1119j;
import p063c.p089d.p090a.C1417b;
import p063c.p089d.p090a.p093l.C1453p;

/* loaded from: classes.dex */
public class SideBar extends View {

    /* renamed from: a */
    private static final String f13610a = SideBar.class.getSimpleName();

    /* renamed from: b */
    private AbstractC3315a f13611b;

    /* renamed from: c */
    private String[] f13612c;

    /* renamed from: d */
    private Paint f13613d;

    /* renamed from: e */
    private int f13614e;

    /* renamed from: f */
    private int f13615f;

    /* renamed from: g */
    private int f13616g;

    /* renamed from: h */
    private final float f13617h;

    /* renamed from: i */
    private float f13618i;

    /* renamed from: j */
    private float f13619j;

    /* renamed from: k */
    private float f13620k;

    /* renamed from: l */
    private float f13621l;

    /* renamed from: m */
    private float f13622m;

    /* renamed from: n */
    private int f13623n;

    /* renamed from: o */
    private float f13624o;

    /* renamed from: p */
    private boolean f13625p;

    /* renamed from: q */
    private boolean f13626q;

    /* renamed from: r */
    private int f13627r;

    /* renamed from: s */
    private RectF f13628s;

    /* renamed from: com.basics.frame.widget.SideBar$a */
    /* loaded from: classes.dex */
    public interface AbstractC3315a {
        /* renamed from: a */
        void mo12546a(String str);
    }

    public SideBar(Context context) {
        this(context, null);
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13612c = null;
        this.f13615f = C1417b.f6617a;
        this.f13616g = -1;
        this.f13627r = -1;
        this.f13628s = new RectF();
        this.f13613d = new Paint();
        this.f13614e = Color.parseColor("#d3a58f");
        this.f13613d.setAntiAlias(true);
        this.f13613d.setTextAlign(Paint.Align.CENTER);
        this.f13613d.setColor(this.f13614e);
        this.f13612c = context.getResources().getStringArray(this.f13615f);
        this.f13623n = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f13617h = getContext().getResources().getDisplayMetrics().density;
        setPadding(0, m15242a(20), 0, m15242a(20));
    }

    /* renamed from: a */
    private int m15242a(int i) {
        return (int) ((i * this.f13617h) + 0.5f);
    }

    /* renamed from: b */
    private float m15243b(MotionEvent motionEvent, int i) {
        int m6206a = C1119j.m6206a(motionEvent, i);
        if (m6206a < 0) {
            return -1.0f;
        }
        return C1119j.m6210e(motionEvent, m6206a);
    }

    /* renamed from: c */
    private void m15244c(MotionEvent motionEvent) {
        int m6207b = C1119j.m6207b(motionEvent);
        if (C1119j.m6209d(motionEvent, m6207b) == this.f13627r) {
            this.f13627r = C1119j.m6209d(motionEvent, m6207b == 0 ? 1 : 0);
        }
    }

    private int getLettersSize() {
        return this.f13612c.length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
        if (r8 <= 1.0f) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
        r11 = 50.0f * r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
        if (r4 < r16.f13618i) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
        r6 = r6 * 100.0f;
        r15 = r8;
        r8 = r5 * r11;
        r5 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
        r8 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
        if (r16.f13625p == false) goto L31;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.onDraw(canvas);
        int i2 = 0;
        while (true) {
            int i3 = -1;
            float f3 = 0.0f;
            if (i2 >= getLettersSize()) {
                break;
            }
            int i4 = i2 + 1;
            float paddingTop = (this.f13621l * i4) + getPaddingTop();
            if (this.f13616g != i2 || i2 == 0 || i2 == getLettersSize() - 1) {
                float abs = Math.abs(((this.f13618i - paddingTop) / this.f13620k) * 7.0f);
                float max = Math.max(1.0f, 2.2f - abs);
                if (this.f13626q && max != 1.0f) {
                    max -= this.f13622m;
                }
            } else {
                f2 = 2.16f;
                f = 0.0f;
            }
            canvas.save();
            canvas.scale(f2, f2, (this.f13619j * 1.2f) + f3, f + paddingTop);
            if (f2 == 1.0f) {
                this.f13613d.setAlpha(255);
                this.f13613d.setTypeface(Typeface.DEFAULT);
                i = i4;
            } else {
                i = i4;
                this.f13613d.setAlpha(this.f13616g == i2 ? 255 : (int) ((1.0d - Math.min(0.9d, f2 - 1.0f)) * 255.0d));
                this.f13613d.setTypeface(Typeface.DEFAULT_BOLD);
            }
            canvas.drawText(this.f13612c[i2], this.f13619j, paddingTop, this.f13613d);
            canvas.restore();
            i2 = i;
        }
        if (this.f13616g == -1 && this.f13626q) {
            float f4 = this.f13622m;
            if (f4 <= 0.6f) {
                this.f13622m = f4 + 0.6f;
                postInvalidateDelayed(25L);
                return;
            }
        }
        this.f13622m = 0.0f;
        this.f13626q = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        this.f13619j = i - m15242a(16);
        this.f13620k = (i2 - getPaddingTop()) - getPaddingBottom();
        float lettersSize = getLettersSize();
        this.f13621l = this.f13620k / lettersSize;
        this.f13613d.setTextSize((int) ((f * 0.7f) / lettersSize));
        this.f13628s.set(i - m15242a(32), 0.0f, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int m6208c = C1119j.m6208c(motionEvent);
        if (m6208c != 0) {
            if (m6208c != 1) {
                if (m6208c == 2) {
                    int i = this.f13627r;
                    if (i == -1) {
                        return false;
                    }
                    float m15243b = m15243b(motionEvent, i);
                    if (m15243b == -1.0f) {
                        return false;
                    }
                    if (Math.abs(m15243b - this.f13624o) > this.f13623n && !this.f13625p) {
                        this.f13625p = true;
                    }
                    if (this.f13625p) {
                        this.f13618i = m15243b;
                        float paddingTop = ((m15243b - getPaddingTop()) - (this.f13621l / 1.64f)) / this.f13620k;
                        String[] strArr = this.f13612c;
                        int length = (int) (paddingTop * strArr.length);
                        if (this.f13616g != length && length >= 0 && length < strArr.length) {
                            this.f13616g = length;
                            String str = f13610a;
                            C1453p.m7404b(str, "mChoose " + this.f13616g + " mLetterHeight " + this.f13621l);
                            this.f13611b.mo12546a(this.f13612c[length]);
                        }
                        invalidate();
                    }
                } else if (m6208c != 3) {
                    if (m6208c == 6) {
                        m15244c(motionEvent);
                    }
                }
            }
            AbstractC3315a abstractC3315a = this.f13611b;
            if (abstractC3315a != null) {
                if (this.f13625p) {
                    abstractC3315a.mo12546a(this.f13612c[this.f13616g]);
                } else {
                    float y = (motionEvent.getY() - getPaddingTop()) / this.f13620k;
                    String[] strArr2 = this.f13612c;
                    int length2 = (int) (y * strArr2.length);
                    if (length2 >= 0 && length2 < strArr2.length) {
                        this.f13611b.mo12546a(strArr2[length2]);
                    }
                }
            }
            this.f13626q = this.f13625p;
            this.f13625p = false;
            this.f13627r = -1;
            this.f13616g = -1;
            this.f13622m = 0.0f;
            invalidate();
            return false;
        }
        int m6209d = C1119j.m6209d(motionEvent, 0);
        this.f13627r = m6209d;
        this.f13625p = false;
        float m15243b2 = m15243b(motionEvent, m6209d);
        if (m15243b2 == -1.0f || !this.f13628s.contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        this.f13624o = m15243b2;
        return true;
    }

    /* renamed from: setOnTouchingLetterChangedListener */
    public void m32991xa874779e(AbstractC3315a abstractC3315a) {
        this.f13611b = abstractC3315a;
    }
}
