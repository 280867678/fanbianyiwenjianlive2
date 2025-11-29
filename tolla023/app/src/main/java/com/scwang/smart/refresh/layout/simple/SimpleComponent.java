package com.scwang.smart.refresh.layout.simple;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6527a;
import com.scwang.smart.refresh.layout.p356a.AbstractC6529c;
import com.scwang.smart.refresh.layout.p356a.AbstractC6530d;
import com.scwang.smart.refresh.layout.p356a.AbstractC6531e;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p357b.C6535c;
import com.scwang.smart.refresh.layout.p357b.EnumC6534b;

/* loaded from: classes.dex */
public abstract class SimpleComponent extends RelativeLayout implements AbstractC6527a {

    /* renamed from: a */
    protected View f25875a;

    /* renamed from: b */
    protected C6535c f25876b;

    /* renamed from: c */
    protected AbstractC6527a f25877c;

    public SimpleComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public SimpleComponent(View view) {
        this(view, view instanceof AbstractC6527a ? (AbstractC6527a) view : null);
    }

    protected SimpleComponent(View view, AbstractC6527a abstractC6527a) {
        super(view.getContext(), null, 0);
        this.f25875a = view;
        this.f25877c = abstractC6527a;
        if (!(this instanceof AbstractC6529c) || !(abstractC6527a instanceof AbstractC6530d) || abstractC6527a.getSpinnerStyle() != C6535c.f25820e) {
            if (!(this instanceof AbstractC6530d)) {
                return;
            }
            AbstractC6527a abstractC6527a2 = this.f25877c;
            if (!(abstractC6527a2 instanceof AbstractC6529c) || abstractC6527a2.getSpinnerStyle() != C6535c.f25820e) {
                return;
            }
        }
        abstractC6527a.getView().setScaleY(-1.0f);
    }

    /* renamed from: a */
    public void mo5202a(AbstractC6532f abstractC6532f, int i, int i2) {
        AbstractC6527a abstractC6527a = this.f25877c;
        if (abstractC6527a == null || abstractC6527a == this) {
            return;
        }
        abstractC6527a.mo5202a(abstractC6532f, i, i2);
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: b */
    public boolean mo5201b(boolean z) {
        AbstractC6527a abstractC6527a = this.f25877c;
        return (abstractC6527a instanceof AbstractC6529c) && ((AbstractC6529c) abstractC6527a).mo5201b(z);
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: c */
    public void mo5200c(float f, int i, int i2) {
        AbstractC6527a abstractC6527a = this.f25877c;
        if (abstractC6527a == null || abstractC6527a == this) {
            return;
        }
        abstractC6527a.mo5200c(f, i, i2);
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: d */
    public boolean mo5199d() {
        AbstractC6527a abstractC6527a = this.f25877c;
        return (abstractC6527a == null || abstractC6527a == this || !abstractC6527a.mo5199d()) ? false : true;
    }

    /* renamed from: e */
    public int mo5198e(AbstractC6532f abstractC6532f, boolean z) {
        AbstractC6527a abstractC6527a = this.f25877c;
        if (abstractC6527a == null || abstractC6527a == this) {
            return 0;
        }
        return abstractC6527a.mo5198e(abstractC6532f, z);
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof AbstractC6527a) && getView() == ((AbstractC6527a) obj).getView();
        }
        return true;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: f */
    public void mo5197f(boolean z, float f, int i, int i2, int i3) {
        AbstractC6527a abstractC6527a = this.f25877c;
        if (abstractC6527a == null || abstractC6527a == this) {
            return;
        }
        abstractC6527a.mo5197f(z, f, i, i2, i3);
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    public C6535c getSpinnerStyle() {
        int i;
        C6535c[] c6535cArr;
        C6535c c6535c = this.f25876b;
        if (c6535c != null) {
            return c6535c;
        }
        AbstractC6527a abstractC6527a = this.f25877c;
        if (abstractC6527a != null && abstractC6527a != this) {
            return abstractC6527a.getSpinnerStyle();
        }
        View view = this.f25875a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.C6525l) {
                C6535c c6535c2 = ((SmartRefreshLayout.C6525l) layoutParams).f25799b;
                this.f25876b = c6535c2;
                if (c6535c2 != null) {
                    return c6535c2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (C6535c c6535c3 : C6535c.f25821f) {
                    if (c6535c3.f25824i) {
                        this.f25876b = c6535c3;
                        return c6535c3;
                    }
                }
            }
        }
        C6535c c6535c4 = C6535c.f25816a;
        this.f25876b = c6535c4;
        return c6535c4;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    public View getView() {
        View view = this.f25875a;
        return view == null ? this : view;
    }

    /* renamed from: h */
    public void mo5196h(AbstractC6531e abstractC6531e, int i, int i2) {
        AbstractC6527a abstractC6527a = this.f25877c;
        if (abstractC6527a != null && abstractC6527a != this) {
            abstractC6527a.mo5196h(abstractC6531e, i, i2);
            return;
        }
        View view = this.f25875a;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof SmartRefreshLayout.C6525l)) {
            return;
        }
        abstractC6531e.mo5233e(this, ((SmartRefreshLayout.C6525l) layoutParams).f25798a);
    }

    /* renamed from: i */
    public void mo5195i(AbstractC6532f abstractC6532f, EnumC6534b enumC6534b, EnumC6534b enumC6534b2) {
        AbstractC6527a abstractC6527a = this.f25877c;
        if (abstractC6527a == null || abstractC6527a == this) {
            return;
        }
        if ((this instanceof AbstractC6529c) && (abstractC6527a instanceof AbstractC6530d)) {
            if (enumC6534b.isFooter) {
                enumC6534b = enumC6534b.toHeader();
            }
            if (enumC6534b2.isFooter) {
                enumC6534b2 = enumC6534b2.toHeader();
            }
        } else if ((this instanceof AbstractC6530d) && (abstractC6527a instanceof AbstractC6529c)) {
            if (enumC6534b.isHeader) {
                enumC6534b = enumC6534b.toFooter();
            }
            if (enumC6534b2.isHeader) {
                enumC6534b2 = enumC6534b2.toFooter();
            }
        }
        AbstractC6527a abstractC6527a2 = this.f25877c;
        if (abstractC6527a2 == null) {
            return;
        }
        abstractC6527a2.mo5195i(abstractC6532f, enumC6534b, enumC6534b2);
    }

    /* renamed from: j */
    public void mo5194j(AbstractC6532f abstractC6532f, int i, int i2) {
        AbstractC6527a abstractC6527a = this.f25877c;
        if (abstractC6527a == null || abstractC6527a == this) {
            return;
        }
        abstractC6527a.mo5194j(abstractC6532f, i, i2);
    }

    public void setPrimaryColors(int... iArr) {
        AbstractC6527a abstractC6527a = this.f25877c;
        if (abstractC6527a == null || abstractC6527a == this) {
            return;
        }
        abstractC6527a.setPrimaryColors(iArr);
    }
}
