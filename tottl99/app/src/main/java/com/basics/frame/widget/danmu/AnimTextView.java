package com.basics.frame.widget.danmu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes.dex */
public class AnimTextView extends AppCompatTextView {

    /* renamed from: e */
    private Scroller f13633e;

    /* renamed from: f */
    private AbstractC3321a f13634f;

    /* renamed from: g */
    private Runnable f13635g = new RunnableC3320a();

    /* renamed from: com.basics.frame.widget.danmu.AnimTextView$a */
    /* loaded from: classes.dex */
    class RunnableC3320a implements Runnable {
        RunnableC3320a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AnimTextView.this.clearAnimation();
            AnimTextView.this.f13634f.mo12554a(AnimTextView.this);
        }
    }

    public AnimTextView(Context context) {
        super(context);
        m15247g(context);
    }

    public AnimTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m15247g(context);
    }

    /* renamed from: g */
    private void m15247g(Context context) {
        this.f13633e = new Scroller(context, new LinearInterpolator());
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        if (this.f13633e.computeScrollOffset()) {
            setTranslationX(this.f13633e.getCurrX());
            invalidate();
        } else if (this.f13634f == null) {
        } else {
            post(this.f13635g);
        }
    }

    public void setAnimListener(AbstractC3321a abstractC3321a) {
        this.f13634f = abstractC3321a;
    }
}
