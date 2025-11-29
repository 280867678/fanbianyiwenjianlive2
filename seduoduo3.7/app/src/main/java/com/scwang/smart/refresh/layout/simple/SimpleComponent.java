package com.scwang.smart.refresh.layout.simple;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;

/* loaded from: classes2.dex */
public abstract class SimpleComponent extends RelativeLayout implements RefreshComponent {

    /* renamed from: a */
    public View f32882a;

    /* renamed from: b */
    public SpinnerStyle f32883b;

    /* renamed from: c */
    public RefreshComponent f32884c;

    public SimpleComponent(@NonNull View view) {
        this(view, view instanceof RefreshComponent ? (RefreshComponent) view : null);
    }

    /* renamed from: a */
    public int mo8497a(@NonNull RefreshLayout refreshLayout, boolean z) {
        RefreshComponent refreshComponent = this.f32884c;
        if (refreshComponent == null || refreshComponent == this) {
            return 0;
        }
        return refreshComponent.mo8497a(refreshLayout, z);
    }

    /* renamed from: b */
    public void mo8494b(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        RefreshComponent refreshComponent = this.f32884c;
        if (refreshComponent != null && refreshComponent != this) {
            refreshComponent.mo8494b(refreshLayout, i, i2);
        }
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof RefreshComponent) && getView() == ((RefreshComponent) obj).getView();
        }
        return true;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        int i;
        SpinnerStyle[] spinnerStyleArr;
        SpinnerStyle spinnerStyle = this.f32883b;
        if (spinnerStyle != null) {
            return spinnerStyle;
        }
        RefreshComponent refreshComponent = this.f32884c;
        if (!(refreshComponent == null || refreshComponent == this)) {
            return refreshComponent.getSpinnerStyle();
        }
        View view = this.f32882a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                this.f32883b = ((SmartRefreshLayout.LayoutParams) layoutParams).f32829b;
                SpinnerStyle spinnerStyle2 = this.f32883b;
                if (spinnerStyle2 != null) {
                    return spinnerStyle2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (SpinnerStyle spinnerStyle3 : SpinnerStyle.f32875f) {
                    if (spinnerStyle3.f32878i) {
                        this.f32883b = spinnerStyle3;
                        return spinnerStyle3;
                    }
                }
            }
        }
        SpinnerStyle spinnerStyle4 = SpinnerStyle.f32870a;
        this.f32883b = spinnerStyle4;
        return spinnerStyle4;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @NonNull
    public View getView() {
        View view = this.f32882a;
        return view == null ? this : view;
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        RefreshComponent refreshComponent = this.f32884c;
        if (refreshComponent != null && refreshComponent != this) {
            refreshComponent.setPrimaryColors(iArr);
        }
    }

    public SimpleComponent(@NonNull View view, @Nullable RefreshComponent refreshComponent) {
        super(view.getContext(), null, 0);
        this.f32882a = view;
        this.f32884c = refreshComponent;
        if (this instanceof RefreshFooter) {
            RefreshComponent refreshComponent2 = this.f32884c;
            if ((refreshComponent2 instanceof RefreshHeader) && refreshComponent2.getSpinnerStyle() == SpinnerStyle.f32874e) {
                refreshComponent.getView().setScaleY(-1.0f);
                return;
            }
        }
        if (this instanceof RefreshHeader) {
            RefreshComponent refreshComponent3 = this.f32884c;
            if ((refreshComponent3 instanceof RefreshFooter) && refreshComponent3.getSpinnerStyle() == SpinnerStyle.f32874e) {
                refreshComponent.getView().setScaleY(-1.0f);
            }
        }
    }

    /* renamed from: a */
    public void mo8499a(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        RefreshComponent refreshComponent = this.f32884c;
        if (refreshComponent == null || refreshComponent == this) {
            View view = this.f32882a;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                    refreshKernel.mo8515a(this, ((SmartRefreshLayout.LayoutParams) layoutParams).f32828a);
                    return;
                }
                return;
            }
            return;
        }
        refreshComponent.mo8499a(refreshKernel, i, i2);
    }

    public SimpleComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public boolean mo8501a() {
        RefreshComponent refreshComponent = this.f32884c;
        return (refreshComponent == null || refreshComponent == this || !refreshComponent.mo8501a()) ? false : true;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public void mo8500a(float f, int i, int i2) {
        RefreshComponent refreshComponent = this.f32884c;
        if (refreshComponent != null && refreshComponent != this) {
            refreshComponent.mo8500a(f, i, i2);
        }
    }

    /* renamed from: a */
    public void mo8495a(boolean z, float f, int i, int i2, int i3) {
        RefreshComponent refreshComponent = this.f32884c;
        if (refreshComponent != null && refreshComponent != this) {
            refreshComponent.mo8495a(z, f, i, i2, i3);
        }
    }

    /* renamed from: a */
    public void mo8498a(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        RefreshComponent refreshComponent = this.f32884c;
        if (refreshComponent != null && refreshComponent != this) {
            refreshComponent.mo8498a(refreshLayout, i, i2);
        }
    }

    /* renamed from: a */
    public void mo8486a(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        RefreshComponent refreshComponent = this.f32884c;
        if (refreshComponent != null && refreshComponent != this) {
            if ((this instanceof RefreshFooter) && (refreshComponent instanceof RefreshHeader)) {
                if (refreshState.f32864t) {
                    refreshState = refreshState.m8507d();
                }
                if (refreshState2.f32864t) {
                    refreshState2 = refreshState2.m8507d();
                }
            } else if ((this instanceof RefreshHeader) && (this.f32884c instanceof RefreshFooter)) {
                if (refreshState.f32863s) {
                    refreshState = refreshState.m8508c();
                }
                if (refreshState2.f32863s) {
                    refreshState2 = refreshState2.m8508c();
                }
            }
            RefreshComponent refreshComponent2 = this.f32884c;
            if (refreshComponent2 != null) {
                refreshComponent2.mo8486a(refreshLayout, refreshState, refreshState2);
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: a */
    public boolean mo8496a(boolean z) {
        RefreshComponent refreshComponent = this.f32884c;
        return (refreshComponent instanceof RefreshFooter) && ((RefreshFooter) refreshComponent).mo8496a(z);
    }
}
