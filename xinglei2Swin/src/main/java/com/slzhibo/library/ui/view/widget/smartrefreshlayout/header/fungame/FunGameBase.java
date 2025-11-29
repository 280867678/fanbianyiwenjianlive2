package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshContent;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

@SuppressLint({"RestrictedApi"})
public abstract class FunGameBase extends InternalAbstract implements RefreshHeader {
    protected int mHeaderHeight;
    protected boolean mIsFinish;
    protected boolean mLastFinish;
    protected boolean mManualOperation;
    protected int mOffset;
    protected RefreshContent mRefreshContent;
    protected RefreshKernel mRefreshKernel;
    protected int mScreenHeightPixels = getResources().getDisplayMetrics().heightPixels;
    protected RefreshState mState;
    protected float mTouchY;

    protected abstract void onManualOperationMove(float f, int i, int i2, int i3);

    public FunGameBase(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setMinimumHeight(SmartUtil.dp2px(100.0f));
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mState != RefreshState.Refreshing) {
            if (super.onInterceptTouchEvent(motionEvent) == null) {
                return null;
            }
        }
        return true;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        RefreshState refreshState = this.mState;
        if (refreshState != RefreshState.Refreshing) {
            if (refreshState != RefreshState.RefreshFinish) {
                return super.onTouchEvent(motionEvent);
            }
        }
        if (!r0.mManualOperation) {
            onManualOperationStart();
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float rawY = motionEvent.getRawY() - r0.mTouchY;
                    if (rawY >= 0.0f) {
                        double d = (double) (r0.mHeaderHeight * 2);
                        double d2 = (double) (((float) (r0.mScreenHeightPixels * 2)) / 3.0f);
                        double d3 = (double) rawY;
                        Double.isNaN(d3);
                        double max = Math.max(0.0d, d3 * 0.5d);
                        double d4 = -max;
                        Double.isNaN(d2);
                        d3 = 1.0d - Math.pow(100.0d, d4 / d2);
                        Double.isNaN(d);
                        z = true;
                        r0.mRefreshKernel.moveSpinner(Math.max(1, (int) Math.min(d * d3, max)), false);
                    } else {
                        z = true;
                        r0.mRefreshKernel.moveSpinner(1, false);
                    }
                } else if (action != 3) {
                    z = true;
                }
            }
            z = true;
            onManualOperationRelease();
            r0.mTouchY = -1.0f;
            if (r0.mIsFinish) {
                r0.mRefreshKernel.moveSpinner(r0.mHeaderHeight, true);
            }
        } else {
            z = true;
            r0.mTouchY = motionEvent.getRawY();
            r0.mRefreshKernel.moveSpinner(0, true);
        }
        return z;
    }

    protected void onManualOperationStart() {
        if (!this.mManualOperation) {
            this.mManualOperation = true;
            this.mRefreshContent = this.mRefreshKernel.getRefreshContent();
            View view = this.mRefreshContent.getView();
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.topMargin += this.mHeaderHeight;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    protected void onManualOperationRelease() {
        if (this.mIsFinish) {
            this.mManualOperation = false;
            if (this.mTouchY != -1.0f) {
                onFinish(this.mRefreshKernel.getRefreshLayout(), this.mLastFinish);
                this.mRefreshKernel.setState(RefreshState.RefreshFinish);
                this.mRefreshKernel.animSpinner(0);
            } else {
                this.mRefreshKernel.moveSpinner(this.mHeaderHeight, true);
            }
            View view = this.mRefreshContent.getView();
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.topMargin -= this.mHeaderHeight;
            view.setLayoutParams(marginLayoutParams);
            return;
        }
        this.mRefreshKernel.moveSpinner(0, true);
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        if (this.mManualOperation) {
            onManualOperationMove(f, i, i2, i3);
            return;
        }
        this.mOffset = i;
        setTranslationY((float) (this.mOffset - this.mHeaderHeight));
    }

    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.mIsFinish = null;
        setTranslationY(null);
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        this.mState = refreshState2;
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mRefreshKernel = refreshKernel;
        this.mHeaderHeight = i;
        if (isInEditMode() == 0) {
            setTranslationY((float) (this.mOffset - this.mHeaderHeight));
            refreshKernel.requestNeedTouchEventFor(this, 1);
        }
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mLastFinish = z;
        if (!this.mIsFinish) {
            this.mIsFinish = true;
            if (this.mManualOperation) {
                if (this.mTouchY != -1.0f) {
                    return Integer.MAX_VALUE;
                }
                onManualOperationRelease();
                onFinish(refreshLayout, z);
                return 0;
            }
        }
        return 0;
    }
}
