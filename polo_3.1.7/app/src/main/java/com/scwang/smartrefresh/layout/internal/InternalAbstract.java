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
import e.r.a.a.a.f;
import e.r.a.a.a.g;
import e.r.a.a.a.h;
import e.r.a.a.a.i;
import e.r.a.a.a.j;
import e.r.a.a.b.b;

/* loaded from: classes.dex */
public abstract class InternalAbstract extends RelativeLayout implements h {

    /* renamed from: b  reason: collision with root package name */
    public View f3027b;

    /* renamed from: c  reason: collision with root package name */
    public b f3028c;

    /* renamed from: d  reason: collision with root package name */
    public h f3029d;

    public InternalAbstract(@NonNull View view) {
        this(view, view instanceof h ? (h) view : null);
    }

    public int a(@NonNull j jVar, boolean z) {
        h hVar = this.f3029d;
        if (hVar == null || hVar == this) {
            return 0;
        }
        return hVar.a(jVar, z);
    }

    public void b(@NonNull j jVar, int i2, int i3) {
        h hVar = this.f3029d;
        if (hVar != null && hVar != this) {
            hVar.b(jVar, i2, i3);
        }
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof h) && getView() == ((h) obj).getView();
        }
        return true;
    }

    @Override // e.r.a.a.a.h
    @NonNull
    public b getSpinnerStyle() {
        int i2;
        b[] bVarArr;
        b bVar = this.f3028c;
        if (bVar != null) {
            return bVar;
        }
        h hVar = this.f3029d;
        if (!(hVar == null || hVar == this)) {
            return hVar.getSpinnerStyle();
        }
        View view = this.f3027b;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                this.f3028c = ((SmartRefreshLayout.LayoutParams) layoutParams).f2960b;
                b bVar2 = this.f3028c;
                if (bVar2 != null) {
                    return bVar2;
                }
            }
            if (layoutParams != null && ((i2 = layoutParams.height) == 0 || i2 == -1)) {
                for (b bVar3 : b.f11626i) {
                    if (bVar3.f11629c) {
                        this.f3028c = bVar3;
                        return bVar3;
                    }
                }
            }
        }
        b bVar4 = b.f11621d;
        this.f3028c = bVar4;
        return bVar4;
    }

    @Override // e.r.a.a.a.h
    @NonNull
    public View getView() {
        View view = this.f3027b;
        return view == null ? this : view;
    }

    public boolean isSupportHorizontalDrag() {
        h hVar = this.f3029d;
        return (hVar == null || hVar == this || !hVar.isSupportHorizontalDrag()) ? false : true;
    }

    public void onHorizontalDrag(float f2, int i2, int i3) {
        h hVar = this.f3029d;
        if (hVar != null && hVar != this) {
            hVar.onHorizontalDrag(f2, i2, i3);
        }
    }

    public void onMoving(boolean z, float f2, int i2, int i3, int i4) {
        h hVar = this.f3029d;
        if (hVar != null && hVar != this) {
            hVar.onMoving(z, f2, i2, i3, i4);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public boolean setNoMoreData(boolean z) {
        h hVar = this.f3029d;
        return (hVar instanceof f) && ((f) hVar).setNoMoreData(z);
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        h hVar = this.f3029d;
        if (hVar != null && hVar != this) {
            hVar.setPrimaryColors(iArr);
        }
    }

    public InternalAbstract(@NonNull View view, @Nullable h hVar) {
        super(view.getContext(), null, 0);
        this.f3027b = view;
        this.f3029d = hVar;
        if (this instanceof RefreshFooterWrapper) {
            h hVar2 = this.f3029d;
            if ((hVar2 instanceof g) && hVar2.getSpinnerStyle() == b.f11625h) {
                hVar.getView().setScaleY(-1.0f);
                return;
            }
        }
        if (this instanceof RefreshHeaderWrapper) {
            h hVar3 = this.f3029d;
            if ((hVar3 instanceof f) && hVar3.getSpinnerStyle() == b.f11625h) {
                hVar.getView().setScaleY(-1.0f);
            }
        }
    }

    public void a(@NonNull i iVar, int i2, int i3) {
        h hVar = this.f3029d;
        if (hVar == null || hVar == this) {
            View view = this.f3027b;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                    iVar.a(this, ((SmartRefreshLayout.LayoutParams) layoutParams).f2959a);
                    return;
                }
                return;
            }
            return;
        }
        hVar.a(iVar, i2, i3);
    }

    public InternalAbstract(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public void a(@NonNull j jVar, int i2, int i3) {
        h hVar = this.f3029d;
        if (hVar != null && hVar != this) {
            hVar.a(jVar, i2, i3);
        }
    }

    public void a(@NonNull j jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        h hVar = this.f3029d;
        if (hVar != null && hVar != this) {
            if ((this instanceof RefreshFooterWrapper) && (hVar instanceof g)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof RefreshHeaderWrapper) && (this.f3029d instanceof f)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            h hVar2 = this.f3029d;
            if (hVar2 != null) {
                hVar2.a(jVar, refreshState, refreshState2);
            }
        }
    }
}
