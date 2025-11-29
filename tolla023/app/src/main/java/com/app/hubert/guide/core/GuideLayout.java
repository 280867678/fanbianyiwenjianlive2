package com.app.hubert.guide.core;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import p063c.p082b.p083a.p084a.p085a.C1439a;

/* loaded from: classes.dex */
public class GuideLayout extends FrameLayout {

    /* renamed from: a */
    public C1439a f13677a;

    /* renamed from: b */
    private AbstractC3333b f13678b;

    /* renamed from: c */
    private float f13679c;

    /* renamed from: d */
    private float f13680d;

    /* renamed from: e */
    private int f13681e;

    /* renamed from: com.app.hubert.guide.core.GuideLayout$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC3332a implements View.OnClickListener {
        View$OnClickListenerC3332a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1439a c1439a = GuideLayout.this.f13677a;
            throw null;
        }
    }

    /* renamed from: com.app.hubert.guide.core.GuideLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC3333b {
    }

    /* renamed from: a */
    private void m15571a(C1439a c1439a) {
        removeAllViews();
        throw null;
    }

    private void setGuidePage(C1439a c1439a) {
        setOnClickListener(new View$OnClickListenerC3332a());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m15571a(this.f13677a);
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
            this.f13679c = motionEvent.getX();
            this.f13680d = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (Math.abs(x - this.f13679c) < this.f13681e && Math.abs(y - this.f13680d) < this.f13681e) {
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
    public void m15570x5bf9c9f9(AbstractC3333b abstractC3333b) {
        this.f13678b = abstractC3333b;
    }
}
