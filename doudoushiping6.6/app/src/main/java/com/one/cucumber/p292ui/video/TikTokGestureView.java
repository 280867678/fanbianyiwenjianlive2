package com.one.cucumber.p292ui.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.one.cucumber.recyclerview.AbstractC9277b;
import com.one.cucumber.recyclerview.ScaleGestureDetector$OnScaleGestureListenerC9275a;
import com.one.cucumber.utils.C10624ag;

/* renamed from: com.one.cucumber.ui.video.TikTokGestureView */
/* loaded from: classes4.dex */
public class TikTokGestureView extends RelativeLayout {

    /* renamed from: a */
    public ScaleGestureDetector$OnScaleGestureListenerC9275a f35310a;

    /* renamed from: b */
    public AbstractC9277b f35311b;

    /* renamed from: c */
    private AbstractC10556h f35312c;

    public TikTokGestureView(Context context) {
        super(context);
    }

    public TikTokGestureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m37250a(context, attributeSet);
        this.f35310a = new ScaleGestureDetector$OnScaleGestureListenerC9275a(this, this.f35311b);
        this.f35310a.m40566c(C6676a.f21793f);
    }

    public ScaleGestureDetector$OnScaleGestureListenerC9275a getRefreshGestureDetectHandler() {
        return this.f35310a;
    }

    public AbstractC9277b getGestureOperateListener() {
        return this.f35311b;
    }

    /* renamed from: a */
    private void m37250a(Context context, AttributeSet attributeSet) {
        this.f35311b = new AbstractC9277b() { // from class: com.one.cucumber.ui.video.TikTokGestureView.1
            @Override // com.one.cucumber.recyclerview.AbstractC9277b
            /* renamed from: a */
            public void mo37248a() {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9277b
            /* renamed from: a */
            public void mo37247a(MotionEvent motionEvent) {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9277b
            /* renamed from: a */
            public void mo37246a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9277b
            /* renamed from: a */
            public void mo37245a(ScaleGestureDetector scaleGestureDetector) {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9277b
            /* renamed from: b */
            public void mo37243b(MotionEvent motionEvent) {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9277b
            /* renamed from: c */
            public void mo37241c(MotionEvent motionEvent) {
                if (TikTokGestureView.this.f35312c != null) {
                    C10624ag.m36660a("PAPATVV", "onClick");
                    TikTokGestureView.this.f35312c.refreshAction(1);
                }
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9277b
            /* renamed from: d */
            public void mo37240d(MotionEvent motionEvent) {
                if (TikTokGestureView.this.f35312c != null) {
                    C10624ag.m36660a("PAPATVV", "onDoubleClick");
                    TikTokGestureView.this.f35312c.refreshAction(2);
                }
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9277b
            /* renamed from: b */
            public void mo37242b(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                C10624ag.m36660a("PAPATVV", "onFling,velocityX=" + f + ",velocityY=" + f2);
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9277b
            /* renamed from: b */
            public void mo37244b() {
                C10624ag.m36660a("PAPATVV", "postInvalidate");
            }
        };
        this.f35310a = new ScaleGestureDetector$OnScaleGestureListenerC9275a(this, this.f35311b);
        this.f35310a.m40566c(C6676a.f21793f);
    }

    public void setClickOrDoubleListener(AbstractC10556h hVar) {
        this.f35312c = hVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f35310a.m40577a(motionEvent);
    }
}
