package com.scwang.smartrefresh.layout.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.SmartRefreshLayout$LayoutParams;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshInternal;
import com.scwang.smartrefresh.layout.api.RefreshKernel;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper;
import com.scwang.smartrefresh.layout.listener.OnStateChangedListener;

public abstract class InternalAbstract extends RelativeLayout implements RefreshInternal {
    protected SpinnerStyle mSpinnerStyle = SpinnerStyle.Translate;
    protected RefreshInternal mWrappedInternal;
    protected View mWrappedView;

    protected InternalAbstract(@NonNull View view) {
        this(view, view instanceof RefreshInternal ? (RefreshInternal) view : null);
    }

    protected InternalAbstract(@NonNull View view, @Nullable RefreshInternal refreshInternal) {
        super(view.getContext(), null, 0);
        this.mWrappedView = view;
        this.mWrappedInternal = refreshInternal;
        if ((this instanceof RefreshFooterWrapper) != null) {
            view = this.mWrappedInternal;
            if ((view instanceof RefreshHeader) && view.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                refreshInternal.getView().setScaleY(-1.0f);
                return;
            }
        }
        if ((this instanceof RefreshHeaderWrapper) != null) {
            view = this.mWrappedInternal;
            if ((view instanceof RefreshFooter) && view.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                refreshInternal.getView().setScaleY(-1.0f);
            }
        }
    }

    protected InternalAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof RefreshInternal)) {
            return false;
        }
        if (getView() != ((RefreshInternal) obj).getView()) {
            z = false;
        }
        return z;
    }

    @NonNull
    public View getView() {
        View view = this.mWrappedView;
        return view == null ? this : view;
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        Object obj = this.mWrappedInternal;
        return (obj == null || obj == this) ? null : obj.onFinish(refreshLayout, z);
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        Object obj = this.mWrappedInternal;
        if (obj != null && obj != this) {
            obj.setPrimaryColors(iArr);
        }
    }

    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        SpinnerStyle spinnerStyle = this.mSpinnerStyle;
        if (spinnerStyle != null) {
            return spinnerStyle;
        }
        Object obj = this.mWrappedInternal;
        if (obj != null && obj != this) {
            return obj.getSpinnerStyle();
        }
        View view = this.mWrappedView;
        if (view != null) {
            LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout$LayoutParams) {
                this.mSpinnerStyle = ((SmartRefreshLayout$LayoutParams) layoutParams).spinnerStyle;
                SpinnerStyle spinnerStyle2 = this.mSpinnerStyle;
                if (spinnerStyle2 != null) {
                    return spinnerStyle2;
                }
            }
            if (layoutParams != null) {
                int i = layoutParams.height;
                if (i == 0 || i == -1) {
                    spinnerStyle = SpinnerStyle.Scale;
                    this.mSpinnerStyle = spinnerStyle;
                    return spinnerStyle;
                }
            }
        }
        spinnerStyle = SpinnerStyle.Translate;
        this.mSpinnerStyle = spinnerStyle;
        return spinnerStyle;
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        Object obj = this.mWrappedInternal;
        if (obj == null || obj == this) {
            i = this.mWrappedView;
            if (i != 0) {
                i = i.getLayoutParams();
                if ((i instanceof SmartRefreshLayout$LayoutParams) != 0) {
                    refreshKernel.requestDrawBackgroundFor(this, ((SmartRefreshLayout$LayoutParams) i).backgroundColor);
                    return;
                }
                return;
            }
            return;
        }
        obj.onInitialized(refreshKernel, i, i2);
    }

    public boolean isSupportHorizontalDrag() {
        Object obj = this.mWrappedInternal;
        return (obj == null || obj == this || !obj.isSupportHorizontalDrag()) ? false : true;
    }

    public void onHorizontalDrag(float f, int i, int i2) {
        Object obj = this.mWrappedInternal;
        if (obj != null && obj != this) {
            obj.onHorizontalDrag(f, i, i2);
        }
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        Object obj = this.mWrappedInternal;
        if (obj != null && obj != this) {
            obj.onMoving(z, f, i, i2, i3);
        }
    }

    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        Object obj = this.mWrappedInternal;
        if (obj != null && obj != this) {
            obj.onReleased(refreshLayout, i, i2);
        }
    }

    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        Object obj = this.mWrappedInternal;
        if (obj != null && obj != this) {
            obj.onStartAnimator(refreshLayout, i, i2);
        }
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        Object obj = this.mWrappedInternal;
        if (obj != null && obj != this) {
            if ((this instanceof RefreshFooterWrapper) && (obj instanceof RefreshHeader)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof RefreshHeaderWrapper) && (this.mWrappedInternal instanceof RefreshFooter)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            OnStateChangedListener onStateChangedListener = this.mWrappedInternal;
            if (onStateChangedListener != null) {
                onStateChangedListener.onStateChanged(refreshLayout, refreshState, refreshState2);
            }
        }
    }
}
