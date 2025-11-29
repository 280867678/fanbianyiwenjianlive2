package com.shuyu.gsyvideoplayer.p369q;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.q.a */
/* loaded from: classes.dex */
public class View$OnTouchListenerC6603a implements View.OnTouchListener {

    /* renamed from: a */
    private int f26108a;

    /* renamed from: b */
    private int f26109b;

    /* renamed from: c */
    private int f26110c;

    /* renamed from: d */
    private int f26111d;

    /* renamed from: e */
    private int f26112e;

    /* renamed from: f */
    private int f26113f;

    /* renamed from: g */
    private GSYBaseVideoPlayer f26114g;

    public View$OnTouchListenerC6603a(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f26110c = i;
        this.f26111d = i2;
        this.f26114g = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f26108a = rawX;
            this.f26109b = rawY;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f26114g.getLayoutParams();
            this.f26112e = rawX - layoutParams.leftMargin;
            this.f26113f = rawY - layoutParams.topMargin;
        } else if (action == 1) {
            return Math.abs(this.f26109b - rawY) >= 5 || Math.abs(this.f26108a - rawX) >= 5;
        } else if (action == 2) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f26114g.getLayoutParams();
            int i = rawX - this.f26112e;
            layoutParams2.leftMargin = i;
            int i2 = rawY - this.f26113f;
            layoutParams2.topMargin = i2;
            int i3 = this.f26110c;
            if (i >= i3) {
                layoutParams2.leftMargin = i3;
            }
            int i4 = this.f26111d;
            if (i2 >= i4) {
                layoutParams2.topMargin = i4;
            }
            if (layoutParams2.leftMargin <= 0) {
                layoutParams2.leftMargin = 0;
            }
            if (layoutParams2.topMargin <= 0) {
                layoutParams2.topMargin = 0;
            }
            this.f26114g.setLayoutParams(layoutParams2);
        }
        return false;
    }
}
