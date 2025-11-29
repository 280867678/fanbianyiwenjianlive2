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
import p006b.p007a.C0871a;
import p006b.p007a.C0875e;
import p006b.p007a.C0876f;
import p006b.p007a.C0878h;
import p006b.p007a.C0880j;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p038l.C1093a0;
import p006b.p028g.p038l.C1102c0;
import p006b.p028g.p038l.C1158w;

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
    class C0246b extends C1102c0 {

        /* renamed from: a */
        private boolean f1175a = false;

        /* renamed from: b */
        final /* synthetic */ int f1176b;

        C0246b(int i) {
            C0244h0.this = r1;
            this.f1176b = i;
        }

        @Override // p006b.p028g.p038l.C1102c0, p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: a */
        public void mo22854a(View view) {
            this.f1175a = true;
        }

        @Override // p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: b */
        public void mo22856b(View view) {
            if (!this.f1175a) {
                C0244h0.this.f1156a.setVisibility(this.f1176b);
            }
        }

        @Override // p006b.p028g.p038l.C1102c0, p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: c */
        public void mo22853c(View view) {
            C0244h0.this.f1156a.setVisibility(0);
        }
    }

    public C0244h0(Toolbar toolbar, boolean z) {
        this(toolbar, z, C0878h.f4379a, C0875e.f4296n);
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
        C0242g0 m26735v = C0242g0.m26735v(toolbar.getContext(), null, C0880j.f4528a, C0871a.f4218c, 0);
        this.f1172q = m26735v.m26750g(C0880j.f4584l);
        if (z) {
            CharSequence m26741p = m26735v.m26741p(C0880j.f4614r);
            if (!TextUtils.isEmpty(m26741p)) {
                m26726G(m26741p);
            }
            CharSequence m26741p2 = m26735v.m26741p(C0880j.f4604p);
            if (!TextUtils.isEmpty(m26741p2)) {
                m26727F(m26741p2);
            }
            Drawable m26750g = m26735v.m26750g(C0880j.f4594n);
            if (m26750g != null) {
                m26731B(m26750g);
            }
            Drawable m26750g2 = m26735v.m26750g(C0880j.f4589m);
            if (m26750g2 != null) {
                setIcon(m26750g2);
            }
            if (this.f1162g == null && (drawable = this.f1172q) != null) {
                m26728E(drawable);
            }
            mo26593l(m26735v.m26746k(C0880j.f4564h, 0));
            int m26743n = m26735v.m26743n(C0880j.f4559g, 0);
            if (m26743n != 0) {
                m26720z(LayoutInflater.from(this.f1156a.getContext()).inflate(m26743n, (ViewGroup) this.f1156a, false));
                mo26593l(this.f1157b | 16);
            }
            int m26744m = m26735v.m26744m(C0880j.f4574j, 0);
            if (m26744m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1156a.getLayoutParams();
                layoutParams.height = m26744m;
                this.f1156a.setLayoutParams(layoutParams);
            }
            int m26752e = m26735v.m26752e(C0880j.f4554f, -1);
            int m26752e2 = m26735v.m26752e(C0880j.f4549e, -1);
            if (m26752e >= 0 || m26752e2 >= 0) {
                this.f1156a.m26903H(Math.max(m26752e, 0), Math.max(m26752e2, 0));
            }
            int m26743n2 = m26735v.m26743n(C0880j.f4619s, 0);
            if (m26743n2 != 0) {
                Toolbar toolbar2 = this.f1156a;
                toolbar2.m26899L(toolbar2.getContext(), m26743n2);
            }
            int m26743n3 = m26735v.m26743n(C0880j.f4609q, 0);
            if (m26743n3 != 0) {
                Toolbar toolbar3 = this.f1156a;
                toolbar3.m26900K(toolbar3.getContext(), m26743n3);
            }
            int m26743n4 = m26735v.m26743n(C0880j.f4599o, 0);
            if (m26743n4 != 0) {
                this.f1156a.setPopupTheme(m26743n4);
            }
        } else {
            this.f1157b = m26721y();
        }
        m26735v.m26734w();
        m26732A(i);
        this.f1166k = this.f1156a.m26887x205c716d();
        this.f1156a.setNavigationOnClickListener(new View$OnClickListenerC0245a());
    }

    /* renamed from: H */
    private void m26725H(CharSequence charSequence) {
        this.f1164i = charSequence;
        if ((this.f1157b & 8) != 0) {
            this.f1156a.setTitle(charSequence);
        }
    }

    /* renamed from: I */
    private void m26724I() {
        if ((this.f1157b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1166k)) {
                this.f1156a.m26873x1b45d479(this.f1171p);
            } else {
                this.f1156a.m26872x1b45d479(this.f1166k);
            }
        }
    }

    /* renamed from: J */
    private void m26723J() {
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
    private void m26722K() {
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
    private int m26721y() {
        if (this.f1156a.getNavigationIcon() != null) {
            this.f1172q = this.f1156a.getNavigationIcon();
            return 15;
        }
        return 11;
    }

    /* renamed from: A */
    public void m26732A(int i) {
        if (i == this.f1171p) {
            return;
        }
        this.f1171p = i;
        if (!TextUtils.isEmpty(this.f1156a.m26887x205c716d())) {
            return;
        }
        m26730C(this.f1171p);
    }

    /* renamed from: B */
    public void m26731B(Drawable drawable) {
        this.f1161f = drawable;
        m26722K();
    }

    /* renamed from: C */
    public void m26730C(int i) {
        m26729D(i == 0 ? null : mo26600e().getString(i));
    }

    /* renamed from: D */
    public void m26729D(CharSequence charSequence) {
        this.f1166k = charSequence;
        m26724I();
    }

    /* renamed from: E */
    public void m26728E(Drawable drawable) {
        this.f1162g = drawable;
        m26723J();
    }

    /* renamed from: F */
    public void m26727F(CharSequence charSequence) {
        this.f1165j = charSequence;
        if ((this.f1157b & 8) != 0) {
            this.f1156a.setSubtitle(charSequence);
        }
    }

    /* renamed from: G */
    public void m26726G(CharSequence charSequence) {
        this.f1163h = true;
        m26725H(charSequence);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: a */
    public void mo26604a(Menu menu, AbstractC0141m.AbstractC0142a abstractC0142a) {
        if (this.f1169n == null) {
            C0223c c0223c = new C0223c(this.f1156a.getContext());
            this.f1169n = c0223c;
            c0223c.m27252t(C0876f.f4337g);
        }
        this.f1169n.mo27129h(abstractC0142a);
        this.f1156a.m26902I((C0126g) menu, this.f1169n);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: b */
    public boolean mo26603b() {
        return this.f1156a.m26910A();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: c */
    public void mo26602c() {
        this.f1168m = true;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void collapseActionView() {
        this.f1156a.m26891e();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: d */
    public boolean mo26601d() {
        return this.f1156a.m26892d();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: e */
    public Context mo26600e() {
        return this.f1156a.getContext();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: f */
    public boolean mo26599f() {
        return this.f1156a.m26865z();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: g */
    public boolean mo26598g() {
        return this.f1156a.m26868w();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public CharSequence getTitle() {
        return this.f1156a.getTitle();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: h */
    public boolean mo26597h() {
        return this.f1156a.m26896O();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: i */
    public void mo26596i() {
        this.f1156a.m26890f();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: j */
    public void mo26595j(ScrollingTabContainerView scrollingTabContainerView) {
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
    public boolean mo26594k() {
        return this.f1156a.m26869v();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: l */
    public void mo26593l(int i) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i2 = this.f1157b ^ i;
        this.f1157b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m26724I();
                }
                m26723J();
            }
            if ((i2 & 3) != 0) {
                m26722K();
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
    public Menu mo26592m() {
        return this.f1156a.getMenu();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: n */
    public void mo26591n(int i) {
        m26731B(i != 0 ? C0881a.m23785d(mo26600e(), i) : null);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: o */
    public int mo26590o() {
        return this.f1170o;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: p */
    public C1093a0 mo26589p(int i, long j) {
        return C1158w.m22595d(this.f1156a).m22880a(i == 0 ? 1.0f : 0.0f).m22877d(j).m22875f(new C0246b(i));
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: q */
    public void mo26588q(AbstractC0141m.AbstractC0142a abstractC0142a, C0126g.AbstractC0127a abstractC0127a) {
        this.f1156a.m26901J(abstractC0142a, abstractC0127a);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: r */
    public void mo26587r(int i) {
        this.f1156a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: s */
    public ViewGroup mo26586s() {
        return this.f1156a;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void setIcon(int i) {
        setIcon(i != 0 ? C0881a.m23785d(mo26600e(), i) : null);
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void setIcon(Drawable drawable) {
        this.f1160e = drawable;
        m26722K();
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void setWindowCallback(Window.Callback callback) {
        this.f1167l = callback;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f1163h) {
            m26725H(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: t */
    public void mo26585t(boolean z) {
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: u */
    public int mo26584u() {
        return this.f1157b;
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: v */
    public void mo26583v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: w */
    public void mo26582w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.AbstractC0267q
    /* renamed from: x */
    public void mo26581x(boolean z) {
        this.f1156a.setCollapsible(z);
    }

    /* renamed from: z */
    public void m26720z(View view) {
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
