package com.scwang.smart.refresh.layout.simple;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6158a;
import com.scwang.smart.refresh.layout.p352a.AbstractC6160c;
import com.scwang.smart.refresh.layout.p352a.AbstractC6161d;
import com.scwang.smart.refresh.layout.p352a.AbstractC6162e;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p353b.C6166c;
import com.scwang.smart.refresh.layout.p353b.EnumC6165b;

/* loaded from: classes.dex */
public abstract class SimpleComponent extends RelativeLayout implements AbstractC6158a {

    /* renamed from: a */
    protected View f22965a;

    /* renamed from: b */
    protected C6166c f22966b;

    /* renamed from: c */
    protected AbstractC6158a f22967c;

    public SimpleComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public SimpleComponent(View view) {
        this(view, view instanceof AbstractC6158a ? (AbstractC6158a) view : null);
    }

    protected SimpleComponent(View view, AbstractC6158a abstractC6158a) {
        super(view.getContext(), null, 0);
        this.f22965a = view;
        this.f22967c = abstractC6158a;
        if (!(this instanceof AbstractC6160c) || !(abstractC6158a instanceof AbstractC6161d) || abstractC6158a.getSpinnerStyle() != C6166c.f22910e) {
            if (!(this instanceof AbstractC6161d)) {
                return;
            }
            AbstractC6158a abstractC6158a2 = this.f22967c;
            if (!(abstractC6158a2 instanceof AbstractC6160c) || abstractC6158a2.getSpinnerStyle() != C6166c.f22910e) {
                return;
            }
        }
        abstractC6158a.getView().setScaleY(-1.0f);
    }

    /* renamed from: a */
    public void mo12531a(AbstractC6163f abstractC6163f, int i, int i2) {
        AbstractC6158a abstractC6158a = this.f22967c;
        if (abstractC6158a == null || abstractC6158a == this) {
            return;
        }
        abstractC6158a.mo12531a(abstractC6163f, i, i2);
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: b */
    public boolean mo22339b(boolean z) {
        AbstractC6158a abstractC6158a = this.f22967c;
        return (abstractC6158a instanceof AbstractC6160c) && ((AbstractC6160c) abstractC6158a).mo22339b(z);
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: d */
    public void mo12532d(float f, int i, int i2) {
        AbstractC6158a abstractC6158a = this.f22967c;
        if (abstractC6158a == null || abstractC6158a == this) {
            return;
        }
        abstractC6158a.mo12532d(f, i, i2);
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: e */
    public boolean mo12533e() {
        AbstractC6158a abstractC6158a = this.f22967c;
        return (abstractC6158a == null || abstractC6158a == this || !abstractC6158a.mo12533e()) ? false : true;
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return (obj instanceof AbstractC6158a) && getView() == ((AbstractC6158a) obj).getView();
        }
        return true;
    }

    /* renamed from: g */
    public int mo12534g(AbstractC6163f abstractC6163f, boolean z) {
        AbstractC6158a abstractC6158a = this.f22967c;
        if (abstractC6158a == null || abstractC6158a == this) {
            return 0;
        }
        return abstractC6158a.mo12534g(abstractC6163f, z);
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    public C6166c getSpinnerStyle() {
        int i;
        C6166c[] c6166cArr;
        C6166c c6166c = this.f22966b;
        if (c6166c != null) {
            return c6166c;
        }
        AbstractC6158a abstractC6158a = this.f22967c;
        if (abstractC6158a != null && abstractC6158a != this) {
            return abstractC6158a.getSpinnerStyle();
        }
        View view = this.f22965a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.C6156l) {
                C6166c c6166c2 = ((SmartRefreshLayout.C6156l) layoutParams).f22889b;
                this.f22966b = c6166c2;
                if (c6166c2 != null) {
                    return c6166c2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (C6166c c6166c3 : C6166c.f22911f) {
                    if (c6166c3.f22914i) {
                        this.f22966b = c6166c3;
                        return c6166c3;
                    }
                }
            }
        }
        C6166c c6166c4 = C6166c.f22906a;
        this.f22966b = c6166c4;
        return c6166c4;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    public View getView() {
        View view = this.f22965a;
        return view == null ? this : view;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: i */
    public void mo12537i(boolean z, float f, int i, int i2, int i3) {
        AbstractC6158a abstractC6158a = this.f22967c;
        if (abstractC6158a == null || abstractC6158a == this) {
            return;
        }
        abstractC6158a.mo12537i(z, f, i, i2, i3);
    }

    /* renamed from: j */
    public void mo12538j(AbstractC6162e abstractC6162e, int i, int i2) {
        AbstractC6158a abstractC6158a = this.f22967c;
        if (abstractC6158a != null && abstractC6158a != this) {
            abstractC6158a.mo12538j(abstractC6162e, i, i2);
            return;
        }
        View view = this.f22965a;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof SmartRefreshLayout.C6156l)) {
            return;
        }
        abstractC6162e.mo22416e(this, ((SmartRefreshLayout.C6156l) layoutParams).f22888a);
    }

    /* renamed from: n */
    public void mo12539n(AbstractC6163f abstractC6163f, EnumC6165b enumC6165b, EnumC6165b enumC6165b2) {
        AbstractC6158a abstractC6158a = this.f22967c;
        if (abstractC6158a == null || abstractC6158a == this) {
            return;
        }
        if ((this instanceof AbstractC6160c) && (abstractC6158a instanceof AbstractC6161d)) {
            if (enumC6165b.isFooter) {
                enumC6165b = enumC6165b.toHeader();
            }
            if (enumC6165b2.isFooter) {
                enumC6165b2 = enumC6165b2.toHeader();
            }
        } else if ((this instanceof AbstractC6161d) && (abstractC6158a instanceof AbstractC6160c)) {
            if (enumC6165b.isHeader) {
                enumC6165b = enumC6165b.toFooter();
            }
            if (enumC6165b2.isHeader) {
                enumC6165b2 = enumC6165b2.toFooter();
            }
        }
        AbstractC6158a abstractC6158a2 = this.f22967c;
        if (abstractC6158a2 == null) {
            return;
        }
        abstractC6158a2.mo12539n(abstractC6163f, enumC6165b, enumC6165b2);
    }

    /* renamed from: o */
    public void mo12540o(AbstractC6163f abstractC6163f, int i, int i2) {
        AbstractC6158a abstractC6158a = this.f22967c;
        if (abstractC6158a == null || abstractC6158a == this) {
            return;
        }
        abstractC6158a.mo12540o(abstractC6163f, i, i2);
    }

    public void setPrimaryColors(int... iArr) {
        AbstractC6158a abstractC6158a = this.f22967c;
        if (abstractC6158a == null || abstractC6158a == this) {
            return;
        }
        abstractC6158a.setPrimaryColors(iArr);
    }
}
