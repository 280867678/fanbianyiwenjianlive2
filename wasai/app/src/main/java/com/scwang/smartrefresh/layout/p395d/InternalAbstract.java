package com.scwang.smartrefresh.layout.p395d;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshInternal;
import com.scwang.smartrefresh.layout.p392a.RefreshKernel;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p393b.RefreshState;
import com.scwang.smartrefresh.layout.p393b.SpinnerStyle;

/* renamed from: com.scwang.smartrefresh.layout.d.b */
/* loaded from: classes.dex */
public abstract class InternalAbstract extends RelativeLayout implements RefreshInternal {

    /* renamed from: v */
    protected View f17741v;

    /* renamed from: w */
    protected SpinnerStyle f17742w;

    /* renamed from: x */
    protected RefreshInternal f17743x;

    /* JADX INFO: Access modifiers changed from: protected */
    public InternalAbstract(View view) {
        this(view, view instanceof RefreshInternal ? (RefreshInternal) view : null);
    }

    protected InternalAbstract(View view, RefreshInternal gVar) {
        super(view.getContext(), null, 0);
        this.f17741v = view;
        this.f17743x = gVar;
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

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    public View getView() {
        View view = this.f17741v;
        return view == null ? this : view;
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public int mo6459a(RefreshLayout iVar, boolean z) {
        RefreshInternal gVar = this.f17743x;
        if (gVar == null || gVar == this) {
            return 0;
        }
        return gVar.mo6459a(iVar, z);
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        RefreshInternal gVar = this.f17743x;
        if (gVar != null && gVar != this) {
            gVar.setPrimaryColors(iArr);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    public SpinnerStyle getSpinnerStyle() {
        SpinnerStyle cVar = this.f17742w;
        if (cVar != null) {
            return cVar;
        }
        RefreshInternal gVar = this.f17743x;
        if (gVar != null && gVar != this) {
            return gVar.getSpinnerStyle();
        }
        View view = this.f17741v;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.C3786c) {
                this.f17742w = ((SmartRefreshLayout.C3786c) layoutParams).f17681b;
                SpinnerStyle cVar2 = this.f17742w;
                if (cVar2 != null) {
                    return cVar2;
                }
            }
            if (layoutParams != null && (layoutParams.height == 0 || layoutParams.height == -1)) {
                SpinnerStyle cVar3 = SpinnerStyle.Scale;
                this.f17742w = cVar3;
                return cVar3;
            }
        }
        SpinnerStyle cVar4 = SpinnerStyle.Translate;
        this.f17742w = cVar4;
        return cVar4;
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public void mo6503a(RefreshKernel hVar, int i, int i2) {
        RefreshInternal gVar = this.f17743x;
        if (gVar == null || gVar == this) {
            View view = this.f17741v;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.C3786c) {
                    hVar.mo6533a(this, ((SmartRefreshLayout.C3786c) layoutParams).f17680a);
                    return;
                }
                return;
            }
            return;
        }
        gVar.mo6503a(hVar, i, i2);
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public boolean mo6466a() {
        RefreshInternal gVar = this.f17743x;
        return (gVar == null || gVar == this || !gVar.mo6466a()) ? false : true;
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public void mo6465a(float f, int i, int i2) {
        RefreshInternal gVar = this.f17743x;
        if (gVar != null && gVar != this) {
            gVar.mo6465a(f, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public void mo6458a(boolean z, float f, int i, int i2, int i3) {
        RefreshInternal gVar = this.f17743x;
        if (gVar != null && gVar != this) {
            gVar.mo6458a(z, f, i, i2, i3);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public void mo6461a(RefreshLayout iVar, int i, int i2) {
        RefreshInternal gVar = this.f17743x;
        if (gVar != null && gVar != this) {
            gVar.mo6461a(iVar, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: b */
    public void mo6470b(RefreshLayout iVar, int i, int i2) {
        RefreshInternal gVar = this.f17743x;
        if (gVar != null && gVar != this) {
            gVar.mo6470b(iVar, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p396e.OnStateChangedListener
    /* renamed from: a */
    public void mo6460a(RefreshLayout iVar, RefreshState bVar, RefreshState bVar2) {
        RefreshInternal gVar = this.f17743x;
        if (gVar != null && gVar != this) {
            gVar.mo6460a(iVar, bVar, bVar2);
        }
    }
}
