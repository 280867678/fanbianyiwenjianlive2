package com.seven.movie.player.mvp.p099ui.widget.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;

/* renamed from: com.seven.movie.player.mvp.ui.widget.player.DispatchLinearLayout */
/* loaded from: classes3.dex */
public class DispatchLinearLayout extends RelativeLayout {
    DispatchViewListener dispatchViewListener;
    boolean isInView;
    int lastX;
    int lastY;

    public void setDispatchViewListener(DispatchViewListener dispatchViewListener) {
        this.dispatchViewListener = dispatchViewListener;
    }

    public DispatchLinearLayout(Context context) {
        this(context, null);
    }

    public DispatchLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DispatchLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.lastX = 0;
        this.lastY = 0;
        this.isInView = false;
    }

    private boolean inRangeOfView(MotionEvent motionEvent) {
        int[] iArr = new int[2];
        DispatchViewListener dispatchViewListener = this.dispatchViewListener;
        if (dispatchViewListener != null) {
            View provideTargetView = dispatchViewListener.provideTargetView();
            provideTargetView.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            if (motionEvent.getX() < i || motionEvent.getX() > i + provideTargetView.getWidth() || motionEvent.getY() < i2 || motionEvent.getY() > i2 + provideTargetView.getHeight()) {
                return false;
            }
        }
        return true;
    }

    private boolean inRangeOfView(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (this.dispatchViewListener != null) {
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            if (motionEvent.getRawX() < i || motionEvent.getRawX() > i + view.getWidth() || motionEvent.getRawY() < i2 || motionEvent.getRawY() > i2 + view.getHeight()) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        DispatchViewListener dispatchViewListener;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 0) {
            DispatchViewListener dispatchViewListener2 = this.dispatchViewListener;
            if (dispatchViewListener2 != null) {
                if (dispatchViewListener2.isNoVip()) {
                    if (!inRangeOfView(this.dispatchViewListener.provideNoVipClose(), motionEvent) && !inRangeOfView(this.dispatchViewListener.provideClose(), motionEvent) && !inRangeOfView(this.dispatchViewListener.providePause(), motionEvent) && !inRangeOfView(this.dispatchViewListener.provideVipBtn(), motionEvent)) {
                        z = false;
                    }
                    this.isInView = z;
                } else {
                    if (!inRangeOfView(this.dispatchViewListener.provideNoVipClose(), motionEvent) && !inRangeOfView(this.dispatchViewListener.provideClose(), motionEvent) && !inRangeOfView(this.dispatchViewListener.providePause(), motionEvent)) {
                        z = false;
                    }
                    this.isInView = z;
                }
                this.lastY = (int) motionEvent.getY();
                DispatchViewListener dispatchViewListener3 = this.dispatchViewListener;
                if (dispatchViewListener3 != null) {
                    dispatchViewListener3.onStartScroll();
                }
            }
        } else if (action == 1) {
            DispatchViewListener dispatchViewListener4 = this.dispatchViewListener;
            if (dispatchViewListener4 != null) {
                dispatchViewListener4.onFinishScroll(this.isInView);
            }
        } else if (action == 2 && !inRangeOfView(motionEvent) && (dispatchViewListener = this.dispatchViewListener) != null) {
            dispatchViewListener.refreshPosition((int) (getY() + (motionEvent.getY() - this.lastY)), this.isInView);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            PosterRecyclerViewScrollListener.getInstance().disablePrePlay();
        } else {
            PosterRecyclerViewScrollListener.getInstance().enablePrePlay();
        }
    }
}
