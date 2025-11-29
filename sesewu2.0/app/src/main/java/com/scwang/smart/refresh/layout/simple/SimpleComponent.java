package com.scwang.smart.refresh.layout.simple;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import tencent.p453nq.RefreshComponent;
import tencent.p453nq.RefreshFooter;
import tencent.p453nq.RefreshHeader;
import tencent.p453nq.RefreshKernel;
import tencent.p453nq.RefreshLayout;
import tencent.p484oq.RefreshState;
import tencent.p484oq.SpinnerStyle;

/* loaded from: classes.dex */
public abstract class SimpleComponent extends RelativeLayout implements RefreshComponent {

    /* renamed from: a */
    public View f3375a;

    /* renamed from: b */
    public SpinnerStyle f3376b;

    /* renamed from: c */
    public RefreshComponent f3377c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleComponent(View view) {
        super(view.getContext(), null, 0);
        RefreshComponent aVar = view instanceof RefreshComponent ? (RefreshComponent) view : null;
        this.f3375a = view;
        this.f3377c = aVar;
        if ((this instanceof RefreshFooter) && (aVar instanceof RefreshHeader) && aVar.getSpinnerStyle() == SpinnerStyle.f16584h) {
            aVar.getView().setScaleY(-1.0f);
        } else if (this instanceof RefreshHeader) {
            RefreshComponent aVar2 = this.f3377c;
            if ((aVar2 instanceof RefreshFooter) && aVar2.getSpinnerStyle() == SpinnerStyle.f16584h) {
                aVar.getView().setScaleY(-1.0f);
            }
        }
    }

    /* renamed from: a */
    public void mo6711a(RefreshLayout fVar, int i, int i2) {
        RefreshComponent aVar = this.f3377c;
        if (aVar != null && aVar != this) {
            aVar.mo6711a(fVar, i, i2);
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: b */
    public boolean mo6704b(boolean z) {
        RefreshComponent aVar = this.f3377c;
        return (aVar instanceof RefreshFooter) && ((RefreshFooter) aVar).mo6704b(z);
    }

    @Override // tencent.p453nq.RefreshComponent
    /* renamed from: c */
    public void mo6710c(float f, int i, int i2) {
        RefreshComponent aVar = this.f3377c;
        if (aVar != null && aVar != this) {
            aVar.mo6710c(f, i, i2);
        }
    }

    /* renamed from: d */
    public int mo6709d(RefreshLayout fVar, boolean z) {
        RefreshComponent aVar = this.f3377c;
        if (aVar == null || aVar == this) {
            return 0;
        }
        return aVar.mo6709d(fVar, z);
    }

    /* renamed from: e */
    public void mo6708e(boolean z, float f, int i, int i2, int i3) {
        RefreshComponent aVar = this.f3377c;
        if (aVar != null && aVar != this) {
            aVar.mo6708e(z, f, i, i2, i3);
        }
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof RefreshComponent) && getView() == ((RefreshComponent) obj).getView();
        }
        return true;
    }

    /* renamed from: f */
    public void mo6707f(RefreshKernel eVar, int i, int i2) {
        RefreshComponent aVar = this.f3377c;
        if (aVar == null || aVar == this) {
            View view = this.f3375a;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.C0560k) {
                    ((SmartRefreshLayout.C0561l) eVar).m11317c(this, ((SmartRefreshLayout.C0560k) layoutParams).f3373a);
                    return;
                }
                return;
            }
            return;
        }
        aVar.mo6707f(eVar, i, i2);
    }

    @Override // tencent.p453nq.RefreshComponent
    /* renamed from: g */
    public boolean mo6706g() {
        RefreshComponent aVar = this.f3377c;
        return (aVar == null || aVar == this || !aVar.mo6706g()) ? false : true;
    }

    @Override // tencent.p453nq.RefreshComponent
    public SpinnerStyle getSpinnerStyle() {
        int i;
        SpinnerStyle[] cVarArr;
        SpinnerStyle cVar = this.f3376b;
        if (cVar != null) {
            return cVar;
        }
        RefreshComponent aVar = this.f3377c;
        if (!(aVar == null || aVar == this)) {
            return aVar.getSpinnerStyle();
        }
        View view = this.f3375a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.C0560k) {
                SpinnerStyle cVar2 = ((SmartRefreshLayout.C0560k) layoutParams).f3374b;
                this.f3376b = cVar2;
                if (cVar2 != null) {
                    return cVar2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (SpinnerStyle cVar3 : SpinnerStyle.f16585i) {
                    if (cVar3.f16588c) {
                        this.f3376b = cVar3;
                        return cVar3;
                    }
                }
            }
        }
        SpinnerStyle cVar4 = SpinnerStyle.f16580d;
        this.f3376b = cVar4;
        return cVar4;
    }

    @Override // tencent.p453nq.RefreshComponent
    public View getView() {
        View view = this.f3375a;
        return view == null ? this : view;
    }

    /* renamed from: h */
    public void mo4476h(RefreshLayout fVar, RefreshState bVar, RefreshState bVar2) {
        RefreshComponent aVar = this.f3377c;
        if (aVar != null && aVar != this) {
            if ((this instanceof RefreshFooter) && (aVar instanceof RefreshHeader)) {
                if (bVar.isFooter) {
                    bVar = bVar.m5287b();
                }
                if (bVar2.isFooter) {
                    bVar2 = bVar2.m5287b();
                }
            } else if ((this instanceof RefreshHeader) && (aVar instanceof RefreshFooter)) {
                if (bVar.isHeader) {
                    bVar = bVar.m5288a();
                }
                if (bVar2.isHeader) {
                    bVar2 = bVar2.m5288a();
                }
            }
            RefreshComponent aVar2 = this.f3377c;
            if (aVar2 != null) {
                aVar2.mo4476h(fVar, bVar, bVar2);
            }
        }
    }

    /* renamed from: i */
    public void mo6705i(RefreshLayout fVar, int i, int i2) {
        RefreshComponent aVar = this.f3377c;
        if (aVar != null && aVar != this) {
            aVar.mo6705i(fVar, i, i2);
        }
    }

    public void setPrimaryColors(int... iArr) {
        RefreshComponent aVar = this.f3377c;
        if (aVar != null && aVar != this) {
            aVar.setPrimaryColors(iArr);
        }
    }

    public SimpleComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
