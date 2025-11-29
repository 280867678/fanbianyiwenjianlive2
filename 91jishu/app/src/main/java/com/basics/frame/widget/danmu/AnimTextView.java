package com.basics.frame.widget.danmu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes.dex */
public class AnimTextView extends AppCompatTextView {

    /* renamed from: e */
    private Scroller f13639e;

    /* renamed from: f */
    private AbstractC3339a f13640f;

    /* renamed from: g */
    private Runnable f13641g = new RunnableC3338a();

    /* renamed from: com.basics.frame.widget.danmu.AnimTextView$a */
    /* loaded from: classes.dex */
    class RunnableC3338a implements Runnable {
        RunnableC3338a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AnimTextView.this.clearAnimation();
            AnimTextView.this.f13640f.m14559a(AnimTextView.this);
        }
    }

    public AnimTextView(Context context) {
        super(context);
        m14560g(context);
    }

    public AnimTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14560g(context);
    }

    /* renamed from: g */
    private void m14560g(Context context) {
        this.f13639e = new Scroller(context, new LinearInterpolator());
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        if (this.f13639e.computeScrollOffset()) {
            setTranslationX(this.f13639e.getCurrX());
            invalidate();
        } else if (this.f13640f == null) {
        } else {
            post(this.f13641g);
        }
    }

    public void setAnimListener(AbstractC3339a abstractC3339a) {
        this.f13640f = abstractC3339a;
    }
}
