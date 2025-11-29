package com.shuyu.gsyvideoplayer.p327f;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.f.a */
/* loaded from: classes4.dex */
public class View$OnTouchListenerC11675a implements View.OnTouchListener {

    /* renamed from: a */
    private int f39834a;

    /* renamed from: b */
    private int f39835b;

    /* renamed from: c */
    private int f39836c;

    /* renamed from: d */
    private int f39837d;

    /* renamed from: e */
    private int f39838e;

    /* renamed from: f */
    private int f39839f;

    /* renamed from: g */
    private GSYBaseVideoPlayer f39840g;

    public View$OnTouchListenerC11675a(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f39836c = i;
        this.f39837d = i2;
        this.f39840g = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f39834a = rawX;
            this.f39835b = rawY;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f39840g.getLayoutParams();
            this.f39838e = rawX - layoutParams.leftMargin;
            this.f39839f = rawY - layoutParams.topMargin;
        } else if (action == 1) {
            return Math.abs(this.f39835b - rawY) >= 5 || Math.abs(this.f39834a - rawX) >= 5;
        } else {
            if (action == 2) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f39840g.getLayoutParams();
                layoutParams2.leftMargin = rawX - this.f39838e;
                layoutParams2.topMargin = rawY - this.f39839f;
                int i = layoutParams2.leftMargin;
                int i2 = this.f39836c;
                if (i >= i2) {
                    layoutParams2.leftMargin = i2;
                }
                int i3 = layoutParams2.topMargin;
                int i4 = this.f39837d;
                if (i3 >= i4) {
                    layoutParams2.topMargin = i4;
                }
                if (layoutParams2.leftMargin <= 0) {
                    layoutParams2.leftMargin = 0;
                }
                if (layoutParams2.topMargin <= 0) {
                    layoutParams2.topMargin = 0;
                }
                this.f39840g.setLayoutParams(layoutParams2);
            }
        }
        return false;
    }
}
