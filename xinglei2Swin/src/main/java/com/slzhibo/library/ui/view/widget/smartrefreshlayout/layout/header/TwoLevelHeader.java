package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.OnTwoLevelListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;

public class TwoLevelHeader extends InternalAbstract implements RefreshHeader {
    protected boolean mEnableFloorRefresh;
    protected boolean mEnablePullToCloseTwoLevel;
    protected boolean mEnableTwoLevel;
    protected float mFloorBottomDragLayoutRate;
    protected int mFloorDuration;
    protected float mFloorOpenLayoutRate;
    protected float mFloorRate;
    protected int mHeaderHeight;
    protected float mMaxRate;
    protected float mPercent;
    protected RefreshInternal mRefreshHeader;
    protected RefreshKernel mRefreshKernel;
    protected float mRefreshRate;
    protected int mSpinner;
    protected OnTwoLevelListener mTwoLevelListener;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.TwoLevelHeader$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.TwoLevelReleased;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.TwoLevel;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.TwoLevelFinish;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.TwoLevelHeader.1.<clinit>():void");
        }
    }

    public TwoLevelHeader(Context context) {
        this(context, null);
    }

    public TwoLevelHeader(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mPercent = 0.0f;
        this.mMaxRate = 2.5f;
        this.mFloorRate = 1.9f;
        this.mRefreshRate = 1.0f;
        this.mEnableTwoLevel = true;
        this.mEnablePullToCloseTwoLevel = true;
        this.mEnableFloorRefresh = true;
        this.mFloorDuration = 1000;
        this.mFloorOpenLayoutRate = 1.0f;
        this.mFloorBottomDragLayoutRate = 0.16666667f;
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_TwoLevelHeader);
        this.mMaxRate = context.getFloat(R.styleable.Common_TwoLevelHeader_fq_srlMaxRage, this.mMaxRate);
        this.mFloorRate = context.getFloat(R.styleable.Common_TwoLevelHeader_fq_srlFloorRage, this.mFloorRate);
        this.mRefreshRate = context.getFloat(R.styleable.Common_TwoLevelHeader_fq_srlRefreshRage, this.mRefreshRate);
        this.mMaxRate = context.getFloat(R.styleable.Common_TwoLevelHeader_fq_srlMaxRate, this.mMaxRate);
        this.mFloorRate = context.getFloat(R.styleable.Common_TwoLevelHeader_fq_srlFloorRate, this.mFloorRate);
        this.mRefreshRate = context.getFloat(R.styleable.Common_TwoLevelHeader_fq_srlRefreshRate, this.mRefreshRate);
        this.mFloorDuration = context.getInt(R.styleable.Common_TwoLevelHeader_fq_srlFloorDuration, this.mFloorDuration);
        this.mEnableTwoLevel = context.getBoolean(R.styleable.Common_TwoLevelHeader_fq_srlEnableTwoLevel, this.mEnableTwoLevel);
        this.mEnableFloorRefresh = context.getBoolean(R.styleable.Common_TwoLevelHeader_fq_srlEnableFloorRefresh, this.mEnableFloorRefresh);
        this.mFloorOpenLayoutRate = context.getFloat(R.styleable.Common_TwoLevelHeader_fq_srlFloorOpenLayoutRate, this.mFloorOpenLayoutRate);
        this.mFloorBottomDragLayoutRate = context.getFloat(R.styleable.Common_TwoLevelHeader_fq_srlFloorBottomDragLayoutRate, this.mFloorBottomDragLayoutRate);
        this.mEnablePullToCloseTwoLevel = context.getBoolean(R.styleable.Common_TwoLevelHeader_fq_srlEnablePullToCloseTwoLevel, this.mEnablePullToCloseTwoLevel);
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
                return;
            }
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
            if ((((float) (i2 + i)) * 1.0f) / ((float) i) != this.mMaxRate && this.mHeaderHeight == 0) {
                this.mHeaderHeight = i;
                this.mRefreshHeader = null;
                refreshKernel.getRefreshLayout().setHeaderMaxDragRate(this.mMaxRate);
                this.mRefreshHeader = refreshInternal;
            }
            if (this.mRefreshKernel == null && refreshInternal.getSpinnerStyle() == SpinnerStyle.Translate && !isInEditMode()) {
                MarginLayoutParams marginLayoutParams = (MarginLayoutParams) refreshInternal.getView().getLayoutParams();
                marginLayoutParams.topMargin -= i;
                refreshInternal.getView().setLayoutParams(marginLayoutParams);
            }
            this.mHeaderHeight = i;
            this.mRefreshKernel = refreshKernel;
            refreshKernel.requestFloorParams(this.mFloorDuration, this.mFloorOpenLayoutRate, this.mFloorBottomDragLayoutRate);
            refreshKernel.requestNeedTouchEventFor(this, this.mEnablePullToCloseTwoLevel ^ 1);
            refreshInternal.onInitialized(refreshKernel, i, i2);
        }
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null) {
            if (refreshState2 == RefreshState.ReleaseToRefresh && !this.mEnableFloorRefresh) {
                refreshState2 = RefreshState.PullDownToRefresh;
            }
            refreshInternal.onStateChanged(refreshLayout, refreshState, refreshState2);
            refreshState = AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()];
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
            i = this.mFloorRate;
            if (z < i && f >= i && this.mEnableTwoLevel) {
                refreshKernel.setState(RefreshState.ReleaseToTwoLevel);
            } else if (this.mPercent < this.mFloorRate || f >= this.mRefreshRate) {
                z = this.mPercent;
                i = this.mFloorRate;
                if (z >= i && f < i && this.mEnableFloorRefresh) {
                    refreshKernel.setState(RefreshState.ReleaseToRefresh);
                } else if (!(this.mEnableFloorRefresh || refreshKernel.getRefreshLayout().getState() == RefreshState.ReleaseToTwoLevel)) {
                    refreshKernel.setState(RefreshState.PullDownToRefresh);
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
            SpinnerStyle spinnerStyle = refreshInternal.getSpinnerStyle();
            if (spinnerStyle == SpinnerStyle.Translate) {
                refreshInternal.getView().setTranslationY((float) i);
            } else if (spinnerStyle.scale) {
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
            if (i == 0) {
                i = -1;
            }
            if (i2 == 0) {
                i2 = -2;
            }
            LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
            i = refreshHeader.getView().getLayoutParams();
            if ((i instanceof RelativeLayout.LayoutParams) != 0) {
                layoutParams = (RelativeLayout.LayoutParams) i;
            }
            if (refreshHeader.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                addView(refreshHeader.getView(), 0, layoutParams);
            } else {
                addView(refreshHeader.getView(), getChildCount(), layoutParams);
            }
            this.mRefreshHeader = refreshHeader;
            this.mWrappedInternal = refreshHeader;
        }
        return this;
    }

    public TwoLevelHeader setMaxRate(float f) {
        if (this.mMaxRate != f) {
            this.mMaxRate = f;
            f = this.mRefreshKernel;
            if (f != null) {
                this.mHeaderHeight = 0;
                f.getRefreshLayout().setHeaderMaxDragRate(this.mMaxRate);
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

    public TwoLevelHeader setFloorRate(float f) {
        this.mFloorRate = f;
        return this;
    }

    public TwoLevelHeader setRefreshRate(float f) {
        this.mRefreshRate = f;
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
