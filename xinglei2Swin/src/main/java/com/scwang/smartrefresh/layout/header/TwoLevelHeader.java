package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.RelativeLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.R;
import com.scwang.smartrefresh.layout.api.OnTwoLevelListener;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshInternal;
import com.scwang.smartrefresh.layout.api.RefreshKernel;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;

public class TwoLevelHeader extends InternalAbstract implements RefreshHeader {
    protected boolean mEnablePullToCloseTwoLevel;
    protected boolean mEnableTwoLevel;
    protected int mFloorDuration;
    protected float mFloorRage;
    protected int mHeaderHeight;
    protected float mMaxRage;
    protected float mPercent;
    protected RefreshInternal mRefreshHeader;
    protected RefreshKernel mRefreshKernel;
    protected float mRefreshRage;
    protected int mSpinner;
    protected OnTwoLevelListener mTwoLevelListener;

    public TwoLevelHeader(@NonNull Context context) {
        this(context, null);
    }

    public TwoLevelHeader(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwoLevelHeader(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPercent = 0;
        this.mMaxRage = 1075838976;
        this.mFloorRage = 1072902963;
        this.mRefreshRage = 1065353216;
        this.mEnableTwoLevel = true;
        this.mEnablePullToCloseTwoLevel = true;
        this.mFloorDuration = 1000;
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
        context = context.obtainStyledAttributes(attributeSet, R.styleable.TwoLevelHeader);
        this.mMaxRage = context.getFloat(R.styleable.TwoLevelHeader_srlMaxRage, this.mMaxRage);
        this.mFloorRage = context.getFloat(R.styleable.TwoLevelHeader_srlFloorRage, this.mFloorRage);
        this.mRefreshRage = context.getFloat(R.styleable.TwoLevelHeader_srlRefreshRage, this.mRefreshRage);
        this.mFloorDuration = context.getInt(R.styleable.TwoLevelHeader_srlFloorDuration, this.mFloorDuration);
        this.mEnableTwoLevel = context.getBoolean(R.styleable.TwoLevelHeader_srlEnableTwoLevel, this.mEnableTwoLevel);
        this.mEnablePullToCloseTwoLevel = context.getBoolean(R.styleable.TwoLevelHeader_srlEnablePullToCloseTwoLevel, this.mEnablePullToCloseTwoLevel);
        context.recycle();
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof RefreshHeader) {
                this.mRefreshHeader = (RefreshHeader) childAt;
                this.mWrappedInternal = (RefreshInternal) childAt;
                bringChildToFront(childAt);
                break;
            }
        }
        if (this.mRefreshHeader == null) {
            setRefreshHeader(new ClassicsHeader(getContext()));
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mSpinnerStyle = SpinnerStyle.MatchLayout;
        if (this.mRefreshHeader == null) {
            setRefreshHeader(new ClassicsHeader(getContext()));
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
    }

    protected void onMeasure(int i, int i2) {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal == null) {
            super.onMeasure(i, i2);
        } else if (MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            refreshInternal.getView().measure(i, i2);
            super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), refreshInternal.getView().getMeasuredHeight());
        } else {
            super.onMeasure(i, i2);
        }
    }

    public boolean equals(Object obj) {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        return ((refreshInternal == null || !refreshInternal.equals(obj)) && super.equals(obj) == null) ? null : true;
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null) {
            if ((((float) (i2 + i)) * 1.0f) / ((float) i) != this.mMaxRage && this.mHeaderHeight == 0) {
                this.mHeaderHeight = i;
                this.mRefreshHeader = null;
                refreshKernel.getRefreshLayout().setHeaderMaxDragRate(this.mMaxRage);
                this.mRefreshHeader = refreshInternal;
            }
            if (this.mRefreshKernel == null && refreshInternal.getSpinnerStyle() == SpinnerStyle.Translate && !isInEditMode()) {
                MarginLayoutParams marginLayoutParams = (MarginLayoutParams) refreshInternal.getView().getLayoutParams();
                marginLayoutParams.topMargin -= i;
                refreshInternal.getView().setLayoutParams(marginLayoutParams);
            }
            this.mHeaderHeight = i;
            this.mRefreshKernel = refreshKernel;
            refreshKernel.requestFloorDuration(this.mFloorDuration);
            refreshKernel.requestNeedTouchEventFor(this, this.mEnablePullToCloseTwoLevel ^ 1);
            refreshInternal.onInitialized(refreshKernel, i, i2);
        }
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null) {
            refreshInternal.onStateChanged(refreshLayout, refreshState, refreshState2);
            refreshState = TwoLevelHeader$1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[refreshState2.ordinal()];
            boolean z = true;
            if (refreshState == 1) {
                if (refreshInternal.getView() != this) {
                    refreshInternal.getView().animate().alpha(0.0f).setDuration((long) (this.mFloorDuration / 2));
                }
                refreshState = this.mRefreshKernel;
                if (refreshState != null) {
                    refreshState2 = this.mTwoLevelListener;
                    if (refreshState2 != null) {
                        if (refreshState2.onTwoLevel(refreshLayout) == null) {
                            z = false;
                        }
                    }
                    refreshState.startTwoLevel(z);
                }
            } else if (refreshState == 2) {
            } else {
                if (refreshState != 3) {
                    if (refreshState == 4) {
                        if (refreshInternal.getView().getAlpha() == null && refreshInternal.getView() != this) {
                            refreshInternal.getView().setAlpha(1.0f);
                        }
                    }
                } else if (refreshInternal.getView() != this) {
                    refreshInternal.getView().animate().alpha(1.0f).setDuration((long) (this.mFloorDuration / 2));
                }
            }
        }
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        moveSpinner(i);
        RefreshInternal refreshInternal = this.mRefreshHeader;
        RefreshKernel refreshKernel = this.mRefreshKernel;
        if (refreshInternal != null) {
            refreshInternal.onMoving(z, f, i, i2, i3);
        }
        if (z) {
            z = this.mPercent;
            i = this.mFloorRage;
            if (z < i && f >= i && this.mEnableTwoLevel) {
                refreshKernel.setState(RefreshState.ReleaseToTwoLevel);
            } else if (this.mPercent < this.mFloorRage || f >= this.mRefreshRage) {
                z = this.mPercent;
                i = this.mFloorRage;
                if (z >= i && f < i) {
                    refreshKernel.setState(RefreshState.ReleaseToRefresh);
                }
            } else {
                refreshKernel.setState(RefreshState.PullDownToRefresh);
            }
            this.mPercent = f;
        }
    }

    protected void moveSpinner(int i) {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (this.mSpinner != i && refreshInternal != null) {
            this.mSpinner = i;
            int i2 = TwoLevelHeader$1.$SwitchMap$com$scwang$smartrefresh$layout$constant$SpinnerStyle[refreshInternal.getSpinnerStyle().ordinal()];
            if (i2 == 1) {
                refreshInternal.getView().setTranslationY((float) i);
            } else if (i2 == 2) {
                View view = refreshInternal.getView();
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + Math.max(0, i));
            }
        }
    }

    public TwoLevelHeader setRefreshHeader(RefreshHeader refreshHeader) {
        return setRefreshHeader(refreshHeader, -1, -2);
    }

    public TwoLevelHeader setRefreshHeader(RefreshHeader refreshHeader, int i, int i2) {
        if (refreshHeader != null) {
            RefreshInternal refreshInternal = this.mRefreshHeader;
            if (refreshInternal != null) {
                removeView(refreshInternal.getView());
            }
            if (refreshHeader.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                addView(refreshHeader.getView(), 0, new LayoutParams(i, i2));
            } else {
                addView(refreshHeader.getView(), i, i2);
            }
            this.mRefreshHeader = refreshHeader;
            this.mWrappedInternal = refreshHeader;
        }
        return this;
    }

    public TwoLevelHeader setMaxRage(float f) {
        if (this.mMaxRage != f) {
            this.mMaxRage = f;
            f = this.mRefreshKernel;
            if (f != null) {
                this.mHeaderHeight = 0;
                f.getRefreshLayout().setHeaderMaxDragRate(this.mMaxRage);
            }
        }
        return this;
    }

    public TwoLevelHeader setEnablePullToCloseTwoLevel(boolean z) {
        RefreshKernel refreshKernel = this.mRefreshKernel;
        this.mEnablePullToCloseTwoLevel = z;
        if (refreshKernel != null) {
            refreshKernel.requestNeedTouchEventFor(this, z ^ 1);
        }
        return this;
    }

    public TwoLevelHeader setFloorRage(float f) {
        this.mFloorRage = f;
        return this;
    }

    public TwoLevelHeader setRefreshRage(float f) {
        this.mRefreshRage = f;
        return this;
    }

    public TwoLevelHeader setEnableTwoLevel(boolean z) {
        this.mEnableTwoLevel = z;
        return this;
    }

    public TwoLevelHeader setFloorDuration(int i) {
        this.mFloorDuration = i;
        return this;
    }

    public TwoLevelHeader setOnTwoLevelListener(OnTwoLevelListener onTwoLevelListener) {
        this.mTwoLevelListener = onTwoLevelListener;
        return this;
    }

    public TwoLevelHeader finishTwoLevel() {
        RefreshKernel refreshKernel = this.mRefreshKernel;
        if (refreshKernel != null) {
            refreshKernel.finishTwoLevel();
        }
        return this;
    }

    public TwoLevelHeader openTwoLevel(boolean z) {
        RefreshKernel refreshKernel = this.mRefreshKernel;
        if (refreshKernel != null) {
            OnTwoLevelListener onTwoLevelListener = this.mTwoLevelListener;
            if (z && onTwoLevelListener != null) {
                if (!onTwoLevelListener.onTwoLevel(refreshKernel.getRefreshLayout())) {
                    z = false;
                    refreshKernel.startTwoLevel(z);
                }
            }
            z = true;
            refreshKernel.startTwoLevel(z);
        }
        return this;
    }
}
