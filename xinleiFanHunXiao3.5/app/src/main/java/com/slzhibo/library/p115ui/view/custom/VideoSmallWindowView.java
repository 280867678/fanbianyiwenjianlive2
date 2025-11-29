package com.slzhibo.library.p115ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ScreenUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.VideoSmallWindowView */
/* loaded from: classes6.dex */
public class VideoSmallWindowView extends RelativeLayout {
    private float borderXLeft;
    private float borderXRight;
    private float borderYBottom;
    private float borderYTop;

    /* renamed from: fl */
    private FrameLayout f3116fl;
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
        this.f3116fl = new FrameLayout(context);
        addView(this.f3116fl, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.borderYBottom = (ScreenUtils.getScreenHeight() - i2) - ConvertUtils.dp2px(40.0f);
        this.borderYTop = ConvertUtils.dp2px(120.0f);
        this.borderXLeft = 0.0f;
        this.borderXRight = ScreenUtils.getAppScreenWidth() - i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r5 != 3) goto L_0x0087;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int i = x - this.lastX;
                    int i2 = y - this.lastY;
                    float y2 = getY();
                    float f = this.borderYBottom;
                    if (y2 < f || i2 <= 0) {
                        float y3 = getY();
                        float f2 = this.borderYTop;
                        if (y3 > f2 || i2 >= 0) {
                            setY(getY() + i2);
                        } else {
                            setY(f2);
                        }
                    } else {
                        setY(f);
                    }
                    float x2 = getX();
                    float f3 = this.borderXRight;
                    if (x2 < f3 || i <= 0) {
                        float x3 = getX();
                        float f4 = this.borderXLeft;
                        if (x3 > f4 || i >= 0) {
                            setX(getX() + i);
                        } else {
                            setX(f4);
                        }
                    } else {
                        setX(f3);
                    }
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

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z = false;
        if (!(action == 0 || action == 1 || action != 2)) {
            int i = y - this.lastY;
            if (Math.abs(x - this.lastX) > 5 || Math.abs(i) > 5) {
                z = true;
            }
        }
        this.lastX = x;
        this.lastY = y;
        return z;
    }

    public FrameLayout getContainer() {
        return this.f3116fl;
    }
}
