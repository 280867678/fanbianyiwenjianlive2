package e.s.a.j;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* compiled from: SmallVideoTouch.java */
/* loaded from: classes2.dex */
public class a implements View.OnTouchListener {

    /* renamed from: b  reason: collision with root package name */
    public int f11720b;

    /* renamed from: c  reason: collision with root package name */
    public int f11721c;

    /* renamed from: d  reason: collision with root package name */
    public int f11722d;

    /* renamed from: e  reason: collision with root package name */
    public int f11723e;

    /* renamed from: f  reason: collision with root package name */
    public int f11724f;

    /* renamed from: g  reason: collision with root package name */
    public int f11725g;

    /* renamed from: h  reason: collision with root package name */
    public GSYBaseVideoPlayer f11726h;

    public a(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i2, int i3) {
        this.f11722d = i2;
        this.f11723e = i3;
        this.f11726h = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f11720b = rawX;
            this.f11721c = rawY;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f11726h.getLayoutParams();
            this.f11724f = rawX - layoutParams.leftMargin;
            this.f11725g = rawY - layoutParams.topMargin;
        } else if (action == 1) {
            return Math.abs(this.f11721c - rawY) >= 5 || Math.abs(this.f11720b - rawX) >= 5;
        } else {
            if (action == 2) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f11726h.getLayoutParams();
                layoutParams2.leftMargin = rawX - this.f11724f;
                layoutParams2.topMargin = rawY - this.f11725g;
                int i2 = layoutParams2.leftMargin;
                int i3 = this.f11722d;
                if (i2 >= i3) {
                    layoutParams2.leftMargin = i3;
                }
                int i4 = layoutParams2.topMargin;
                int i5 = this.f11723e;
                if (i4 >= i5) {
                    layoutParams2.topMargin = i5;
                }
                if (layoutParams2.leftMargin <= 0) {
                    layoutParams2.leftMargin = 0;
                }
                if (layoutParams2.topMargin <= 0) {
                    layoutParams2.topMargin = 0;
                }
                this.f11726h.setLayoutParams(layoutParams2);
            }
        }
        return false;
    }
}
