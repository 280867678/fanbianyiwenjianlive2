package tencent.p206fr;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* renamed from: tencent.fr.a */
/* loaded from: classes.dex */
public class SmallVideoTouch implements View.OnTouchListener {

    /* renamed from: a */
    public int f9393a;

    /* renamed from: b */
    public int f9394b;

    /* renamed from: c */
    public int f9395c;

    /* renamed from: d */
    public int f9396d;

    /* renamed from: e */
    public int f9397e;

    /* renamed from: f */
    public int f9398f;

    /* renamed from: g */
    public GSYBaseVideoPlayer f9399g;

    public SmallVideoTouch(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f9395c = i;
        this.f9396d = i2;
        this.f9399g = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & NeuQuant.maxnetpos;
        if (action == 0) {
            this.f9393a = rawX;
            this.f9394b = rawY;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f9399g.getLayoutParams();
            this.f9397e = rawX - layoutParams.leftMargin;
            this.f9398f = rawY - layoutParams.topMargin;
        } else if (action == 1) {
            return Math.abs(this.f9394b - rawY) >= 5 || Math.abs(this.f9393a - rawX) >= 5;
        } else {
            if (action == 2) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f9399g.getLayoutParams();
                int i = rawX - this.f9397e;
                layoutParams2.leftMargin = i;
                int i2 = rawY - this.f9398f;
                layoutParams2.topMargin = i2;
                int i3 = this.f9395c;
                if (i >= i3) {
                    layoutParams2.leftMargin = i3;
                }
                int i4 = this.f9396d;
                if (i2 >= i4) {
                    layoutParams2.topMargin = i4;
                }
                if (layoutParams2.leftMargin <= 0) {
                    layoutParams2.leftMargin = 0;
                }
                if (layoutParams2.topMargin <= 0) {
                    layoutParams2.topMargin = 0;
                }
                this.f9399g.setLayoutParams(layoutParams2);
            }
        }
        return false;
    }
}
