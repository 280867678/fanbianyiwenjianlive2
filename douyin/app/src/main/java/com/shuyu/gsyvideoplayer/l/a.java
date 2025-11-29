package com.shuyu.gsyvideoplayer.l;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* compiled from: SmallVideoTouch.java */
/* loaded from: classes2.dex */
public class a implements View.OnTouchListener {
    private int o0;
    private int p0;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private GSYBaseVideoPlayer u0;

    public a(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.q0 = i;
        this.r0 = i2;
        this.u0 = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.o0 = rawX;
            this.p0 = rawY;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.u0.getLayoutParams();
            this.s0 = rawX - layoutParams.leftMargin;
            this.t0 = rawY - layoutParams.topMargin;
        } else if (action == 1) {
            return Math.abs(this.p0 - rawY) >= 5 || Math.abs(this.o0 - rawX) >= 5;
        } else {
            if (action == 2) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.u0.getLayoutParams();
                layoutParams2.leftMargin = rawX - this.s0;
                layoutParams2.topMargin = rawY - this.t0;
                int i = layoutParams2.leftMargin;
                int i2 = this.q0;
                if (i >= i2) {
                    layoutParams2.leftMargin = i2;
                }
                int i3 = layoutParams2.topMargin;
                int i4 = this.r0;
                if (i3 >= i4) {
                    layoutParams2.topMargin = i4;
                }
                if (layoutParams2.leftMargin <= 0) {
                    layoutParams2.leftMargin = 0;
                }
                if (layoutParams2.topMargin <= 0) {
                    layoutParams2.topMargin = 0;
                }
                this.u0.setLayoutParams(layoutParams2);
            }
        }
        return false;
    }
}
