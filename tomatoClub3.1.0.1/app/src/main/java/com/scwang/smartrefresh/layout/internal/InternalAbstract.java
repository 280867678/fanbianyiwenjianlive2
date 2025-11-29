package com.scwang.smartrefresh.layout.internal;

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
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper;

/* loaded from: classes2.dex */
public abstract class InternalAbstract extends RelativeLayout implements wm {
    protected View a;
    protected SpinnerStyle b;
    protected wm c;

    /* JADX INFO: Access modifiers changed from: protected */
    public InternalAbstract(@NonNull View view) {
        this(view, view instanceof wm ? (wm) view : null);
    }

    public int a(@NonNull ym ymVar, boolean z) {
        wm wmVar = this.c;
        if (wmVar == null || wmVar == this) {
            return 0;
        }
        return wmVar.a(ymVar, z);
    }

    public void b(@NonNull ym ymVar, int i, int i2) {
        wm wmVar = this.c;
        if (wmVar != null && wmVar != this) {
            wmVar.b(ymVar, i, i2);
        }
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof wm) && getView() == ((wm) obj).getView();
        }
        return true;
    }

    @Override // defpackage.wm
    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        int i;
        SpinnerStyle spinnerStyle = this.b;
        if (spinnerStyle != null) {
            return spinnerStyle;
        }
        wm wmVar = this.c;
        if (wmVar != null && wmVar != this) {
            return wmVar.getSpinnerStyle();
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                this.b = ((SmartRefreshLayout.LayoutParams) layoutParams).b;
                SpinnerStyle spinnerStyle2 = this.b;
                if (spinnerStyle2 != null) {
                    return spinnerStyle2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                SpinnerStyle spinnerStyle3 = SpinnerStyle.Scale;
                this.b = spinnerStyle3;
                return spinnerStyle3;
            }
        }
        SpinnerStyle spinnerStyle4 = SpinnerStyle.Translate;
        this.b = spinnerStyle4;
        return spinnerStyle4;
    }

    @Override // defpackage.wm
    @NonNull
    public View getView() {
        View view = this.a;
        return view == null ? this : view;
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        wm wmVar = this.c;
        if (wmVar != null && wmVar != this) {
            wmVar.setPrimaryColors(iArr);
        }
    }

    protected InternalAbstract(@NonNull View view, @Nullable wm wmVar) {
        super(view.getContext(), null, 0);
        this.a = view;
        this.c = wmVar;
    }

    public void a(@NonNull xm xmVar, int i, int i2) {
        wm wmVar = this.c;
        if (wmVar == null || wmVar == this) {
            View view = this.a;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                    xmVar.a(this, ((SmartRefreshLayout.LayoutParams) layoutParams).a);
                    return;
                }
                return;
            }
            return;
        }
        wmVar.a(xmVar, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public InternalAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public boolean a() {
        wm wmVar = this.c;
        return (wmVar == null || wmVar == this || !wmVar.a()) ? false : true;
    }

    public void a(float f, int i, int i2) {
        wm wmVar = this.c;
        if (wmVar != null && wmVar != this) {
            wmVar.a(f, i, i2);
        }
    }

    public void a(boolean z, float f, int i, int i2, int i3) {
        wm wmVar = this.c;
        if (wmVar != null && wmVar != this) {
            wmVar.a(z, f, i, i2, i3);
        }
    }

    public void a(@NonNull ym ymVar, int i, int i2) {
        wm wmVar = this.c;
        if (wmVar != null && wmVar != this) {
            wmVar.a(ymVar, i, i2);
        }
    }

    public void a(@NonNull ym ymVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        wm wmVar = this.c;
        if (wmVar != null && wmVar != this) {
            if ((this instanceof RefreshFooterWrapper) && (wmVar instanceof vm)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof RefreshHeaderWrapper) && (this.c instanceof um)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            wm wmVar2 = this.c;
            if (wmVar2 != null) {
                wmVar2.a(ymVar, refreshState, refreshState2);
            }
        }
    }
}
