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
import p006b.p028g.p038l.C1145j;
import p063c.p089d.p090a.C1444b;
import p063c.p089d.p090a.p093l.C1487q;

/* loaded from: classes.dex */
public class SideBar extends View {

    /* renamed from: a */
    private static final String f13778a = SideBar.class.getSimpleName();

    /* renamed from: b */
    private AbstractC3401a f13779b;

    /* renamed from: c */
    private String[] f13780c;

    /* renamed from: d */
    private Paint f13781d;

    /* renamed from: e */
    private int f13782e;

    /* renamed from: f */
    private int f13783f;

    /* renamed from: g */
    private int f13784g;

    /* renamed from: h */
    private final float f13785h;

    /* renamed from: i */
    private float f13786i;

    /* renamed from: j */
    private float f13787j;

    /* renamed from: k */
    private float f13788k;

    /* renamed from: l */
    private float f13789l;

    /* renamed from: m */
    private float f13790m;

    /* renamed from: n */
    private int f13791n;

    /* renamed from: o */
    private float f13792o;

    /* renamed from: p */
    private boolean f13793p;

    /* renamed from: q */
    private boolean f13794q;

    /* renamed from: r */
    private int f13795r;

    /* renamed from: s */
    private RectF f13796s;

    /* renamed from: com.basics.frame.widget.SideBar$a */
    /* loaded from: classes.dex */
    public interface AbstractC3401a {
        /* renamed from: a */
        void m15486a(String str);
    }

    public SideBar(Context context) {
        this(context, null);
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13780c = null;
        this.f13783f = C1444b.f6610a;
        this.f13784g = -1;
        this.f13795r = -1;
        this.f13796s = new RectF();
        this.f13781d = new Paint();
        this.f13782e = Color.parseColor("#d3a58f");
        this.f13781d.setAntiAlias(true);
        this.f13781d.setTextAlign(Paint.Align.CENTER);
        this.f13781d.setColor(this.f13782e);
        this.f13780c = context.getResources().getStringArray(this.f13783f);
        this.f13791n = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f13785h = getContext().getResources().getDisplayMetrics().density;
        setPadding(0, m15490a(20), 0, m15490a(20));
    }

    /* renamed from: a */
    private int m15490a(int i) {
        return (int) ((i * this.f13785h) + 0.5f);
    }

    /* renamed from: b */
    private float m15489b(MotionEvent motionEvent, int i) {
        int m22686a = C1145j.m22686a(motionEvent, i);
        if (m22686a < 0) {
            return -1.0f;
        }
        return C1145j.m22682e(motionEvent, m22686a);
    }

    /* renamed from: c */
    private void m15488c(MotionEvent motionEvent) {
        int m22685b = C1145j.m22685b(motionEvent);
        if (C1145j.m22683d(motionEvent, m22685b) == this.f13795r) {
            this.f13795r = C1145j.m22683d(motionEvent, m22685b == 0 ? 1 : 0);
        }
    }

    private int getLettersSize() {
        return this.f13780c.length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
        if (r8 <= 1.0f) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
        r11 = 50.0f * r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
        if (r4 < r16.f13786i) goto L29;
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
        if (r16.f13793p == false) goto L31;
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
            float paddingTop = (this.f13789l * i4) + getPaddingTop();
            if (this.f13784g != i2 || i2 == 0 || i2 == getLettersSize() - 1) {
                float abs = Math.abs(((this.f13786i - paddingTop) / this.f13788k) * 7.0f);
                float max = Math.max(1.0f, 2.2f - abs);
                if (this.f13794q && max != 1.0f) {
                    max -= this.f13790m;
                }
            } else {
                f2 = 2.16f;
                f = 0.0f;
            }
            canvas.save();
            canvas.scale(f2, f2, (this.f13787j * 1.2f) + f3, f + paddingTop);
            if (f2 == 1.0f) {
                this.f13781d.setAlpha(255);
                this.f13781d.setTypeface(Typeface.DEFAULT);
                i = i4;
            } else {
                i = i4;
                this.f13781d.setAlpha(this.f13784g == i2 ? 255 : (int) ((1.0d - Math.min(0.9d, f2 - 1.0f)) * 255.0d));
                this.f13781d.setTypeface(Typeface.DEFAULT_BOLD);
            }
            canvas.drawText(this.f13780c[i2], this.f13787j, paddingTop, this.f13781d);
            canvas.restore();
            i2 = i;
        }
        if (this.f13784g == -1 && this.f13794q) {
            float f4 = this.f13790m;
            if (f4 <= 0.6f) {
                this.f13790m = f4 + 0.6f;
                postInvalidateDelayed(25L);
                return;
            }
        }
        this.f13790m = 0.0f;
        this.f13794q = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        this.f13787j = i - m15490a(16);
        this.f13788k = (i2 - getPaddingTop()) - getPaddingBottom();
        float lettersSize = getLettersSize();
        this.f13789l = this.f13788k / lettersSize;
        this.f13781d.setTextSize((int) ((f * 0.7f) / lettersSize));
        this.f13796s.set(i - m15490a(32), 0.0f, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int m22684c = C1145j.m22684c(motionEvent);
        if (m22684c != 0) {
            if (m22684c != 1) {
                if (m22684c == 2) {
                    int i = this.f13795r;
                    if (i == -1) {
                        return false;
                    }
                    float m15489b = m15489b(motionEvent, i);
                    if (m15489b == -1.0f) {
                        return false;
                    }
                    if (Math.abs(m15489b - this.f13792o) > this.f13791n && !this.f13793p) {
                        this.f13793p = true;
                    }
                    if (this.f13793p) {
                        this.f13786i = m15489b;
                        float paddingTop = ((m15489b - getPaddingTop()) - (this.f13789l / 1.64f)) / this.f13788k;
                        String[] strArr = this.f13780c;
                        int length = (int) (paddingTop * strArr.length);
                        if (this.f13784g != length && length >= 0 && length < strArr.length) {
                            this.f13784g = length;
                            String str = f13778a;
                            C1487q.m21655b(str, "mChoose " + this.f13784g + " mLetterHeight " + this.f13789l);
                            this.f13779b.m15486a(this.f13780c[length]);
                        }
                        invalidate();
                    }
                } else if (m22684c != 3) {
                    if (m22684c == 6) {
                        m15488c(motionEvent);
                    }
                }
            }
            AbstractC3401a abstractC3401a = this.f13779b;
            if (abstractC3401a != null) {
                if (this.f13793p) {
                    abstractC3401a.m15486a(this.f13780c[this.f13784g]);
                } else {
                    float y = (motionEvent.getY() - getPaddingTop()) / this.f13788k;
                    String[] strArr2 = this.f13780c;
                    int length2 = (int) (y * strArr2.length);
                    if (length2 >= 0 && length2 < strArr2.length) {
                        this.f13779b.m15486a(strArr2[length2]);
                    }
                }
            }
            this.f13794q = this.f13793p;
            this.f13793p = false;
            this.f13795r = -1;
            this.f13784g = -1;
            this.f13790m = 0.0f;
            invalidate();
            return false;
        }
        int m22683d = C1145j.m22683d(motionEvent, 0);
        this.f13795r = m22683d;
        this.f13793p = false;
        float m15489b2 = m15489b(motionEvent, m22683d);
        if (m15489b2 == -1.0f || !this.f13796s.contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        this.f13792o = m15489b2;
        return true;
    }

    /* renamed from: setOnTouchingLetterChangedListener */
    public void m15487xa874779e(AbstractC3401a abstractC3401a) {
        this.f13779b = abstractC3401a;
    }
}
