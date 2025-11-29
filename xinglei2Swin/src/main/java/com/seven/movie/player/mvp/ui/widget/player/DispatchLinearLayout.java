package com.seven.movie.player.mvp.ui.widget.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;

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
            if (motionEvent.getX() < ((float) i) || motionEvent.getX() > ((float) (i + provideTargetView.getWidth())) || motionEvent.getY() < ((float) i2) || motionEvent.getY() > ((float) (i2 + provideTargetView.getHeight()))) {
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
            if (motionEvent.getRawX() < ((float) i) || motionEvent.getRawX() > ((float) (i + view.getWidth())) || motionEvent.getRawY() < ((float) i2) || motionEvent.getRawY() > ((float) (i2 + view.getHeight()))) {
                return false;
            }
        }
        return true;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = true;
        DispatchViewListener dispatchViewListener;
        if (action == 0) {
            dispatchViewListener = this.dispatchViewListener;
            if (dispatchViewListener != null) {
                if (dispatchViewListener.isNoVip()) {
                    if (!(inRangeOfView(this.dispatchViewListener.provideNoVipClose(), motionEvent) || inRangeOfView(this.dispatchViewListener.provideClose(), motionEvent) || inRangeOfView(this.dispatchViewListener.providePause(), motionEvent))) {
                        if (!inRangeOfView(this.dispatchViewListener.provideVipBtn(), motionEvent)) {
                            z = false;
                        }
                    }
                    this.isInView = z;
                } else {
                    if (!(inRangeOfView(this.dispatchViewListener.provideNoVipClose(), motionEvent) || inRangeOfView(this.dispatchViewListener.provideClose(), motionEvent))) {
                        if (!inRangeOfView(this.dispatchViewListener.providePause(), motionEvent)) {
                            z = false;
                        }
                    }
                    this.isInView = z;
                }
                this.lastY = (int) motionEvent.getY();
                dispatchViewListener = this.dispatchViewListener;
                if (dispatchViewListener != null) {
                    dispatchViewListener.onStartScroll();
                }
            }
        } else if (action == 1) {
            dispatchViewListener = this.dispatchViewListener;
            if (dispatchViewListener != null) {
                dispatchViewListener.onFinishScroll(this.isInView);
            }
        } else if (action == 2) {
            if (!inRangeOfView(motionEvent)) {
                dispatchViewListener = this.dispatchViewListener;
                if (dispatchViewListener != null) {
                    dispatchViewListener.refreshPosition((int) (getY() + (motionEvent.getY() - ((float) this.lastY))), this.isInView);
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            PosterRecyclerViewScrollListener.getInstance().disablePrePlay();
        } else {
            PosterRecyclerViewScrollListener.getInstance().enablePrePlay();
        }
    }
}
