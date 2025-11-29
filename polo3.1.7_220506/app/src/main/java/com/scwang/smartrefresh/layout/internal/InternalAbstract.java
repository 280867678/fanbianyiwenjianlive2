package com.scwang.smartrefresh.layout.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper;
import p067e.p282r.p283a.p284a.p285a.RefreshFooter;
import p067e.p282r.p283a.p284a.p285a.RefreshHeader;
import p067e.p282r.p283a.p284a.p285a.RefreshInternal;
import p067e.p282r.p283a.p284a.p285a.RefreshKernel;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p286b.SpinnerStyle;

/* loaded from: classes.dex */
public abstract class InternalAbstract extends RelativeLayout implements RefreshInternal {

    /* renamed from: b */
    public View f4493b;

    /* renamed from: c */
    public SpinnerStyle f4494c;

    /* renamed from: d */
    public RefreshInternal f4495d;

    public InternalAbstract(@NonNull View view) {
        this(view, view instanceof RefreshInternal ? (RefreshInternal) view : null);
    }

    /* renamed from: a */
    public int mo4746a(@NonNull RefreshLayout jVar, boolean z) {
        RefreshInternal hVar = this.f4495d;
        if (hVar == null || hVar == this) {
            return 0;
        }
        return hVar.mo4746a(jVar, z);
    }

    /* renamed from: b */
    public void mo4745b(@NonNull RefreshLayout jVar, int i, int i2) {
        RefreshInternal hVar = this.f4495d;
        if (hVar != null && hVar != this) {
            hVar.mo4745b(jVar, i, i2);
        }
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof RefreshInternal) && getView() == ((RefreshInternal) obj).getView();
        }
        return true;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshInternal
    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        int i;
        SpinnerStyle[] bVarArr;
        SpinnerStyle bVar = this.f4494c;
        if (bVar != null) {
            return bVar;
        }
        RefreshInternal hVar = this.f4495d;
        if (!(hVar == null || hVar == this)) {
            return hVar.getSpinnerStyle();
        }
        View view = this.f4493b;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                this.f4494c = ((SmartRefreshLayout.LayoutParams) layoutParams).f4360b;
                SpinnerStyle bVar2 = this.f4494c;
                if (bVar2 != null) {
                    return bVar2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (SpinnerStyle bVar3 : SpinnerStyle.f17380i) {
                    if (bVar3.f17383c) {
                        this.f4494c = bVar3;
                        return bVar3;
                    }
                }
            }
        }
        SpinnerStyle bVar4 = SpinnerStyle.f17375d;
        this.f4494c = bVar4;
        return bVar4;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshInternal
    @NonNull
    public View getView() {
        View view = this.f4493b;
        return view == null ? this : view;
    }

    public boolean isSupportHorizontalDrag() {
        RefreshInternal hVar = this.f4495d;
        return (hVar == null || hVar == this || !hVar.isSupportHorizontalDrag()) ? false : true;
    }

    public void onHorizontalDrag(float f, int i, int i2) {
        RefreshInternal hVar = this.f4495d;
        if (hVar != null && hVar != this) {
            hVar.onHorizontalDrag(f, i, i2);
        }
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        RefreshInternal hVar = this.f4495d;
        if (hVar != null && hVar != this) {
            hVar.onMoving(z, f, i, i2, i3);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public boolean setNoMoreData(boolean z) {
        RefreshInternal hVar = this.f4495d;
        return (hVar instanceof RefreshFooter) && ((RefreshFooter) hVar).setNoMoreData(z);
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        RefreshInternal hVar = this.f4495d;
        if (hVar != null && hVar != this) {
            hVar.setPrimaryColors(iArr);
        }
    }

    public InternalAbstract(@NonNull View view, @Nullable RefreshInternal hVar) {
        super(view.getContext(), null, 0);
        this.f4493b = view;
        this.f4495d = hVar;
        if (this instanceof RefreshFooterWrapper) {
            RefreshInternal hVar2 = this.f4495d;
            if ((hVar2 instanceof RefreshHeader) && hVar2.getSpinnerStyle() == SpinnerStyle.f17379h) {
                hVar.getView().setScaleY(-1.0f);
                return;
            }
        }
        if (this instanceof RefreshHeaderWrapper) {
            RefreshInternal hVar3 = this.f4495d;
            if ((hVar3 instanceof RefreshFooter) && hVar3.getSpinnerStyle() == SpinnerStyle.f17379h) {
                hVar.getView().setScaleY(-1.0f);
            }
        }
    }

    /* renamed from: a */
    public void mo4748a(@NonNull RefreshKernel iVar, int i, int i2) {
        RefreshInternal hVar = this.f4495d;
        if (hVar == null || hVar == this) {
            View view = this.f4493b;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                    iVar.mo4741a(this, ((SmartRefreshLayout.LayoutParams) layoutParams).f4359a);
                    return;
                }
                return;
            }
            return;
        }
        hVar.mo4748a(iVar, i, i2);
    }

    public InternalAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: a */
    public void mo4747a(@NonNull RefreshLayout jVar, int i, int i2) {
        RefreshInternal hVar = this.f4495d;
        if (hVar != null && hVar != this) {
            hVar.mo4747a(jVar, i, i2);
        }
    }

    /* renamed from: a */
    public void mo4720a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        RefreshInternal hVar = this.f4495d;
        if (hVar != null && hVar != this) {
            if ((this instanceof RefreshFooterWrapper) && (hVar instanceof RefreshHeader)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof RefreshHeaderWrapper) && (this.f4495d instanceof RefreshFooter)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            RefreshInternal hVar2 = this.f4495d;
            if (hVar2 != null) {
                hVar2.mo4720a(jVar, refreshState, refreshState2);
            }
        }
    }
}
