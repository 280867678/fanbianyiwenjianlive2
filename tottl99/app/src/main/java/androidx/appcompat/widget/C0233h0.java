package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.view.menu.C0104a;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.widget.Toolbar;
import p006b.p007a.C0845a;
import p006b.p007a.C0849e;
import p006b.p007a.C0850f;
import p006b.p007a.C0852h;
import p006b.p007a.C0854j;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p038l.C1067a0;
import p006b.p028g.p038l.C1076c0;
import p006b.p028g.p038l.C1132w;

/* renamed from: androidx.appcompat.widget.h0 */
/* loaded from: classes.dex */
public class C0233h0 implements AbstractC0256q {

    /* renamed from: a */
    Toolbar f1156a;

    /* renamed from: b */
    private int f1157b;

    /* renamed from: c */
    private View f1158c;

    /* renamed from: d */
    private View f1159d;

    /* renamed from: e */
    private Drawable f1160e;

    /* renamed from: f */
    private Drawable f1161f;

    /* renamed from: g */
    private Drawable f1162g;

    /* renamed from: h */
    private boolean f1163h;

    /* renamed from: i */
    CharSequence f1164i;

    /* renamed from: j */
    private CharSequence f1165j;

    /* renamed from: k */
    private CharSequence f1166k;

    /* renamed from: l */
    Window.Callback f1167l;

    /* renamed from: m */
    boolean f1168m;

    /* renamed from: n */
    private C0212c f1169n;

    /* renamed from: o */
    private int f1170o;

    /* renamed from: p */
    private int f1171p;

    /* renamed from: q */
    private Drawable f1172q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.h0$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0234a implements View.OnClickListener {

        /* renamed from: a */
        final C0104a f1173a;

        View$OnClickListenerC0234a() {
            C0233h0.this = r9;
            this.f1173a = new C0104a(r9.f1156a.getContext(), 0, 16908332, 0, 0, r9.f1164i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0233h0 c0233h0 = C0233h0.this;
            Window.Callback callback = c0233h0.f1167l;
            if (callback == null || !c0233h0.f1168m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1173a);
        }
    }

    /* renamed from: androidx.appcompat.widget.h0$b */
    /* loaded from: classes.dex */
    class C0235b extends C1076c0 {

        /* renamed from: a */
        private boolean f1175a = false;

        /* renamed from: b */
        final /* synthetic */ int f1176b;

        C0235b(int i) {
            C0233h0.this = r1;
            this.f1176b = i;
        }

        @Override // p006b.p028g.p038l.C1076c0, p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: a */
        public void mo1623a(View view) {
            this.f1175a = true;
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: b */
        public void mo337b(View view) {
            if (!this.f1175a) {
                C0233h0.this.f1156a.setVisibility(this.f1176b);
            }
        }

        @Override // p006b.p028g.p038l.C1076c0, p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: c */
        public void mo338c(View view) {
            C0233h0.this.f1156a.setVisibility(0);
        }
    }

    public C0233h0(Toolbar toolbar, boolean z) {
        this(toolbar, z, C0852h.f4388a, C0849e.f4305n);
    }

    public C0233h0(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.f1170o = 0;
        this.f1171p = 0;
        this.f1156a = toolbar;
        this.f1164i = toolbar.getTitle();
        this.f1165j = toolbar.getSubtitle();
        this.f1163h = this.f1164i != null;
        this.f1162g = toolbar.getNavigationIcon();
        C0231g0 m1193v = C0231g0.m1193v(toolbar.getContext(), null, C0854j.f4537a, C0845a.f4227c, 0);
        this.f1172q = m1193v.mo1706g(C0854j.f4593l);
        if (z) {
            CharSequence mo1715p = m1193v.mo1715p(C0854j.f4623r);
            if (!TextUtils.isEmpty(mo1715p)) {
                mo1726G(mo1715p);
            }
            CharSequence mo1715p2 = m1193v.mo1715p(C0854j.f4613p);
            if (!TextUtils.isEmpty(mo1715p2)) {
                mo1725F(mo1715p2);
            }
            Drawable mo1706g = m1193v.mo1706g(C0854j.f4603n);
            if (mo1706g != null) {
                mo1721B(mo1706g);
            }
            Drawable mo1706g2 = m1193v.mo1706g(C0854j.f4598m);
            if (mo1706g2 != null) {
                setIcon(mo1706g2);
            }
            if (this.f1162g == null && (drawable = this.f1172q) != null) {
                mo1724E(drawable);
            }
            mo1740l(m1193v.mo1710k(C0854j.f4573h, 0));
            int mo1713n = m1193v.mo1713n(C0854j.f4568g, 0);
            if (mo1713n != 0) {
                mo1757z(LayoutInflater.from(this.f1156a.getContext()).inflate(mo1713n, (ViewGroup) this.f1156a, false));
                mo1740l(this.f1157b | 16);
            }
            int mo1712m = m1193v.mo1712m(C0854j.f4583j, 0);
            if (mo1712m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1156a.getLayoutParams();
                layoutParams.height = mo1712m;
                this.f1156a.setLayoutParams(layoutParams);
            }
            int mo1704e = m1193v.mo1704e(C0854j.f4563f, -1);
            int mo1704e2 = m1193v.mo1704e(C0854j.f4558e, -1);
            if (mo1704e >= 0 || mo1704e2 >= 0) {
                this.f1156a.mo1507H(Math.max(mo1704e, 0), Math.max(mo1704e2, 0));
            }
            int mo1713n2 = m1193v.mo1713n(C0854j.f4628s, 0);
            if (mo1713n2 != 0) {
                Toolbar toolbar2 = this.f1156a;
                toolbar2.mo1511L(toolbar2.getContext(), mo1713n2);
            }
            int mo1713n3 = m1193v.mo1713n(C0854j.f4618q, 0);
            if (mo1713n3 != 0) {
                Toolbar toolbar3 = this.f1156a;
                toolbar3.mo1510K(toolbar3.getContext(), mo1713n3);
            }
            int mo1713n4 = m1193v.mo1713n(C0854j.f4608o, 0);
            if (mo1713n4 != 0) {
                this.f1156a.setPopupTheme(mo1713n4);
            }
        } else {
            this.f1157b = m1219y();
        }
        m1193v.mo1719w();
        mo1720A(i);
        this.f1166k = this.f1156a.m33015x205c716d();
        this.f1156a.setNavigationOnClickListener(new View$OnClickListenerC0234a());
    }

    /* renamed from: H */
    private void m1215H(CharSequence charSequence) {
        this.f1164i = charSequence;
        if ((this.f1157b & 8) != 0) {
            this.f1156a.setTitle(charSequence);
        }
    }

    /* renamed from: I */
    private void m1216I() {
        if ((this.f1157b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1166k)) {
                this.f1156a.m33013x1b45d479(this.f1171p);
            } else {
                this.f1156a.m33012x1b45d479(this.f1166k);
            }
        }
    }

    /* renamed from: J */
    private void m1217J() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.f1157b & 4) != 0) {
            toolbar = this.f1156a;
            drawable = this.f1162g;
            if (drawable == null) {
                drawable = this.f1172q;
            }
        } else {
            toolbar = this.f1156a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* renamed from: K */
    private void m1218K() {
        Drawable drawable;
        int i = this.f1157b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f1161f) == null) {
            drawable = this.f1160e;
        }
        this.f1156a.setLogo(drawable);
    }

    /* renamed from: y */
    private int m1219y() {
        if (this.f1156a.getNavigationIcon() != null) {
            this.f1172q = this.f1156a.getNavigationIcon();
            return 15;
        }
        return 11;
    }

    /* renamed from: A */
    public void mo1720A(int i) {
        if (i == this.f1171p) {
            return;
        }
        this.f1171p = i;
        if (!TextUtils.isEmpty(this.f1156a.m33015x205c716d())) {
            return;
        }
        mo1722C(this.f1171p);
    }

    /* renamed from: B */
    public void mo1721B(Drawable drawable) {
        this.f1161f = drawable;
        m1218K();
    }

    /* renamed from: C */
    public void mo1722C(int i) {
        mo1723D(i == 0 ? null : mo1732e().getString(i));
    }

    /* renamed from: D */
    public void mo1723D(CharSequence charSequence) {
        this.f1166k = charSequence;
        m1216I();
    }

    /* renamed from: E */
    public void mo1724E(Drawable drawable) {
        this.f1162g = drawable;
        m1217J();
    }

    /* renamed from: F */
    public void mo1725F(CharSequence charSequence) {
        this.f1165j = charSequence;
        if ((this.f1157b & 8) != 0) {
            this.f1156a.setSubtitle(charSequence);
        }
    }

    /* renamed from: G */
    public void mo1726G(CharSequence charSequence) {
        this.f1163h = true;
        m1215H(charSequence);
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: a */
    public void mo1727a(Menu menu, AbstractC0131m.AbstractC0132a abstractC0132a) {
        if (this.f1169n == null) {
            C0212c c0212c = new C0212c(this.f1156a.getContext());
            this.f1169n = c0212c;
            c0212c.mo551t(C0850f.f4346g);
        }
        this.f1169n.mo541h(abstractC0132a);
        this.f1156a.mo1508I((C0116g) menu, this.f1169n);
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: b */
    public boolean mo1728b() {
        return this.f1156a.mo1505A();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: c */
    public void mo1729c() {
        this.f1168m = true;
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    public void collapseActionView() {
        this.f1156a.mo1516e();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: d */
    public boolean mo1731d() {
        return this.f1156a.mo1515d();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: e */
    public Context mo1732e() {
        return this.f1156a.getContext();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: f */
    public boolean mo1733f() {
        return this.f1156a.mo1597z();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: g */
    public boolean mo1734g() {
        return this.f1156a.mo1595w();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    public CharSequence getTitle() {
        return this.f1156a.getTitle();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: h */
    public boolean mo1736h() {
        return this.f1156a.mo1512O();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: i */
    public void mo1737i() {
        this.f1156a.mo1517f();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: j */
    public void mo1738j(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1158c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1156a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1158c);
            }
        }
        this.f1158c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f1170o != 2) {
            return;
        }
        this.f1156a.addView(scrollingTabContainerView, 0);
        Toolbar.C0201e c0201e = (Toolbar.C0201e) this.f1158c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) c0201e).width = -2;
        ((ViewGroup.MarginLayoutParams) c0201e).height = -2;
        c0201e.f226a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: k */
    public boolean mo1739k() {
        return this.f1156a.mo1594v();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: l */
    public void mo1740l(int i) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i2 = this.f1157b ^ i;
        this.f1157b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m1216I();
                }
                m1217J();
            }
            if ((i2 & 3) != 0) {
                m1218K();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f1156a.setTitle(this.f1164i);
                    toolbar = this.f1156a;
                    charSequence = this.f1165j;
                } else {
                    charSequence = null;
                    this.f1156a.setTitle((CharSequence) null);
                    toolbar = this.f1156a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i2 & 16) == 0 || (view = this.f1159d) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.f1156a.addView(view);
            } else {
                this.f1156a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: m */
    public Menu mo1741m() {
        return this.f1156a.getMenu();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: n */
    public void mo1742n(int i) {
        mo1721B(i != 0 ? C0855a.m4860d(mo1732e(), i) : null);
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: o */
    public int mo1743o() {
        return this.f1170o;
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: p */
    public C1067a0 mo1744p(int i, long j) {
        return C1132w.m6298d(this.f1156a).mo5926a(i == 0 ? 1.0f : 0.0f).mo5929d(j).mo5931f(new C0235b(i));
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: q */
    public void mo1745q(AbstractC0131m.AbstractC0132a abstractC0132a, C0116g.AbstractC0117a abstractC0117a) {
        this.f1156a.mo1509J(abstractC0132a, abstractC0117a);
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: r */
    public void mo1746r(int i) {
        this.f1156a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: s */
    public ViewGroup mo1747s() {
        return this.f1156a;
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    public void setIcon(int i) {
        setIcon(i != 0 ? C0855a.m4860d(mo1732e(), i) : null);
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    public void setIcon(Drawable drawable) {
        this.f1160e = drawable;
        m1218K();
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    public void setWindowCallback(Window.Callback callback) {
        this.f1167l = callback;
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f1163h) {
            m1215H(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: t */
    public void mo1752t(boolean z) {
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: u */
    public int mo1753u() {
        return this.f1157b;
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: v */
    public void mo1754v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: w */
    public void mo1755w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.AbstractC0256q
    /* renamed from: x */
    public void mo1756x(boolean z) {
        this.f1156a.setCollapsible(z);
    }

    /* renamed from: z */
    public void mo1757z(View view) {
        View view2 = this.f1159d;
        if (view2 != null && (this.f1157b & 16) != 0) {
            this.f1156a.removeView(view2);
        }
        this.f1159d = view;
        if (view == null || (this.f1157b & 16) == 0) {
            return;
        }
        this.f1156a.addView(view);
    }
}
