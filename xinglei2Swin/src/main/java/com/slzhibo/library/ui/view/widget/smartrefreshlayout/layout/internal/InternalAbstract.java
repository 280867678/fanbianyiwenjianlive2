package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshFooter;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.impl.RefreshFooterWrapper;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.impl.RefreshHeaderWrapper;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener;

public abstract class InternalAbstract extends RelativeLayout implements RefreshInternal {
    protected SpinnerStyle mSpinnerStyle;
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
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                this.mSpinnerStyle = ((SmartRefreshLayout.LayoutParams) layoutParams).spinnerStyle;
                SpinnerStyle spinnerStyle2 = this.mSpinnerStyle;
                if (spinnerStyle2 != null) {
                    return spinnerStyle2;
                }
            }
            if (layoutParams != null) {
                int i = layoutParams.height;
                if (i == 0 || i == -1) {
                    for (SpinnerStyle spinnerStyle3 : SpinnerStyle.values) {
                        if (spinnerStyle3.scale) {
                            this.mSpinnerStyle = spinnerStyle3;
                            return spinnerStyle3;
                        }
                    }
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
                if ((i instanceof SmartRefreshLayout.LayoutParams) != 0) {
                    refreshKernel.requestDrawBackgroundFor(this, ((SmartRefreshLayout.LayoutParams) i).backgroundColor);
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

    @SuppressLint({"RestrictedApi"})
    public boolean setNoMoreData(boolean z) {
        RefreshInternal refreshInternal = this.mWrappedInternal;
        return (refreshInternal instanceof RefreshFooter) && ((RefreshFooter) refreshInternal).setNoMoreData(z);
    }
}
