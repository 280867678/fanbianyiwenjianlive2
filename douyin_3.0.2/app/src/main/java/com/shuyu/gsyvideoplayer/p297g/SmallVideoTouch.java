package com.shuyu.gsyvideoplayer.p297g;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.g.a */
/* loaded from: classes2.dex */
public class SmallVideoTouch implements View.OnTouchListener {

    /* renamed from: a */
    private int f30332a;

    /* renamed from: b */
    private int f30333b;

    /* renamed from: c */
    private int f30334c;

    /* renamed from: d */
    private int f30335d;

    /* renamed from: e */
    private int f30336e;

    /* renamed from: f */
    private int f30337f;

    /* renamed from: g */
    private GSYBaseVideoPlayer f30338g;

    public SmallVideoTouch(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f30334c = i;
        this.f30335d = i2;
        this.f30338g = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.f30332a = rawX;
                this.f30333b = rawY;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f30338g.getLayoutParams();
                this.f30336e = rawX - layoutParams.leftMargin;
                this.f30337f = rawY - layoutParams.topMargin;
                break;
            case 1:
                return Math.abs(this.f30333b - rawY) >= 5 || Math.abs(this.f30332a - rawX) >= 5;
            case 2:
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f30338g.getLayoutParams();
                layoutParams2.leftMargin = rawX - this.f30336e;
                layoutParams2.topMargin = rawY - this.f30337f;
                int i = layoutParams2.leftMargin;
                int i2 = this.f30334c;
                if (i >= i2) {
                    layoutParams2.leftMargin = i2;
                }
                int i3 = layoutParams2.topMargin;
                int i4 = this.f30335d;
                if (i3 >= i4) {
                    layoutParams2.topMargin = i4;
                }
                if (layoutParams2.leftMargin <= 0) {
                    layoutParams2.leftMargin = 0;
                }
                if (layoutParams2.topMargin <= 0) {
                    layoutParams2.topMargin = 0;
                }
                this.f30338g.setLayoutParams(layoutParams2);
                break;
        }
        return false;
    }
}
