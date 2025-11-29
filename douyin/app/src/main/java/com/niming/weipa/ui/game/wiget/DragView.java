package com.niming.weipa.ui.game.wiget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.blankj.utilcode.util.v0;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes2.dex */
public class DragView extends ImageView {
    private int o0;
    private int p0;
    private int q0;
    private int r0;
    private Context s0;
    private boolean t0 = false;
    private float u0;
    private float v0;

    public DragView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s0 = context;
    }

    public boolean a() {
        return this.t0;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.o0 = getMeasuredWidth();
        this.p0 = getMeasuredHeight();
        this.q0 = v0.f();
        this.r0 = v0.e();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.t0 = false;
            this.u0 = motionEvent.getX();
            this.v0 = motionEvent.getY();
        } else if (action == 1) {
            setPressed(false);
            setClickable(true);
        } else if (action == 2) {
            Log.e("kid", "ACTION_MOVE");
            float x = motionEvent.getX() - this.u0;
            float y = motionEvent.getY() - this.v0;
            setClickable(Math.abs(x) < 2.0f && Math.abs(y) < 2.0f);
            if (Math.abs(x) > 10.0f || Math.abs(y) > 10.0f) {
                Log.e("kid", "Drag");
                this.t0 = true;
                int left = (int) (getLeft() + x);
                int i = this.o0 + left;
                int top2 = (int) (getTop() + y);
                int i2 = this.p0 + top2;
                if (left < 0) {
                    i = this.o0 + 0;
                    left = 0;
                } else {
                    int i3 = this.q0;
                    if (i > i3) {
                        left = i3 - this.o0;
                        i = i3;
                    }
                }
                if (top2 < 0) {
                    i2 = this.p0 + 0;
                    top2 = 0;
                } else {
                    int i4 = this.r0;
                    if (i2 > i4) {
                        top2 = i4 - this.p0;
                        i2 = i4;
                    }
                }
                layout(left, top2, i, i2);
            }
        } else if (action == 3) {
            setPressed(false);
        }
        return true;
    }
}
