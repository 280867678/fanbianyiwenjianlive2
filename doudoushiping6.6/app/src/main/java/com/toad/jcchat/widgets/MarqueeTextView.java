package com.toad.jcchat.widgets;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import android.widget.TextView;
import com.toad.jcchat.C13465R;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes5.dex */
public class MarqueeTextView extends TextView {

    /* renamed from: a */
    public static final int f48314a = 100;

    /* renamed from: b */
    public static final int f48315b = 101;

    /* renamed from: c */
    private static final int f48316c = 10000;

    /* renamed from: d */
    private static final int f48317d = 1000;

    /* renamed from: e */
    private Scroller f48318e;

    /* renamed from: f */
    private int f48319f;

    /* renamed from: g */
    private int f48320g;

    /* renamed from: h */
    private boolean f48321h;

    /* renamed from: i */
    private boolean f48322i;

    /* renamed from: j */
    private int f48323j;

    /* renamed from: k */
    private int f48324k;

    public MarqueeTextView(Context context) {
        this(context, null);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f48320g = 0;
        this.f48321h = true;
        this.f48322i = true;
        m25546a(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m25546a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C13465R.styleable.jchat_MarqueeTextView);
        this.f48319f = obtainStyledAttributes.getInt(C13465R.styleable.jchat_MarqueeTextView_jchat_scroll_interval, 10000);
        this.f48323j = obtainStyledAttributes.getInt(C13465R.styleable.jchat_MarqueeTextView_jchat_scroll_mode, 100);
        this.f48324k = obtainStyledAttributes.getInt(C13465R.styleable.jchat_MarqueeTextView_jchat_scroll_first_delay, 1000);
        obtainStyledAttributes.recycle();
        setSingleLine();
        setEllipsize(null);
    }

    /* renamed from: f */
    private int m25538f() {
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        String charSequence = getText().toString();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return rect.width();
    }

    /* renamed from: a */
    public void m25547a() {
        this.f48320g = 0;
        this.f48321h = true;
        this.f48322i = true;
        m25543b();
    }

    /* renamed from: b */
    public void m25543b() {
        if (this.f48321h) {
            setHorizontallyScrolling(true);
            if (this.f48318e == null) {
                Scroller scroller = new Scroller(getContext(), new LinearInterpolator());
                this.f48318e = scroller;
                setScroller(scroller);
            }
            final int f = m25538f() - this.f48320g;
            final int intValue = Double.valueOf((f * 1000) / this.f48319f).intValue();
            if (this.f48322i) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.toad.jcchat.widgets.MarqueeTextView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MarqueeTextView.this.f48318e.startScroll(MarqueeTextView.this.f48320g, 0, f, 0, intValue);
                        MarqueeTextView.this.invalidate();
                        MarqueeTextView.this.f48321h = false;
                    }
                }, this.f48324k);
                return;
            }
            this.f48318e.startScroll(this.f48320g, 0, f, 0, intValue);
            invalidate();
            this.f48321h = false;
        }
    }

    /* renamed from: c */
    public void m25541c() {
        Scroller scroller = this.f48318e;
        if (scroller != null && !this.f48321h) {
            this.f48321h = true;
            this.f48320g = scroller.getCurrX();
            this.f48318e.abortAnimation();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.f48318e;
        if (scroller == null || !scroller.isFinished() || this.f48321h) {
            return;
        }
        if (this.f48323j == 101) {
            m25540d();
            return;
        }
        this.f48321h = true;
        this.f48320g = getWidth() * (-1);
        this.f48322i = false;
        m25543b();
    }

    /* renamed from: d */
    public void m25540d() {
        Scroller scroller = this.f48318e;
        if (scroller != null) {
            this.f48321h = true;
            scroller.startScroll(0, 0, 0, 0, 0);
        }
    }

    /* renamed from: e */
    public boolean m25539e() {
        return this.f48321h;
    }

    public int getRndDuration() {
        return this.f48319f;
    }

    public int getScrollFirstDelay() {
        return this.f48324k;
    }

    public int getScrollMode() {
        return this.f48323j;
    }

    public void setRndDuration(int i) {
        this.f48319f = i;
    }

    public void setScrollFirstDelay(int i) {
        this.f48324k = i;
    }

    public void setScrollMode(int i) {
        this.f48323j = i;
    }
}
