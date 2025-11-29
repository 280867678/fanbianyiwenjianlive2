package com.shuyu.gsyvideoplayer.p364q;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.q.a */
/* loaded from: classes.dex */
public class View$OnTouchListenerC6261a implements View.OnTouchListener {

    /* renamed from: a */
    private int f25350a;

    /* renamed from: b */
    private int f25351b;

    /* renamed from: c */
    private int f25352c;

    /* renamed from: d */
    private int f25353d;

    /* renamed from: e */
    private int f25354e;

    /* renamed from: f */
    private int f25355f;

    /* renamed from: g */
    private GSYBaseVideoPlayer f25356g;

    public View$OnTouchListenerC6261a(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f25352c = i;
        this.f25353d = i2;
        this.f25356g = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f25350a = rawX;
            this.f25351b = rawY;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f25356g.getLayoutParams();
            this.f25354e = rawX - layoutParams.leftMargin;
            this.f25355f = rawY - layoutParams.topMargin;
        } else if (action == 1) {
            return Math.abs(this.f25351b - rawY) >= 5 || Math.abs(this.f25350a - rawX) >= 5;
        } else if (action == 2) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f25356g.getLayoutParams();
            int i = rawX - this.f25354e;
            layoutParams2.leftMargin = i;
            int i2 = rawY - this.f25355f;
            layoutParams2.topMargin = i2;
            int i3 = this.f25352c;
            if (i >= i3) {
                layoutParams2.leftMargin = i3;
            }
            int i4 = this.f25353d;
            if (i2 >= i4) {
                layoutParams2.topMargin = i4;
            }
            if (layoutParams2.leftMargin <= 0) {
                layoutParams2.leftMargin = 0;
            }
            if (layoutParams2.topMargin <= 0) {
                layoutParams2.topMargin = 0;
            }
            this.f25356g.setLayoutParams(layoutParams2);
        }
        return false;
    }
}
