package com.shuyu.gsyvideoplayer.p326g;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.g.a */
/* loaded from: classes2.dex */
public class SmallVideoTouch implements View.OnTouchListener {

    /* renamed from: a */
    private int f33965a;

    /* renamed from: b */
    private int f33966b;

    /* renamed from: c */
    private int f33967c;

    /* renamed from: d */
    private int f33968d;

    /* renamed from: e */
    private int f33969e;

    /* renamed from: f */
    private int f33970f;

    /* renamed from: g */
    private GSYBaseVideoPlayer f33971g;

    public SmallVideoTouch(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f33967c = i;
        this.f33968d = i2;
        this.f33971g = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.f33965a = rawX;
                this.f33966b = rawY;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f33971g.getLayoutParams();
                this.f33969e = rawX - layoutParams.leftMargin;
                this.f33970f = rawY - layoutParams.topMargin;
                break;
            case 1:
                return Math.abs(this.f33966b - rawY) >= 5 || Math.abs(this.f33965a - rawX) >= 5;
            case 2:
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f33971g.getLayoutParams();
                layoutParams2.leftMargin = rawX - this.f33969e;
                layoutParams2.topMargin = rawY - this.f33970f;
                int i = layoutParams2.leftMargin;
                int i2 = this.f33967c;
                if (i >= i2) {
                    layoutParams2.leftMargin = i2;
                }
                int i3 = layoutParams2.topMargin;
                int i4 = this.f33968d;
                if (i3 >= i4) {
                    layoutParams2.topMargin = i4;
                }
                if (layoutParams2.leftMargin <= 0) {
                    layoutParams2.leftMargin = 0;
                }
                if (layoutParams2.topMargin <= 0) {
                    layoutParams2.topMargin = 0;
                }
                this.f33971g.setLayoutParams(layoutParams2);
                break;
        }
        return false;
    }
}
