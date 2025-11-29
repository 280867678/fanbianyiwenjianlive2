package com.scwang.smartrefresh.layout.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper;
import com.scwang.smartrefresh.layout.p316a.AbstractC11532f;
import com.scwang.smartrefresh.layout.p316a.AbstractC11533g;
import com.scwang.smartrefresh.layout.p316a.AbstractC11534h;
import com.scwang.smartrefresh.layout.p316a.AbstractC11535i;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;

/* loaded from: classes4.dex */
public abstract class InternalAbstract extends RelativeLayout implements AbstractC11534h {

    /* renamed from: B */
    protected View f39634B;

    /* renamed from: C */
    protected C11549b f39635C;

    /* renamed from: D */
    protected AbstractC11534h f39636D;

    /* JADX INFO: Access modifiers changed from: protected */
    public InternalAbstract(@AbstractC0208af View view) {
        this(view, view instanceof AbstractC11534h ? (AbstractC11534h) view : null);
    }

    protected InternalAbstract(@AbstractC0208af View view, @AbstractC0209ag AbstractC11534h hVar) {
        super(view.getContext(), null, 0);
        this.f39634B = view;
        this.f39636D = hVar;
        if (this instanceof RefreshFooterWrapper) {
            AbstractC11534h hVar2 = this.f39636D;
            if ((hVar2 instanceof AbstractC11533g) && hVar2.getSpinnerStyle() == C11549b.f39522e) {
                hVar.getView().setScaleY(-1.0f);
                return;
            }
        }
        if (this instanceof RefreshHeaderWrapper) {
            AbstractC11534h hVar3 = this.f39636D;
            if ((hVar3 instanceof AbstractC11532f) && hVar3.getSpinnerStyle() == C11549b.f39522e) {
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
            return (obj instanceof AbstractC11534h) && getView() == ((AbstractC11534h) obj).getView();
        }
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    @AbstractC0208af
    public View getView() {
        View view = this.f39634B;
        return view == null ? this : view;
    }

    /* renamed from: a */
    public int mo33246a(@AbstractC0208af AbstractC11536j jVar, boolean z) {
        AbstractC11534h hVar = this.f39636D;
        if (hVar == null || hVar == this) {
            return 0;
        }
        return hVar.mo33246a(jVar, z);
    }

    public void setPrimaryColors(@AbstractC0237k int... iArr) {
        AbstractC11534h hVar = this.f39636D;
        if (hVar != null && hVar != this) {
            hVar.setPrimaryColors(iArr);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    @AbstractC0208af
    public C11549b getSpinnerStyle() {
        C11549b[] bVarArr;
        C11549b bVar = this.f39635C;
        if (bVar != null) {
            return bVar;
        }
        AbstractC11534h hVar = this.f39636D;
        if (!(hVar == null || hVar == this)) {
            return hVar.getSpinnerStyle();
        }
        View view = this.f39634B;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                this.f39635C = ((SmartRefreshLayout.LayoutParams) layoutParams).f39470b;
                C11549b bVar2 = this.f39635C;
                if (bVar2 != null) {
                    return bVar2;
                }
            }
            if (layoutParams != null && (layoutParams.height == 0 || layoutParams.height == -1)) {
                for (C11549b bVar3 : C11549b.f39523f) {
                    if (bVar3.f39526i) {
                        this.f39635C = bVar3;
                        return bVar3;
                    }
                }
            }
        }
        C11549b bVar4 = C11549b.f39518a;
        this.f39635C = bVar4;
        return bVar4;
    }

    /* renamed from: a */
    public void mo33248a(@AbstractC0208af AbstractC11535i iVar, int i, int i2) {
        AbstractC11534h hVar = this.f39636D;
        if (hVar == null || hVar == this) {
            View view = this.f39634B;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                    iVar.mo33395a(this, ((SmartRefreshLayout.LayoutParams) layoutParams).f39469a);
                    return;
                }
                return;
            }
            return;
        }
        hVar.mo33248a(iVar, i, i2);
    }

    /* renamed from: a */
    public boolean mo33254a() {
        AbstractC11534h hVar = this.f39636D;
        return (hVar == null || hVar == this || !hVar.mo33254a()) ? false : true;
    }

    /* renamed from: a */
    public void mo33253a(float f, int i, int i2) {
        AbstractC11534h hVar = this.f39636D;
        if (hVar != null && hVar != this) {
            hVar.mo33253a(f, i, i2);
        }
    }

    /* renamed from: a */
    public void mo33250a(boolean z, float f, int i, int i2, int i3) {
        AbstractC11534h hVar = this.f39636D;
        if (hVar != null && hVar != this) {
            hVar.mo33250a(z, f, i, i2, i3);
        }
    }

    /* renamed from: a */
    public void mo33247a(@AbstractC0208af AbstractC11536j jVar, int i, int i2) {
        AbstractC11534h hVar = this.f39636D;
        if (hVar != null && hVar != this) {
            hVar.mo33247a(jVar, i, i2);
        }
    }

    /* renamed from: b */
    public void mo33241b(@AbstractC0208af AbstractC11536j jVar, int i, int i2) {
        AbstractC11534h hVar = this.f39636D;
        if (hVar != null && hVar != this) {
            hVar.mo33241b(jVar, i, i2);
        }
    }

    /* renamed from: a */
    public void mo33252a(@AbstractC0208af AbstractC11536j jVar, @AbstractC0208af RefreshState refreshState, @AbstractC0208af RefreshState refreshState2) {
        AbstractC11534h hVar = this.f39636D;
        if (hVar != null && hVar != this) {
            if ((this instanceof RefreshFooterWrapper) && (hVar instanceof AbstractC11533g)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof RefreshHeaderWrapper) && (this.f39636D instanceof AbstractC11532f)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            AbstractC11534h hVar2 = this.f39636D;
            if (hVar2 != null) {
                hVar2.mo33252a(jVar, refreshState, refreshState2);
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: a */
    public boolean mo33251a(boolean z) {
        AbstractC11534h hVar = this.f39636D;
        return (hVar instanceof AbstractC11532f) && ((AbstractC11532f) hVar).mo33251a(z);
    }
}
