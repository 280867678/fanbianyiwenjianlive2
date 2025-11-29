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
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.C0114a;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.widget.Toolbar;
import p006b.p007a.C0863a;
import p006b.p007a.C0867e;
import p006b.p007a.C0868f;
import p006b.p007a.C0870h;
import p006b.p007a.C0872j;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p038l.C1085a0;
import p006b.p028g.p038l.C1094c0;
import p006b.p028g.p038l.C1150w;

/* renamed from: androidx.appcompat.widget.h0 */
/* loaded from: classes.dex */
public class C0244h0 implements AbstractC0267q {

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
    private C0223c f1169n;

    /* renamed from: o */
    private int f1170o;

    /* renamed from: p */
    private int f1171p;

    /* renamed from: q */
    private Drawable f1172q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.h0$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0245a implements View.OnClickListener {

        /* renamed from: a */
        final C0114a f1173a;

        View$OnClickListenerC0245a() {
            C0244h0.this = r9;
            this.f1173a = new C0114a(r9.f1156a.getContext(), 0, 16908332, 0, 0, r9.f1164i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0244h0 c0244h0 = C0244h0.this;
            Window.Callback callback = c0244h0.f1167l;
            if (callback == null || !c0244h0.f1168m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1173a);
        }
    }

    /* renamed from: androidx.appcompat.widget.h0$b */
    /* loaded from: classes.dex */
    class C0246b extends C1094c0 {

        /* renamed from: a */
        private boolean f1175a = false;

        /* renamed from: b */
        final /* synthetic */ int f1176b;

        C0246b(int i) {
            C0244h0.this = r1;
            this.f1176b = i;
        }

        @Override // p006b.p028g.p038l.C1094c0, p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: a */
        public void mo21809a(View view) {
            this.f1175a = true;
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: b */
        public void mo21811b(View view) {
            if (!this.f1175a) {
                C0244h0.this.f1156a.setVisibility(this.f1176b);
            }
        }

        @Override // p006b.p028g.p038l.C1094c0, p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: c */
        public void mo21808c(View view) {
            C0244h0.this.f1156a.setVisibility(0);
        }
    }

    public C0244h0(Toolbar toolbar, boolean z) {
        this(toolbar, z, C0870h.f4394a, C0867e.f4311n);
    }

    public C0244h0(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.f1170o = 0;
        this.f1171p = 0;
        this.f1156a = toolbar;
        this.f1164i = toolbar.getTitle();
        this.f1165j = toolbar.getSubtitle();
        this.f1163h = this.f1164i != null;
        this.f1162g = toolbar.getNavigationIcon();
        C0242g0 m25700v = C0242g0.m25700v(toolbar.getContext(), null, C0872j.f4543a, C0863a.f4233c, 0);
        this.f1172q = m25700v.m25715g(C0872j.f4599l);
        if (z) {
            CharSequence m25706p = m25700v.m25706p(C0872j.f4629r);
            if (!TextUtils.isEmpty(m25706p)) {
                m25691G(m25706p);
            }
            CharSequence m25706p2 = m25700v.m25706p(C0872j.f4619p);
            if (!TextUtils.isEmpty(m25706p2)) {
                m25692F(m25706p2);
            }
            Drawable m25715g = m25700v.m25715g(C0872j.f4609n);
            if (m25715g != null) {
                m25696B(m25715g);
            }
            Drawable m25715g2 = m25700v.m25715g(C0872j.f4604m);
            if (m25715g2 != null) {
                setIcon(m25715g2);
            }
            if (this.f1162g == null && (drawable = this.f1172q) != null) {
                m25693E(drawable);
            }
            mo25558l(m25700v.m25711k(C0872j.f4579h, 0));
            int m25708n = m25700v.m25708n(C0872j.f4574g, 0);
            if (m25708n != 0) {
                m25685z(LayoutInflater.from(this.f1156a.getContext()).inflate(m25708n, (ViewGroup) this.f1156a, false));
                mo25558l(this.f1157b | 16);
            }
            int m25709m = m25700v.m25709m(C0872j.f4589j, 0);
            if (m25709m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1156a.getLayoutParams();
                layoutParams.height = m25709m;
                this.f1156a.setLayoutParams(layoutParams);
            }
            int m25717e = m25700v.m25717e(C0872j.f4569f, -1);
            int m25717e2 = m25700v.m25717e(C0872j.f4564e, -1);
            if (m25717e >= 0 || m25717e2 >= 0) {
                this.f1156a.m25868H(Math.max(m25717e, 0), Math.max(m25717e2, 0));
            }
            int m25708n2 = m25700v.m25708n(C0872j.f4634s, 0);
            if (m25708n2 != 0) {
                Toolbar toolbar2 = this.f1156a;
                toolbar2.m25864L(toolbar2.getContext(), m25708n2);
            }
            int m25708n3 = m25700v.m25708n(C0872j.f4624q, 0);
            if (m25708n3 != 0) {
                Toolbar toolbar3 = this.f1156a;
                toolbar3.m25865K(toolbar3.getContext(), m25708n3);
            }
            int m25708n4 = m25700v.m25708n(C0872j.f4614o, 0);
            if (m25708n4 != 0) {
                this.f1156a.setPopupTheme(m25708n4);
            }
        } else {
            this.f1157b = m25686y();
        }
        m25700v.m25699w();
        m25697A(i);
        this.f1166k = this.f1156a.m25852x205c716d();
        this.f1156a.setNavigationOnClickListener(new View$OnClickListenerC0245a());
    }

    /* renamed from: H */
    private void m25690H(CharSequence charSequence) {
        this.f1164i = charSequence;
        if ((this.f1157b & 8) != 0) {
            this.f1156a.setTitle(charSequence);
        }
    }

    /* renamed from: I */
    private void m25689I() {
        if ((this.f1157b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1166k)) {
                this.f1156a.m25838x1b45d479(this.f1171p);
            } else {
                this.f1156a.m25837x1b45d479(this.f1166k);
            }
        }
    }

    /* renamed from: J */
    private void m25688J() {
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
    private void m25687K() {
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
    private int m25686y() {
        if (this.f1156a.getNavigationIcon() != null) {
            this.f1172q = this.f1156a.getNavigationIcon();
            return 15;
        }
        return 11;
    }

    /* renamed from: A */
    public void m25697A(int i) {
        if (i == this.f1171p) {
            return;
        }
        this.f1171p = i;
        if (!TextUtils.isEmpty(this.f1156a.m25852x205c716d())) {
            return;
        }
        m25695C(this.f1171p);
    }

    /* renamed from: B */
    public void m25696B(Drawable drawable) {
        this.f1161f = drawable;
        m25687K();
    }

    /* renamed from: C */
    public void m25695C(int i) {
        m25694D(i == 0 ? null : mo25565e().getString(i));
    }

    /* renamed from: D */
    public void m25694D(CharSequence charSequence) {
        this.f1166k = charSequence;
        m25689I();
    }

    /* renamed from: E */
    public void m25693E(Drawable drawable) {
        this.f1162g = drawable;
        m25688J();
    }

    /* renamed from: F */
    public void m25692F(CharSequence charSequence) {
        this.f1165j = charSequence;
        if ((this.f1157b & 8) != 0) {
            this.f1156a.setSubtitle(charSequence);
        }
    }

    /* renamed from: G */
    public void m25691G(CharSequence charSequence) {
        this.f1163h = true;
        m25690H(charSequence);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: a */
    public void mo25569a(Menu menu, AbstractC0141m.AbstractC0142a abstractC0142a) {
        if (this.f1169n == null) {
            C0223c c0223c = new C0223c(this.f1156a.getContext());
            this.f1169n = c0223c;
            c0223c.m26217t(C0868f.f4352g);
        }
        this.f1169n.mo26094h(abstractC0142a);
        this.f1156a.m25867I((C0126g) menu, this.f1169n);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: b */
    public boolean mo25568b() {
        return this.f1156a.m25875A();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: c */
    public void mo25567c() {
        this.f1168m = true;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void collapseActionView() {
        this.f1156a.m25856e();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: d */
    public boolean mo25566d() {
        return this.f1156a.m25857d();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: e */
    public Context mo25565e() {
        return this.f1156a.getContext();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: f */
    public boolean mo25564f() {
        return this.f1156a.m25830z();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: g */
    public boolean mo25563g() {
        return this.f1156a.m25833w();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public CharSequence getTitle() {
        return this.f1156a.getTitle();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: h */
    public boolean mo25562h() {
        return this.f1156a.m25861O();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: i */
    public void mo25561i() {
        this.f1156a.m25855f();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: j */
    public void mo25560j(ScrollingTabContainerView scrollingTabContainerView) {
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
        Toolbar.C0212e c0212e = (Toolbar.C0212e) this.f1158c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) c0212e).width = -2;
        ((ViewGroup.MarginLayoutParams) c0212e).height = -2;
        c0212e.f226a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: k */
    public boolean mo25559k() {
        return this.f1156a.m25834v();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: l */
    public void mo25558l(int i) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i2 = this.f1157b ^ i;
        this.f1157b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m25689I();
                }
                m25688J();
            }
            if ((i2 & 3) != 0) {
                m25687K();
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

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: m */
    public Menu mo25557m() {
        return this.f1156a.getMenu();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: n */
    public void mo25556n(int i) {
        m25696B(i != 0 ? C0873a.m22740d(mo25565e(), i) : null);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: o */
    public int mo25555o() {
        return this.f1170o;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: p */
    public C1085a0 mo25554p(int i, long j) {
        return C1150w.m21550d(this.f1156a).m21835a(i == 0 ? 1.0f : 0.0f).m21832d(j).m21830f(new C0246b(i));
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: q */
    public void mo25553q(AbstractC0141m.AbstractC0142a abstractC0142a, C0126g.AbstractC0127a abstractC0127a) {
        this.f1156a.m25866J(abstractC0142a, abstractC0127a);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: r */
    public void mo25552r(int i) {
        this.f1156a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: s */
    public ViewGroup mo25551s() {
        return this.f1156a;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void setIcon(int i) {
        setIcon(i != 0 ? C0873a.m22740d(mo25565e(), i) : null);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void setIcon(Drawable drawable) {
        this.f1160e = drawable;
        m25687K();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void setWindowCallback(Window.Callback callback) {
        this.f1167l = callback;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f1163h) {
            m25690H(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: t */
    public void mo25550t(boolean z) {
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: u */
    public int mo25549u() {
        return this.f1157b;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: v */
    public void mo25548v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: w */
    public void mo25547w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: x */
    public void mo25546x(boolean z) {
        this.f1156a.setCollapsible(z);
    }

    /* renamed from: z */
    public void m25685z(View view) {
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
