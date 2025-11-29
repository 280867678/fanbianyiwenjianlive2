package p067e.p291s.p292a.p303j;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* renamed from: e.s.a.j.a */
/* loaded from: classes2.dex */
public class SmallVideoTouch implements View.OnTouchListener {

    /* renamed from: b */
    public int f17506b;

    /* renamed from: c */
    public int f17507c;

    /* renamed from: d */
    public int f17508d;

    /* renamed from: e */
    public int f17509e;

    /* renamed from: f */
    public int f17510f;

    /* renamed from: g */
    public int f17511g;

    /* renamed from: h */
    public GSYBaseVideoPlayer f17512h;

    public SmallVideoTouch(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f17508d = i;
        this.f17509e = i2;
        this.f17512h = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f17506b = rawX;
            this.f17507c = rawY;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f17512h.getLayoutParams();
            this.f17510f = rawX - layoutParams.leftMargin;
            this.f17511g = rawY - layoutParams.topMargin;
        } else if (action == 1) {
            return Math.abs(this.f17507c - rawY) >= 5 || Math.abs(this.f17506b - rawX) >= 5;
        } else {
            if (action == 2) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f17512h.getLayoutParams();
                layoutParams2.leftMargin = rawX - this.f17510f;
                layoutParams2.topMargin = rawY - this.f17511g;
                int i = layoutParams2.leftMargin;
                int i2 = this.f17508d;
                if (i >= i2) {
                    layoutParams2.leftMargin = i2;
                }
                int i3 = layoutParams2.topMargin;
                int i4 = this.f17509e;
                if (i3 >= i4) {
                    layoutParams2.topMargin = i4;
                }
                if (layoutParams2.leftMargin <= 0) {
                    layoutParams2.leftMargin = 0;
                }
                if (layoutParams2.topMargin <= 0) {
                    layoutParams2.topMargin = 0;
                }
                this.f17512h.setLayoutParams(layoutParams2);
            }
        }
        return false;
    }
}
