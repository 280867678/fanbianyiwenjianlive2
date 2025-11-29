package com.google.android.exoplayer2.util;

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

/* renamed from: com.google.android.exoplayer2.util.kr */
/* loaded from: classes3.dex */
public abstract class AbstractC1579kr extends RelativeLayout implements AbstractC1793qq {
    public View OooO0Oo;
    public AbstractC1793qq OooO0o;
    public C2084yq OooO0o0;

    public AbstractC1579kr(@NonNull View view) {
        this(view, view instanceof AbstractC1793qq ? (AbstractC1793qq) view : null);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    public void OooO00o(@NonNull AbstractC1974vq vqVar, int i, int i2) {
        AbstractC1793qq qqVar = this.OooO0o;
        if (qqVar != null && qqVar != this) {
            qqVar.OooO00o(vqVar, i, i2);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public boolean OooO0OO(boolean z) {
        AbstractC1793qq qqVar = this.OooO0o;
        return (qqVar instanceof AbstractC1866sq) && ((AbstractC1866sq) qqVar).OooO0OO(z);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    public void OooO0Oo(float f, int i, int i2) {
        AbstractC1793qq qqVar = this.OooO0o;
        if (qqVar != null && qqVar != this) {
            qqVar.OooO0Oo(f, i, i2);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    public boolean OooO0o() {
        AbstractC1793qq qqVar = this.OooO0o;
        return (qqVar == null || qqVar == this || !qqVar.OooO0o()) ? false : true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    public void OooOOO(boolean z, float f, int i, int i2, int i3) {
        AbstractC1793qq qqVar = this.OooO0o;
        if (qqVar != null && qqVar != this) {
            qqVar.OooOOO(z, f, i, i2, i3);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    public int OooOOO0(@NonNull AbstractC1974vq vqVar, boolean z) {
        AbstractC1793qq qqVar = this.OooO0o;
        if (qqVar == null || qqVar == this) {
            return 0;
        }
        return qqVar.OooOOO0(vqVar, z);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    public void OooOOOO(@NonNull AbstractC1937uq uqVar, int i, int i2) {
        AbstractC1793qq qqVar = this.OooO0o;
        if (qqVar == null || qqVar == this) {
            View view = this.OooO0Oo;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.OooOo) {
                    uqVar.OooO0o0(this, ((SmartRefreshLayout.OooOo) layoutParams).OooO00o);
                    return;
                }
                return;
            }
            return;
        }
        qqVar.OooOOOO(uqVar, i, i2);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1473hr
    public void OooOOOo(@NonNull AbstractC1974vq vqVar, @NonNull EnumC2047xq xqVar, @NonNull EnumC2047xq xqVar2) {
        AbstractC1793qq qqVar = this.OooO0o;
        if (qqVar != null && qqVar != this) {
            if ((this instanceof AbstractC1866sq) && (qqVar instanceof AbstractC1901tq)) {
                if (xqVar.OooO0o0) {
                    xqVar = xqVar.OooO0O0();
                }
                if (xqVar2.OooO0o0) {
                    xqVar2 = xqVar2.OooO0O0();
                }
            } else if ((this instanceof AbstractC1901tq) && (this.OooO0o instanceof AbstractC1866sq)) {
                if (xqVar.OooO0Oo) {
                    xqVar = xqVar.OooO00o();
                }
                if (xqVar2.OooO0Oo) {
                    xqVar2 = xqVar2.OooO00o();
                }
            }
            AbstractC1793qq qqVar2 = this.OooO0o;
            if (qqVar2 != null) {
                qqVar2.OooOOOo(vqVar, xqVar, xqVar2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    public void OooOOo0(@NonNull AbstractC1974vq vqVar, int i, int i2) {
        AbstractC1793qq qqVar = this.OooO0o;
        if (qqVar != null && qqVar != this) {
            qqVar.OooOOo0(vqVar, i, i2);
        }
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof AbstractC1793qq) && getView() == ((AbstractC1793qq) obj).getView();
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    @NonNull
    public C2084yq getSpinnerStyle() {
        int i;
        C2084yq[] yqVarArr;
        C2084yq yqVar = this.OooO0o0;
        if (yqVar != null) {
            return yqVar;
        }
        AbstractC1793qq qqVar = this.OooO0o;
        if (!(qqVar == null || qqVar == this)) {
            return qqVar.getSpinnerStyle();
        }
        View view = this.OooO0Oo;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.OooOo) {
                C2084yq yqVar2 = ((SmartRefreshLayout.OooOo) layoutParams).OooO0O0;
                this.OooO0o0 = yqVar2;
                if (yqVar2 != null) {
                    return yqVar2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (C2084yq yqVar3 : C2084yq.OooO) {
                    if (yqVar3.OooO0OO) {
                        this.OooO0o0 = yqVar3;
                        return yqVar3;
                    }
                }
            }
        }
        C2084yq yqVar4 = C2084yq.OooO0Oo;
        this.OooO0o0 = yqVar4;
        return yqVar4;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    @NonNull
    public View getView() {
        View view = this.OooO0Oo;
        return view == null ? this : view;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1793qq
    public void setPrimaryColors(@ColorInt int... iArr) {
        AbstractC1793qq qqVar = this.OooO0o;
        if (qqVar != null && qqVar != this) {
            qqVar.setPrimaryColors(iArr);
        }
    }

    public AbstractC1579kr(@NonNull View view, @Nullable AbstractC1793qq qqVar) {
        super(view.getContext(), null, 0);
        this.OooO0Oo = view;
        this.OooO0o = qqVar;
        if ((this instanceof AbstractC1866sq) && (qqVar instanceof AbstractC1901tq) && qqVar.getSpinnerStyle() == C2084yq.OooO0oo) {
            qqVar.getView().setScaleY(-1.0f);
        } else if (this instanceof AbstractC1901tq) {
            AbstractC1793qq qqVar2 = this.OooO0o;
            if ((qqVar2 instanceof AbstractC1866sq) && qqVar2.getSpinnerStyle() == C2084yq.OooO0oo) {
                qqVar.getView().setScaleY(-1.0f);
            }
        }
    }

    public AbstractC1579kr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
