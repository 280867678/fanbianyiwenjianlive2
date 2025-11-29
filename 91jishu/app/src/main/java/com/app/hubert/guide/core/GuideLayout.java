package com.app.hubert.guide.core;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import p063c.p082b.p083a.p084a.p085a.C1431a;

/* loaded from: classes.dex */
public class GuideLayout extends FrameLayout {

    /* renamed from: a */
    public C1431a f13535a;

    /* renamed from: b */
    private AbstractC3272b f13536b;

    /* renamed from: c */
    private float f13537c;

    /* renamed from: d */
    private float f13538d;

    /* renamed from: e */
    private int f13539e;

    /* renamed from: com.app.hubert.guide.core.GuideLayout$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC3271a implements View.OnClickListener {
        View$OnClickListenerC3271a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1431a c1431a = GuideLayout.this.f13535a;
            throw null;
        }
    }

    /* renamed from: com.app.hubert.guide.core.GuideLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC3272b {
    }

    /* renamed from: a */
    private void m14634a(C1431a c1431a) {
        removeAllViews();
        throw null;
    }

    private void setGuidePage(C1431a c1431a) {
        setOnClickListener(new View$OnClickListenerC3271a());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m14634a(this.f13535a);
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
            this.f13537c = motionEvent.getX();
            this.f13538d = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (Math.abs(x - this.f13537c) < this.f13539e && Math.abs(y - this.f13538d) < this.f13539e) {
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
    public void m14633x5bf9c9f9(AbstractC3272b abstractC3272b) {
        this.f13536b = abstractC3272b;
    }
}
