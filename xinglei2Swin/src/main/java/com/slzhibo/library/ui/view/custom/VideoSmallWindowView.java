package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ScreenUtils;

public class VideoSmallWindowView extends RelativeLayout {
    private float borderXLeft;
    private float borderXRight;
    private float borderYBottom;
    private float borderYTop;
    private FrameLayout fl;
    private int lastX;
    private int lastY;
    private final int offest;

    public VideoSmallWindowView(Context context) {
        this(context, null);
    }

    public VideoSmallWindowView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoSmallWindowView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.offest = 5;
        initView(context);
    }

    private void initView(Context context) {
        this.fl = new FrameLayout(context);
        addView(this.fl, new LayoutParams(-1, -1));
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.borderYBottom = (float) ((ScreenUtils.getScreenHeight() - i2) - ConvertUtils.dp2px(1109393408));
        this.borderYTop = (float) ConvertUtils.dp2px(1123024896);
        this.borderXLeft = 0;
        this.borderXRight = (float) (ScreenUtils.getAppScreenWidth() - i);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        motionEvent = motionEvent.getAction();
        if (motionEvent != null) {
            if (motionEvent != 1) {
                if (motionEvent == 2) {
                    x -= this.lastX;
                    y -= this.lastY;
                    motionEvent = getY();
                    float f = this.borderYBottom;
                    if (motionEvent < f || y <= 0) {
                        motionEvent = getY();
                        f = this.borderYTop;
                        if (motionEvent > f || y >= 0) {
                            setY(getY() + ((float) y));
                        } else {
                            setY(f);
                        }
                    } else {
                        setY(f);
                    }
                    motionEvent = getX();
                    float f2 = this.borderXRight;
                    if (motionEvent < f2 || x <= 0) {
                        motionEvent = getX();
                        f2 = this.borderXLeft;
                        if (motionEvent > f2 || x >= 0) {
                            setX(getX() + ((float) x));
                        } else {
                            setX(f2);
                        }
                    } else {
                        setX(f2);
                    }
                } else if (motionEvent != 3) {
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.lastX = x;
            this.lastY = y;
        }
        return true;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        motionEvent = motionEvent.getAction();
        boolean z = false;
        if (!(motionEvent == null || motionEvent == 1)) {
            if (motionEvent == 2) {
                int i = y - this.lastY;
                if (Math.abs(x - this.lastX) > 5 || Math.abs(i) > 5) {
                    z = true;
                }
            }
        }
        this.lastX = x;
        this.lastY = y;
        return z;
    }

    public FrameLayout getContainer() {
        return this.fl;
    }
}
