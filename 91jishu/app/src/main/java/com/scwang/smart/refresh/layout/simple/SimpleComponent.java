package com.scwang.smart.refresh.layout.simple;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6185a;
import com.scwang.smart.refresh.layout.p351a.AbstractC6187c;
import com.scwang.smart.refresh.layout.p351a.AbstractC6188d;
import com.scwang.smart.refresh.layout.p351a.AbstractC6189e;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p352b.C6193c;
import com.scwang.smart.refresh.layout.p352b.EnumC6192b;

/* loaded from: classes.dex */
public abstract class SimpleComponent extends RelativeLayout implements AbstractC6185a {

    /* renamed from: a */
    protected View f25117a;

    /* renamed from: b */
    protected C6193c f25118b;

    /* renamed from: c */
    protected AbstractC6185a f25119c;

    public SimpleComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public SimpleComponent(View view) {
        this(view, view instanceof AbstractC6185a ? (AbstractC6185a) view : null);
    }

    protected SimpleComponent(View view, AbstractC6185a abstractC6185a) {
        super(view.getContext(), null, 0);
        this.f25117a = view;
        this.f25119c = abstractC6185a;
        if (!(this instanceof AbstractC6187c) || !(abstractC6185a instanceof AbstractC6188d) || abstractC6185a.getSpinnerStyle() != C6193c.f25062e) {
            if (!(this instanceof AbstractC6188d)) {
                return;
            }
            AbstractC6185a abstractC6185a2 = this.f25119c;
            if (!(abstractC6185a2 instanceof AbstractC6187c) || abstractC6185a2.getSpinnerStyle() != C6193c.f25062e) {
                return;
            }
        }
        abstractC6185a.getView().setScaleY(-1.0f);
    }

    /* renamed from: a */
    public void mo5075a(AbstractC6190f abstractC6190f, int i, int i2) {
        AbstractC6185a abstractC6185a = this.f25119c;
        if (abstractC6185a == null || abstractC6185a == this) {
            return;
        }
        abstractC6185a.mo5075a(abstractC6190f, i, i2);
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: b */
    public boolean mo5074b(boolean z) {
        AbstractC6185a abstractC6185a = this.f25119c;
        return (abstractC6185a instanceof AbstractC6187c) && ((AbstractC6187c) abstractC6185a).mo5074b(z);
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: d */
    public void mo5073d(float f, int i, int i2) {
        AbstractC6185a abstractC6185a = this.f25119c;
        if (abstractC6185a == null || abstractC6185a == this) {
            return;
        }
        abstractC6185a.mo5073d(f, i, i2);
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: e */
    public boolean mo5072e() {
        AbstractC6185a abstractC6185a = this.f25119c;
        return (abstractC6185a == null || abstractC6185a == this || !abstractC6185a.mo5072e()) ? false : true;
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof AbstractC6185a) && getView() == ((AbstractC6185a) obj).getView();
        }
        return true;
    }

    /* renamed from: g */
    public int mo5071g(AbstractC6190f abstractC6190f, boolean z) {
        AbstractC6185a abstractC6185a = this.f25119c;
        if (abstractC6185a == null || abstractC6185a == this) {
            return 0;
        }
        return abstractC6185a.mo5071g(abstractC6190f, z);
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    public C6193c getSpinnerStyle() {
        int i;
        C6193c[] c6193cArr;
        C6193c c6193c = this.f25118b;
        if (c6193c != null) {
            return c6193c;
        }
        AbstractC6185a abstractC6185a = this.f25119c;
        if (abstractC6185a != null && abstractC6185a != this) {
            return abstractC6185a.getSpinnerStyle();
        }
        View view = this.f25117a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.C6183l) {
                C6193c c6193c2 = ((SmartRefreshLayout.C6183l) layoutParams).f25041b;
                this.f25118b = c6193c2;
                if (c6193c2 != null) {
                    return c6193c2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (C6193c c6193c3 : C6193c.f25063f) {
                    if (c6193c3.f25066i) {
                        this.f25118b = c6193c3;
                        return c6193c3;
                    }
                }
            }
        }
        C6193c c6193c4 = C6193c.f25058a;
        this.f25118b = c6193c4;
        return c6193c4;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    public View getView() {
        View view = this.f25117a;
        return view == null ? this : view;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: i */
    public void mo5070i(boolean z, float f, int i, int i2, int i3) {
        AbstractC6185a abstractC6185a = this.f25119c;
        if (abstractC6185a == null || abstractC6185a == this) {
            return;
        }
        abstractC6185a.mo5070i(z, f, i, i2, i3);
    }

    /* renamed from: j */
    public void mo5069j(AbstractC6189e abstractC6189e, int i, int i2) {
        AbstractC6185a abstractC6185a = this.f25119c;
        if (abstractC6185a != null && abstractC6185a != this) {
            abstractC6185a.mo5069j(abstractC6189e, i, i2);
            return;
        }
        View view = this.f25117a;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof SmartRefreshLayout.C6183l)) {
            return;
        }
        abstractC6189e.mo5106e(this, ((SmartRefreshLayout.C6183l) layoutParams).f25040a);
    }

    /* renamed from: n */
    public void mo5068n(AbstractC6190f abstractC6190f, EnumC6192b enumC6192b, EnumC6192b enumC6192b2) {
        AbstractC6185a abstractC6185a = this.f25119c;
        if (abstractC6185a == null || abstractC6185a == this) {
            return;
        }
        if ((this instanceof AbstractC6187c) && (abstractC6185a instanceof AbstractC6188d)) {
            if (enumC6192b.isFooter) {
                enumC6192b = enumC6192b.toHeader();
            }
            if (enumC6192b2.isFooter) {
                enumC6192b2 = enumC6192b2.toHeader();
            }
        } else if ((this instanceof AbstractC6188d) && (abstractC6185a instanceof AbstractC6187c)) {
            if (enumC6192b.isHeader) {
                enumC6192b = enumC6192b.toFooter();
            }
            if (enumC6192b2.isHeader) {
                enumC6192b2 = enumC6192b2.toFooter();
            }
        }
        AbstractC6185a abstractC6185a2 = this.f25119c;
        if (abstractC6185a2 == null) {
            return;
        }
        abstractC6185a2.mo5068n(abstractC6190f, enumC6192b, enumC6192b2);
    }

    /* renamed from: o */
    public void mo5067o(AbstractC6190f abstractC6190f, int i, int i2) {
        AbstractC6185a abstractC6185a = this.f25119c;
        if (abstractC6185a == null || abstractC6185a == this) {
            return;
        }
        abstractC6185a.mo5067o(abstractC6190f, i, i2);
    }

    public void setPrimaryColors(int... iArr) {
        AbstractC6185a abstractC6185a = this.f25119c;
        if (abstractC6185a == null || abstractC6185a == this) {
            return;
        }
        abstractC6185a.setPrimaryColors(iArr);
    }
}
