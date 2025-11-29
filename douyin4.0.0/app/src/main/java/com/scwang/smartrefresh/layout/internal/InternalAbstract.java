package com.scwang.smartrefresh.layout.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper;
import com.scwang.smartrefresh.layout.p317a.RefreshFooter;
import com.scwang.smartrefresh.layout.p317a.RefreshHeader;
import com.scwang.smartrefresh.layout.p317a.RefreshInternal;
import com.scwang.smartrefresh.layout.p317a.RefreshKernel;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;

/* loaded from: classes2.dex */
public abstract class InternalAbstract extends RelativeLayout implements RefreshInternal {

    /* renamed from: A */
    protected View f33569A;

    /* renamed from: B */
    protected SpinnerStyle f33570B;

    /* renamed from: C */
    protected RefreshInternal f33571C;

    /* JADX INFO: Access modifiers changed from: protected */
    public InternalAbstract(@NonNull View view) {
        this(view, view instanceof RefreshInternal ? (RefreshInternal) view : null);
    }

    protected InternalAbstract(@NonNull View view, @Nullable RefreshInternal hVar) {
        super(view.getContext(), null, 0);
        this.f33569A = view;
        this.f33571C = hVar;
        if (this instanceof RefreshFooterWrapper) {
            RefreshInternal hVar2 = this.f33571C;
            if ((hVar2 instanceof RefreshHeader) && hVar2.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                hVar.getView().setScaleY(-1.0f);
                return;
            }
        }
        if (this instanceof RefreshHeaderWrapper) {
            RefreshInternal hVar3 = this.f33571C;
            if ((hVar3 instanceof RefreshFooter) && hVar3.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                hVar.getView().setScaleY(-1.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public InternalAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof RefreshInternal) && getView() == ((RefreshInternal) obj).getView();
        }
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshInternal
    @NonNull
    public View getView() {
        View view = this.f33569A;
        return view == null ? this : view;
    }

    /* renamed from: a */
    public int mo5732a(@NonNull RefreshLayout jVar, boolean z) {
        RefreshInternal hVar = this.f33571C;
        if (hVar == null || hVar == this) {
            return 0;
        }
        return hVar.mo5732a(jVar, z);
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        RefreshInternal hVar = this.f33571C;
        if (hVar != null && hVar != this) {
            hVar.setPrimaryColors(iArr);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshInternal
    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        SpinnerStyle spinnerStyle = this.f33570B;
        if (spinnerStyle != null) {
            return spinnerStyle;
        }
        RefreshInternal hVar = this.f33571C;
        if (hVar != null && hVar != this) {
            return hVar.getSpinnerStyle();
        }
        View view = this.f33569A;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                this.f33570B = ((SmartRefreshLayout.LayoutParams) layoutParams).f33424b;
                SpinnerStyle spinnerStyle2 = this.f33570B;
                if (spinnerStyle2 != null) {
                    return spinnerStyle2;
                }
            }
            if (layoutParams != null && (layoutParams.height == 0 || layoutParams.height == -1)) {
                SpinnerStyle spinnerStyle3 = SpinnerStyle.Scale;
                this.f33570B = spinnerStyle3;
                return spinnerStyle3;
            }
        }
        SpinnerStyle spinnerStyle4 = SpinnerStyle.Translate;
        this.f33570B = spinnerStyle4;
        return spinnerStyle4;
    }

    /* renamed from: a */
    public void mo5734a(@NonNull RefreshKernel iVar, int i, int i2) {
        RefreshInternal hVar = this.f33571C;
        if (hVar == null || hVar == this) {
            View view = this.f33569A;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                    iVar.mo5886a(this, ((SmartRefreshLayout.LayoutParams) layoutParams).f33423a);
                    return;
                }
                return;
            }
            return;
        }
        hVar.mo5734a(iVar, i, i2);
    }

    /* renamed from: a */
    public boolean mo5739a() {
        RefreshInternal hVar = this.f33571C;
        return (hVar == null || hVar == this || !hVar.mo5739a()) ? false : true;
    }

    /* renamed from: a */
    public void mo5738a(float f, int i, int i2) {
        RefreshInternal hVar = this.f33571C;
        if (hVar != null && hVar != this) {
            hVar.mo5738a(f, i, i2);
        }
    }

    /* renamed from: a */
    public void mo5736a(boolean z, float f, int i, int i2, int i3) {
        RefreshInternal hVar = this.f33571C;
        if (hVar != null && hVar != this) {
            hVar.mo5736a(z, f, i, i2, i3);
        }
    }

    /* renamed from: a */
    public void mo5733a(@NonNull RefreshLayout jVar, int i, int i2) {
        RefreshInternal hVar = this.f33571C;
        if (hVar != null && hVar != this) {
            hVar.mo5733a(jVar, i, i2);
        }
    }

    /* renamed from: b */
    public void mo5727b(@NonNull RefreshLayout jVar, int i, int i2) {
        RefreshInternal hVar = this.f33571C;
        if (hVar != null && hVar != this) {
            hVar.mo5727b(jVar, i, i2);
        }
    }

    /* renamed from: a */
    public void mo5737a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        RefreshInternal hVar = this.f33571C;
        if (hVar != null && hVar != this) {
            if ((this instanceof RefreshFooterWrapper) && (hVar instanceof RefreshHeader)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof RefreshHeaderWrapper) && (this.f33571C instanceof RefreshFooter)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            RefreshInternal hVar2 = this.f33571C;
            if (hVar2 != null) {
                hVar2.mo5737a(jVar, refreshState, refreshState2);
            }
        }
    }
}
