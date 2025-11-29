package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewPropertyAnimatorCompat;
import android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.view.menu.ActionMenuItem;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;

/* renamed from: android.support.v7.widget.br */
/* loaded from: classes.dex */
public class ToolbarWidgetWrapper implements DecorToolbar {

    /* renamed from: a */
    Toolbar f4134a;

    /* renamed from: b */
    CharSequence f4135b;

    /* renamed from: c */
    Window.Callback f4136c;

    /* renamed from: d */
    boolean f4137d;

    /* renamed from: e */
    private int f4138e;

    /* renamed from: f */
    private View f4139f;

    /* renamed from: g */
    private View f4140g;

    /* renamed from: h */
    private Drawable f4141h;

    /* renamed from: i */
    private Drawable f4142i;

    /* renamed from: j */
    private Drawable f4143j;

    /* renamed from: k */
    private boolean f4144k;

    /* renamed from: l */
    private CharSequence f4145l;

    /* renamed from: m */
    private CharSequence f4146m;

    /* renamed from: n */
    private ActionMenuPresenter f4147n;

    /* renamed from: o */
    private int f4148o;

    /* renamed from: p */
    private int f4149p;

    /* renamed from: q */
    private Drawable f4150q;

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: b */
    public void mo21977b(boolean z) {
    }

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z) {
        this(toolbar, z, C0512a.C0520h.abc_action_bar_up_description, C0512a.C0517e.abc_ic_ab_back_material);
    }

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.f4148o = 0;
        this.f4149p = 0;
        this.f4134a = toolbar;
        this.f4135b = toolbar.getTitle();
        this.f4145l = toolbar.getSubtitle();
        this.f4144k = this.f4135b != null;
        this.f4143j = toolbar.getNavigationIcon();
        TintTypedArray a = TintTypedArray.m22005a(toolbar.getContext(), null, C0512a.C0522j.ActionBar, C0512a.C0513a.actionBarStyle, 0);
        this.f4150q = a.m22012a(C0512a.C0522j.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence c = a.m22002c(C0512a.C0522j.ActionBar_title);
            if (!TextUtils.isEmpty(c)) {
                m21978b(c);
            }
            CharSequence c2 = a.m22002c(C0512a.C0522j.ActionBar_subtitle);
            if (!TextUtils.isEmpty(c2)) {
                m21973c(c2);
            }
            Drawable a2 = a.m22012a(C0512a.C0522j.ActionBar_logo);
            if (a2 != null) {
                m21979b(a2);
            }
            Drawable a3 = a.m22012a(C0512a.C0522j.ActionBar_icon);
            if (a3 != null) {
                mo21989a(a3);
            }
            if (this.f4143j == null && (drawable = this.f4150q) != null) {
                m21974c(drawable);
            }
            mo21975c(a.m22010a(C0512a.C0522j.ActionBar_displayOptions, 0));
            int g = a.m21993g(C0512a.C0522j.ActionBar_customNavigationLayout, 0);
            if (g != 0) {
                m21985a(LayoutInflater.from(this.f4134a.getContext()).inflate(g, (ViewGroup) this.f4134a, false));
                mo21975c(this.f4138e | 16);
            }
            int f = a.m21995f(C0512a.C0522j.ActionBar_height, 0);
            if (f > 0) {
                ViewGroup.LayoutParams layoutParams = this.f4134a.getLayoutParams();
                layoutParams.height = f;
                this.f4134a.setLayoutParams(layoutParams);
            }
            int d = a.m21999d(C0512a.C0522j.ActionBar_contentInsetStart, -1);
            int d2 = a.m21999d(C0512a.C0522j.ActionBar_contentInsetEnd, -1);
            if (d >= 0 || d2 >= 0) {
                this.f4134a.m22475a(Math.max(d, 0), Math.max(d2, 0));
            }
            int g2 = a.m21993g(C0512a.C0522j.ActionBar_titleTextStyle, 0);
            if (g2 != 0) {
                Toolbar toolbar2 = this.f4134a;
                toolbar2.m22474a(toolbar2.getContext(), g2);
            }
            int g3 = a.m21993g(C0512a.C0522j.ActionBar_subtitleTextStyle, 0);
            if (g3 != 0) {
                Toolbar toolbar3 = this.f4134a;
                toolbar3.m22459b(toolbar3.getContext(), g3);
            }
            int g4 = a.m21993g(C0512a.C0522j.ActionBar_popupTheme, 0);
            if (g4 != 0) {
                this.f4134a.setPopupTheme(g4);
            }
        } else {
            this.f4138e = m21953r();
        }
        a.m22013a();
        m21965f(i);
        this.f4146m = this.f4134a.getNavigationContentDescription();
        this.f4134a.setNavigationOnClickListener(new View.OnClickListener() { // from class: android.support.v7.widget.br.1

            /* renamed from: a */
            final ActionMenuItem f4151a;

            {
                this.f4151a = new ActionMenuItem(ToolbarWidgetWrapper.this.f4134a.getContext(), 0, 16908332, 0, 0, ToolbarWidgetWrapper.this.f4135b);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ToolbarWidgetWrapper.this.f4136c != null && ToolbarWidgetWrapper.this.f4137d) {
                    ToolbarWidgetWrapper.this.f4136c.onMenuItemSelected(0, this.f4151a);
                }
            }
        });
    }

    /* renamed from: f */
    public void m21965f(int i) {
        if (i != this.f4149p) {
            this.f4149p = i;
            if (TextUtils.isEmpty(this.f4134a.getNavigationContentDescription())) {
                mo21971d(this.f4149p);
            }
        }
    }

    /* renamed from: r */
    private int m21953r() {
        if (this.f4134a.getNavigationIcon() == null) {
            return 11;
        }
        this.f4150q = this.f4134a.getNavigationIcon();
        return 15;
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public ViewGroup mo21992a() {
        return this.f4134a;
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: b */
    public Context mo21981b() {
        return this.f4134a.getContext();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: c */
    public boolean mo21976c() {
        return this.f4134a.m22450g();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: d */
    public void mo21972d() {
        this.f4134a.m22449h();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public void mo21984a(Window.Callback callback) {
        this.f4136c = callback;
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public void mo21983a(CharSequence charSequence) {
        if (!this.f4144k) {
            m21967e(charSequence);
        }
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: e */
    public CharSequence mo21969e() {
        return this.f4134a.getTitle();
    }

    /* renamed from: b */
    public void m21978b(CharSequence charSequence) {
        this.f4144k = true;
        m21967e(charSequence);
    }

    /* renamed from: e */
    private void m21967e(CharSequence charSequence) {
        this.f4135b = charSequence;
        if ((this.f4138e & 8) != 0) {
            this.f4134a.setTitle(charSequence);
        }
    }

    /* renamed from: c */
    public void m21973c(CharSequence charSequence) {
        this.f4145l = charSequence;
        if ((this.f4138e & 8) != 0) {
            this.f4134a.setSubtitle(charSequence);
        }
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: f */
    public void mo21966f() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: g */
    public void mo21964g() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public void mo21991a(int i) {
        mo21989a(i != 0 ? AppCompatResources.m23187b(mo21981b(), i) : null);
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public void mo21989a(Drawable drawable) {
        this.f4141h = drawable;
        m21952s();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: b */
    public void mo21980b(int i) {
        m21979b(i != 0 ? AppCompatResources.m23187b(mo21981b(), i) : null);
    }

    /* renamed from: b */
    public void m21979b(Drawable drawable) {
        this.f4142i = drawable;
        m21952s();
    }

    /* renamed from: s */
    private void m21952s() {
        Drawable drawable;
        int i = this.f4138e;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.f4142i;
            if (drawable == null) {
                drawable = this.f4141h;
            }
        } else {
            drawable = this.f4141h;
        }
        this.f4134a.setLogo(drawable);
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: h */
    public boolean mo21963h() {
        return this.f4134a.m22477a();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: i */
    public boolean mo21962i() {
        return this.f4134a.m22461b();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: j */
    public boolean mo21961j() {
        return this.f4134a.m22456c();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: k */
    public boolean mo21960k() {
        return this.f4134a.m22454d();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: l */
    public boolean mo21959l() {
        return this.f4134a.m22452e();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: m */
    public void mo21958m() {
        this.f4137d = true;
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public void mo21986a(Menu menu, MenuPresenter.AbstractC0614a aVar) {
        if (this.f4147n == null) {
            this.f4147n = new ActionMenuPresenter(this.f4134a.getContext());
            this.f4147n.m23042a(C0512a.C0518f.action_menu_presenter);
        }
        this.f4147n.mo22435a(aVar);
        this.f4134a.m22473a((MenuBuilder) menu, this.f4147n);
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: n */
    public void mo21957n() {
        this.f4134a.m22451f();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: o */
    public int mo21956o() {
        return this.f4138e;
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: c */
    public void mo21975c(int i) {
        View view;
        int i2 = this.f4138e ^ i;
        this.f4138e = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m21950u();
                }
                m21951t();
            }
            if ((i2 & 3) != 0) {
                m21952s();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f4134a.setTitle(this.f4135b);
                    this.f4134a.setSubtitle(this.f4145l);
                } else {
                    this.f4134a.setTitle((CharSequence) null);
                    this.f4134a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.f4140g) != null) {
                if ((i & 16) != 0) {
                    this.f4134a.addView(view);
                } else {
                    this.f4134a.removeView(view);
                }
            }
        }
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public void mo21987a(ScrollingTabContainerView bhVar) {
        View view = this.f4139f;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f4134a;
            if (parent == toolbar) {
                toolbar.removeView(this.f4139f);
            }
        }
        this.f4139f = bhVar;
        if (bhVar != null && this.f4148o == 2) {
            this.f4134a.addView(this.f4139f, 0);
            Toolbar.C0713b bVar = (Toolbar.C0713b) this.f4139f.getLayoutParams();
            bVar.width = -2;
            bVar.height = -2;
            bVar.f2769a = 8388691;
            bhVar.setAllowCollapse(true);
        }
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public void mo21982a(boolean z) {
        this.f4134a.setCollapsible(z);
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: p */
    public int mo21955p() {
        return this.f4148o;
    }

    /* renamed from: a */
    public void m21985a(View view) {
        View view2 = this.f4140g;
        if (!(view2 == null || (this.f4138e & 16) == 0)) {
            this.f4134a.removeView(view2);
        }
        this.f4140g = view;
        if (view != null && (this.f4138e & 16) != 0) {
            this.f4134a.addView(this.f4140g);
        }
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public ViewPropertyAnimatorCompat mo21990a(final int i, long j) {
        return ViewCompat.m23663k(this.f4134a).m23625a(i == 0 ? 1.0f : 0.0f).m23624a(j).m23623a(new ViewPropertyAnimatorListenerAdapter() { // from class: android.support.v7.widget.br.2

            /* renamed from: c */
            private boolean f4155c = false;

            @Override // android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p025v4.view.ViewPropertyAnimatorListener
            /* renamed from: a */
            public void mo21949a(View view) {
                ToolbarWidgetWrapper.this.f4134a.setVisibility(0);
            }

            @Override // android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p025v4.view.ViewPropertyAnimatorListener
            /* renamed from: b */
            public void mo21948b(View view) {
                if (!this.f4155c) {
                    ToolbarWidgetWrapper.this.f4134a.setVisibility(i);
                }
            }

            @Override // android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p025v4.view.ViewPropertyAnimatorListener
            /* renamed from: c */
            public void mo21947c(View view) {
                this.f4155c = true;
            }
        });
    }

    /* renamed from: c */
    public void m21974c(Drawable drawable) {
        this.f4143j = drawable;
        m21951t();
    }

    /* renamed from: t */
    private void m21951t() {
        if ((this.f4138e & 4) != 0) {
            Toolbar toolbar = this.f4134a;
            Drawable drawable = this.f4143j;
            if (drawable == null) {
                drawable = this.f4150q;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f4134a.setNavigationIcon((Drawable) null);
    }

    /* renamed from: d */
    public void m21970d(CharSequence charSequence) {
        this.f4146m = charSequence;
        m21950u();
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: d */
    public void mo21971d(int i) {
        m21970d(i == 0 ? null : mo21981b().getString(i));
    }

    /* renamed from: u */
    private void m21950u() {
        if ((this.f4138e & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f4146m)) {
            this.f4134a.setNavigationContentDescription(this.f4149p);
        } else {
            this.f4134a.setNavigationContentDescription(this.f4146m);
        }
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: e */
    public void mo21968e(int i) {
        this.f4134a.setVisibility(i);
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: a */
    public void mo21988a(MenuPresenter.AbstractC0614a aVar, MenuBuilder.AbstractC0605a aVar2) {
        this.f4134a.m22472a(aVar, aVar2);
    }

    @Override // android.support.p036v7.widget.DecorToolbar
    /* renamed from: q */
    public Menu mo21954q() {
        return this.f4134a.getMenu();
    }
}
