package com.shuyu.gsyvideoplayer.p365q;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.q.a */
/* loaded from: classes.dex */
public class View$OnTouchListenerC6234a implements View.OnTouchListener {

    /* renamed from: a */
    private int f23196a;

    /* renamed from: b */
    private int f23197b;

    /* renamed from: c */
    private int f23198c;

    /* renamed from: d */
    private int f23199d;

    /* renamed from: e */
    private int f23200e;

    /* renamed from: f */
    private int f23201f;

    /* renamed from: g */
    private GSYBaseVideoPlayer f23202g;

    public View$OnTouchListenerC6234a(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f23198c = i;
        this.f23199d = i2;
        this.f23202g = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f23196a = rawX;
            this.f23197b = rawY;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f23202g.getLayoutParams();
            this.f23200e = rawX - layoutParams.leftMargin;
            this.f23201f = rawY - layoutParams.topMargin;
        } else if (action == 1) {
            return Math.abs(this.f23197b - rawY) >= 5 || Math.abs(this.f23196a - rawX) >= 5;
        } else if (action == 2) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f23202g.getLayoutParams();
            int i = rawX - this.f23200e;
            layoutParams2.leftMargin = i;
            int i2 = rawY - this.f23201f;
            layoutParams2.topMargin = i2;
            int i3 = this.f23198c;
            if (i >= i3) {
                layoutParams2.leftMargin = i3;
            }
            int i4 = this.f23199d;
            if (i2 >= i4) {
                layoutParams2.topMargin = i4;
            }
            if (layoutParams2.leftMargin <= 0) {
                layoutParams2.leftMargin = 0;
            }
            if (layoutParams2.topMargin <= 0) {
                layoutParams2.topMargin = 0;
            }
            this.f23202g.setLayoutParams(layoutParams2);
        }
        return false;
    }
}
