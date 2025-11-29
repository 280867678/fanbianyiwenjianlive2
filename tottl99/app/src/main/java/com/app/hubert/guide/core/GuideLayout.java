package com.app.hubert.guide.core;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import p063c.p082b.p083a.p084a.p085a.C1413a;

/* loaded from: classes.dex */
public class GuideLayout extends FrameLayout {

    /* renamed from: a */
    public C1413a f13529a;

    /* renamed from: b */
    private AbstractC3254b f13530b;

    /* renamed from: c */
    private float f13531c;

    /* renamed from: d */
    private float f13532d;

    /* renamed from: e */
    private int f13533e;

    /* renamed from: com.app.hubert.guide.core.GuideLayout$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC3253a implements View.OnClickListener {
        View$OnClickListenerC3253a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1413a c1413a = GuideLayout.this.f13529a;
            throw null;
        }
    }

    /* renamed from: com.app.hubert.guide.core.GuideLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC3254b {
    }

    /* renamed from: a */
    private void m15160a(C1413a c1413a) {
        removeAllViews();
        throw null;
    }

    private void setGuidePage(C1413a c1413a) {
        setOnClickListener(new View$OnClickListenerC3253a());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m15160a(this.f13529a);
        throw null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        throw null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f13531c = motionEvent.getX();
            this.f13532d = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (Math.abs(x - this.f13531c) < this.f13533e && Math.abs(y - this.f13532d) < this.f13533e) {
                throw null;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    /* renamed from: setOnGuideLayoutDismissListener */
    public void m32992x5bf9c9f9(AbstractC3254b abstractC3254b) {
        this.f13530b = abstractC3254b;
    }
}
