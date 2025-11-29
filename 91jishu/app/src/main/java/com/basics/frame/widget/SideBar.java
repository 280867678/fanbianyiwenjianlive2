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
import p006b.p028g.p038l.C1137j;
import p063c.p089d.p090a.C1435b;
import p063c.p089d.p090a.p093l.C1471p;

/* loaded from: classes.dex */
public class SideBar extends View {

    /* renamed from: a */
    private static final String f13616a = SideBar.class.getSimpleName();

    /* renamed from: b */
    private AbstractC3333a f13617b;

    /* renamed from: c */
    private String[] f13618c;

    /* renamed from: d */
    private Paint f13619d;

    /* renamed from: e */
    private int f13620e;

    /* renamed from: f */
    private int f13621f;

    /* renamed from: g */
    private int f13622g;

    /* renamed from: h */
    private final float f13623h;

    /* renamed from: i */
    private float f13624i;

    /* renamed from: j */
    private float f13625j;

    /* renamed from: k */
    private float f13626k;

    /* renamed from: l */
    private float f13627l;

    /* renamed from: m */
    private float f13628m;

    /* renamed from: n */
    private int f13629n;

    /* renamed from: o */
    private float f13630o;

    /* renamed from: p */
    private boolean f13631p;

    /* renamed from: q */
    private boolean f13632q;

    /* renamed from: r */
    private int f13633r;

    /* renamed from: s */
    private RectF f13634s;

    /* renamed from: com.basics.frame.widget.SideBar$a */
    /* loaded from: classes.dex */
    public interface AbstractC3333a {
        /* renamed from: a */
        void m14562a(String str);
    }

    public SideBar(Context context) {
        this(context, null);
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13618c = null;
        this.f13621f = C1435b.f6623a;
        this.f13622g = -1;
        this.f13633r = -1;
        this.f13634s = new RectF();
        this.f13619d = new Paint();
        this.f13620e = Color.parseColor("#d3a58f");
        this.f13619d.setAntiAlias(true);
        this.f13619d.setTextAlign(Paint.Align.CENTER);
        this.f13619d.setColor(this.f13620e);
        this.f13618c = context.getResources().getStringArray(this.f13621f);
        this.f13629n = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f13623h = getContext().getResources().getDisplayMetrics().density;
        setPadding(0, m14566a(20), 0, m14566a(20));
    }

    /* renamed from: a */
    private int m14566a(int i) {
        return (int) ((i * this.f13623h) + 0.5f);
    }

    /* renamed from: b */
    private float m14565b(MotionEvent motionEvent, int i) {
        int m21641a = C1137j.m21641a(motionEvent, i);
        if (m21641a < 0) {
            return -1.0f;
        }
        return C1137j.m21637e(motionEvent, m21641a);
    }

    /* renamed from: c */
    private void m14564c(MotionEvent motionEvent) {
        int m21640b = C1137j.m21640b(motionEvent);
        if (C1137j.m21638d(motionEvent, m21640b) == this.f13633r) {
            this.f13633r = C1137j.m21638d(motionEvent, m21640b == 0 ? 1 : 0);
        }
    }

    private int getLettersSize() {
        return this.f13618c.length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
        if (r8 <= 1.0f) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
        r11 = 50.0f * r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
        if (r4 < r16.f13624i) goto L29;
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
        if (r16.f13631p == false) goto L31;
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
            float paddingTop = (this.f13627l * i4) + getPaddingTop();
            if (this.f13622g != i2 || i2 == 0 || i2 == getLettersSize() - 1) {
                float abs = Math.abs(((this.f13624i - paddingTop) / this.f13626k) * 7.0f);
                float max = Math.max(1.0f, 2.2f - abs);
                if (this.f13632q && max != 1.0f) {
                    max -= this.f13628m;
                }
            } else {
                f2 = 2.16f;
                f = 0.0f;
            }
            canvas.save();
            canvas.scale(f2, f2, (this.f13625j * 1.2f) + f3, f + paddingTop);
            if (f2 == 1.0f) {
                this.f13619d.setAlpha(255);
                this.f13619d.setTypeface(Typeface.DEFAULT);
                i = i4;
            } else {
                i = i4;
                this.f13619d.setAlpha(this.f13622g == i2 ? 255 : (int) ((1.0d - Math.min(0.9d, f2 - 1.0f)) * 255.0d));
                this.f13619d.setTypeface(Typeface.DEFAULT_BOLD);
            }
            canvas.drawText(this.f13618c[i2], this.f13625j, paddingTop, this.f13619d);
            canvas.restore();
            i2 = i;
        }
        if (this.f13622g == -1 && this.f13632q) {
            float f4 = this.f13628m;
            if (f4 <= 0.6f) {
                this.f13628m = f4 + 0.6f;
                postInvalidateDelayed(25L);
                return;
            }
        }
        this.f13628m = 0.0f;
        this.f13632q = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        this.f13625j = i - m14566a(16);
        this.f13626k = (i2 - getPaddingTop()) - getPaddingBottom();
        float lettersSize = getLettersSize();
        this.f13627l = this.f13626k / lettersSize;
        this.f13619d.setTextSize((int) ((f * 0.7f) / lettersSize));
        this.f13634s.set(i - m14566a(32), 0.0f, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int m21639c = C1137j.m21639c(motionEvent);
        if (m21639c != 0) {
            if (m21639c != 1) {
                if (m21639c == 2) {
                    int i = this.f13633r;
                    if (i == -1) {
                        return false;
                    }
                    float m14565b = m14565b(motionEvent, i);
                    if (m14565b == -1.0f) {
                        return false;
                    }
                    if (Math.abs(m14565b - this.f13630o) > this.f13629n && !this.f13631p) {
                        this.f13631p = true;
                    }
                    if (this.f13631p) {
                        this.f13624i = m14565b;
                        float paddingTop = ((m14565b - getPaddingTop()) - (this.f13627l / 1.64f)) / this.f13626k;
                        String[] strArr = this.f13618c;
                        int length = (int) (paddingTop * strArr.length);
                        if (this.f13622g != length && length >= 0 && length < strArr.length) {
                            this.f13622g = length;
                            String str = f13616a;
                            C1471p.m20641b(str, "mChoose " + this.f13622g + " mLetterHeight " + this.f13627l);
                            this.f13617b.m14562a(this.f13618c[length]);
                        }
                        invalidate();
                    }
                } else if (m21639c != 3) {
                    if (m21639c == 6) {
                        m14564c(motionEvent);
                    }
                }
            }
            AbstractC3333a abstractC3333a = this.f13617b;
            if (abstractC3333a != null) {
                if (this.f13631p) {
                    abstractC3333a.m14562a(this.f13618c[this.f13622g]);
                } else {
                    float y = (motionEvent.getY() - getPaddingTop()) / this.f13626k;
                    String[] strArr2 = this.f13618c;
                    int length2 = (int) (y * strArr2.length);
                    if (length2 >= 0 && length2 < strArr2.length) {
                        this.f13617b.m14562a(strArr2[length2]);
                    }
                }
            }
            this.f13632q = this.f13631p;
            this.f13631p = false;
            this.f13633r = -1;
            this.f13622g = -1;
            this.f13628m = 0.0f;
            invalidate();
            return false;
        }
        int m21638d = C1137j.m21638d(motionEvent, 0);
        this.f13633r = m21638d;
        this.f13631p = false;
        float m14565b2 = m14565b(motionEvent, m21638d);
        if (m14565b2 == -1.0f || !this.f13634s.contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        this.f13630o = m14565b2;
        return true;
    }

    /* renamed from: setOnTouchingLetterChangedListener */
    public void m14563xa874779e(AbstractC3333a abstractC3333a) {
        this.f13617b = abstractC3333a;
    }
}
