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
import com.scwang.smartrefresh.layout.b.f;
import com.scwang.smartrefresh.layout.b.g;
import com.scwang.smartrefresh.layout.b.h;
import com.scwang.smartrefresh.layout.b.i;
import com.scwang.smartrefresh.layout.b.j;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper;

/* loaded from: classes2.dex */
public abstract class InternalAbstract extends RelativeLayout implements h {
    protected View o0;
    protected SpinnerStyle p0;
    protected h q0;

    /* JADX INFO: Access modifiers changed from: protected */
    public InternalAbstract(@NonNull View view) {
        this(view, view instanceof h ? (h) view : null);
    }

    public int a(@NonNull j jVar, boolean z) {
        h hVar = this.q0;
        if (hVar == null || hVar == this) {
            return 0;
        }
        return hVar.a(jVar, z);
    }

    public void b(@NonNull j jVar, int i, int i2) {
        h hVar = this.q0;
        if (hVar != null && hVar != this) {
            hVar.b(jVar, i, i2);
        }
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof h) && getView() == ((h) obj).getView();
        }
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.b.h
    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        int i;
        SpinnerStyle spinnerStyle = this.p0;
        if (spinnerStyle != null) {
            return spinnerStyle;
        }
        h hVar = this.q0;
        if (hVar != null && hVar != this) {
            return hVar.getSpinnerStyle();
        }
        View view = this.o0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                this.p0 = ((SmartRefreshLayout.LayoutParams) layoutParams).f9419b;
                SpinnerStyle spinnerStyle2 = this.p0;
                if (spinnerStyle2 != null) {
                    return spinnerStyle2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                SpinnerStyle spinnerStyle3 = SpinnerStyle.Scale;
                this.p0 = spinnerStyle3;
                return spinnerStyle3;
            }
        }
        SpinnerStyle spinnerStyle4 = SpinnerStyle.Translate;
        this.p0 = spinnerStyle4;
        return spinnerStyle4;
    }

    @Override // com.scwang.smartrefresh.layout.b.h
    @NonNull
    public View getView() {
        View view = this.o0;
        return view == null ? this : view;
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        h hVar = this.q0;
        if (hVar != null && hVar != this) {
            hVar.setPrimaryColors(iArr);
        }
    }

    protected InternalAbstract(@NonNull View view, @Nullable h hVar) {
        super(view.getContext(), null, 0);
        this.o0 = view;
        this.q0 = hVar;
        if (this instanceof RefreshFooterWrapper) {
            h hVar2 = this.q0;
            if ((hVar2 instanceof g) && hVar2.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                hVar.getView().setScaleY(-1.0f);
                return;
            }
        }
        if (this instanceof RefreshHeaderWrapper) {
            h hVar3 = this.q0;
            if ((hVar3 instanceof f) && hVar3.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                hVar.getView().setScaleY(-1.0f);
            }
        }
    }

    public void a(@NonNull i iVar, int i, int i2) {
        h hVar = this.q0;
        if (hVar == null || hVar == this) {
            View view = this.o0;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                    iVar.a(this, ((SmartRefreshLayout.LayoutParams) layoutParams).f9418a);
                    return;
                }
                return;
            }
            return;
        }
        hVar.a(iVar, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public InternalAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public boolean a() {
        h hVar = this.q0;
        return (hVar == null || hVar == this || !hVar.a()) ? false : true;
    }

    public void a(float f, int i, int i2) {
        h hVar = this.q0;
        if (hVar != null && hVar != this) {
            hVar.a(f, i, i2);
        }
    }

    public void a(boolean z, float f, int i, int i2, int i3) {
        h hVar = this.q0;
        if (hVar != null && hVar != this) {
            hVar.a(z, f, i, i2, i3);
        }
    }

    public void a(@NonNull j jVar, int i, int i2) {
        h hVar = this.q0;
        if (hVar != null && hVar != this) {
            hVar.a(jVar, i, i2);
        }
    }

    public void a(@NonNull j jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        h hVar = this.q0;
        if (hVar != null && hVar != this) {
            if ((this instanceof RefreshFooterWrapper) && (hVar instanceof g)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof RefreshHeaderWrapper) && (this.q0 instanceof f)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            h hVar2 = this.q0;
            if (hVar2 != null) {
                hVar2.a(jVar, refreshState, refreshState2);
            }
        }
    }
}
