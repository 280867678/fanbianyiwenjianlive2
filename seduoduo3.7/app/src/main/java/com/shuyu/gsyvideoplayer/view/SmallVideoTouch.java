package com.shuyu.gsyvideoplayer.view;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* loaded from: classes2.dex */
public class SmallVideoTouch implements View.OnTouchListener {

    /* renamed from: a */
    public int f33069a;

    /* renamed from: b */
    public int f33070b;

    /* renamed from: c */
    public int f33071c;

    /* renamed from: d */
    public int f33072d;

    /* renamed from: e */
    public int f33073e;

    /* renamed from: f */
    public int f33074f;

    /* renamed from: g */
    public GSYBaseVideoPlayer f33075g;

    public SmallVideoTouch(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f33071c = i;
        this.f33072d = i2;
        this.f33075g = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f33069a = rawX;
            this.f33070b = rawY;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f33075g.getLayoutParams();
            this.f33073e = rawX - layoutParams.leftMargin;
            this.f33074f = rawY - layoutParams.topMargin;
        } else if (action == 1) {
            return Math.abs(this.f33070b - rawY) >= 5 || Math.abs(this.f33069a - rawX) >= 5;
        } else {
            if (action == 2) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f33075g.getLayoutParams();
                layoutParams2.leftMargin = rawX - this.f33073e;
                layoutParams2.topMargin = rawY - this.f33074f;
                int i = layoutParams2.leftMargin;
                int i2 = this.f33071c;
                if (i >= i2) {
                    layoutParams2.leftMargin = i2;
                }
                int i3 = layoutParams2.topMargin;
                int i4 = this.f33072d;
                if (i3 >= i4) {
                    layoutParams2.topMargin = i4;
                }
                if (layoutParams2.leftMargin <= 0) {
                    layoutParams2.leftMargin = 0;
                }
                if (layoutParams2.topMargin <= 0) {
                    layoutParams2.topMargin = 0;
                }
                this.f33075g.setLayoutParams(layoutParams2);
            }
        }
        return false;
    }
}
