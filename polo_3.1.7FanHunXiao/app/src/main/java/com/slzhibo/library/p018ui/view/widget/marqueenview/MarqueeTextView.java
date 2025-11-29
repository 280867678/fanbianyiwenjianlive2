package com.slzhibo.library.p018ui.view.widget.marqueenview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.support.p004v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import com.slzhibo.library.R$styleable;

/* renamed from: com.slzhibo.library.ui.view.widget.marqueenview.MarqueeTextView */
/* loaded from: classes2.dex */
public class MarqueeTextView extends AppCompatTextView {

    /* renamed from: b */
    public Scroller f8861b;

    /* renamed from: c */
    public int f8862c;

    /* renamed from: d */
    public int f8863d;

    /* renamed from: e */
    public boolean f8864e;

    /* renamed from: f */
    public int f8865f;

    /* renamed from: g */
    public int f8866g;

    /* renamed from: h */
    public int f8867h;

    /* renamed from: i */
    public int f8868i;

    /* renamed from: j */
    public int f8869j;

    /* renamed from: com.slzhibo.library.ui.view.widget.marqueenview.MarqueeTextView$a */
    /* loaded from: classes2.dex */
    public class RunnableC2916a implements Runnable {
        public RunnableC2916a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MarqueeTextView.this.m13809b();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.marqueenview.MarqueeTextView$b */
    /* loaded from: classes2.dex */
    public class RunnableC2917b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f8871b;

        public RunnableC2917b(String str) {
            this.f8871b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            MarqueeTextView.this.setText(this.f8871b);
            MarqueeTextView.this.m13808c();
        }
    }

    public MarqueeTextView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m13811a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MarqueeTextView);
        this.f8862c = obtainStyledAttributes.getInt(R$styleable.MarqueeTextView_scroll_interval, 3000);
        this.f8865f = obtainStyledAttributes.getInt(R$styleable.MarqueeTextView_scroll_mode, 100);
        this.f8866g = obtainStyledAttributes.getInt(R$styleable.MarqueeTextView_scroll_first_delay, 1000);
        obtainStyledAttributes.recycle();
        setSingleLine();
        setEllipsize(null);
    }

    /* renamed from: b */
    public void m13809b() {
        if (this.f8864e) {
            setHorizontallyScrolling(true);
            if (this.f8861b == null) {
                this.f8861b = new Scroller(getContext(), new LinearInterpolator());
                setScroller(this.f8861b);
            }
            int a = m13812a();
            int i = this.f8869j;
            if (i == 1) {
                this.f8867h = a - this.f8863d;
                this.f8869j = 2;
            } else if (i == 2) {
                this.f8867h = getWidth();
                this.f8863d = getWidth() * (-1);
                this.f8869j = 1;
            }
            double d = this.f8862c * this.f8867h;
            Double.isNaN(d);
            double d2 = a;
            Double.isNaN(d2);
            this.f8868i = Double.valueOf((d * 1.0d) / d2).intValue();
            this.f8861b.startScroll(this.f8863d, 0, this.f8867h, 0, this.f8868i);
            invalidate();
            this.f8864e = false;
        }
    }

    /* renamed from: c */
    public void m13808c() {
        this.f8864e = true;
        int a = m13812a();
        if (a < (getWidth() - getPaddingLeft()) - getPaddingRight()) {
            Scroller scroller = this.f8861b;
            if (scroller != null) {
                scroller.startScroll(0, 0, (int) ((a / 2.0f) - (((getWidth() - getPaddingLeft()) - getPaddingRight()) / 2.0f)), 0, 0);
            } else {
                setGravity(17);
            }
        } else {
            setGravity(8388627);
            this.f8863d = 0;
            this.f8869j = 1;
            m13809b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.f8861b;
        if (scroller == null || !scroller.isFinished() || this.f8864e) {
            return;
        }
        if (this.f8865f == 101) {
            m13807d();
            return;
        }
        this.f8864e = true;
        if (this.f8869j == 1) {
            this.f8863d = 0;
            postDelayed(new RunnableC2916a(), 2000L);
            return;
        }
        m13809b();
    }

    /* renamed from: d */
    public void m13807d() {
        Scroller scroller = this.f8861b;
        if (scroller != null) {
            this.f8864e = true;
            scroller.startScroll(0, 0, 0, 0, 0);
        }
    }

    public int getRndDuration() {
        return this.f8862c;
    }

    public int getScrollFirstDelay() {
        return this.f8866g;
    }

    public int getScrollMode() {
        return this.f8865f;
    }

    public void setRndDuration(int i) {
        this.f8862c = i;
    }

    public void setScrollFirstDelay(int i) {
        this.f8866g = i;
    }

    public void setScrollMode(int i) {
        this.f8865f = i;
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8863d = 0;
        this.f8864e = true;
        this.f8869j = 0;
        m13811a(context, attributeSet, i);
    }

    /* renamed from: a */
    public final int m13812a() {
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        String charSequence = getText().toString();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return rect.width();
    }

    /* renamed from: a */
    public void m13810a(String str) {
        post(new RunnableC2917b(str));
    }
}
