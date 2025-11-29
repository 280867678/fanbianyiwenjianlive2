package tencent.p488p;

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
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import com.qq.ssw6.R;
import tencent.p271i.C2348b;
import tencent.p333k.AppCompatResources;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuPresenter;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.ViewPropertyAnimatorCompat;
import tencent.p458o0.ViewPropertyAnimatorListenerAdapter;

/* compiled from: ToolbarWidgetWrapper.java */
/* renamed from: tencent.p.m0 */
/* loaded from: classes.dex */
public class C4239m0 implements DecorToolbar {

    /* renamed from: a */
    public Toolbar f16741a;

    /* renamed from: b */
    public int f16742b;

    /* renamed from: c */
    public View f16743c;

    /* renamed from: d */
    public View f16744d;

    /* renamed from: e */
    public Drawable f16745e;

    /* renamed from: f */
    public Drawable f16746f;

    /* renamed from: g */
    public Drawable f16747g;

    /* renamed from: h */
    public boolean f16748h;

    /* renamed from: i */
    public CharSequence f16749i;

    /* renamed from: j */
    public CharSequence f16750j;

    /* renamed from: k */
    public CharSequence f16751k;

    /* renamed from: l */
    public Window.Callback f16752l;

    /* renamed from: m */
    public boolean f16753m;

    /* renamed from: n */
    public ActionMenuPresenter f16754n;

    /* renamed from: o */
    public int f16755o;

    /* renamed from: p */
    public Drawable f16756p;

    /* compiled from: ToolbarWidgetWrapper.java */
    /* renamed from: tencent.p.m0$a */
    /* loaded from: classes.dex */
    public class C4240a extends ViewPropertyAnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f16757a = false;

        /* renamed from: b */
        public final /* synthetic */ int f16758b;

        public C4240a(int i) {
            this.f16758b = i;
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListenerAdapter, tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo5150a(View view) {
            this.f16757a = true;
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo5149b(View view) {
            if (!this.f16757a) {
                C4239m0.this.f16741a.setVisibility(this.f16758b);
            }
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListenerAdapter, tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo5148c(View view) {
            C4239m0.this.f16741a.setVisibility(0);
        }
    }

    public C4239m0(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.f16755o = 0;
        this.f16741a = toolbar;
        this.f16749i = toolbar.getTitle();
        this.f16750j = toolbar.getSubtitle();
        this.f16748h = this.f16749i != null;
        this.f16747g = toolbar.getNavigationIcon();
        String str = null;
        TintTypedArray r = TintTypedArray.m5157r(toolbar.getContext(), null, C2348b.f10440a, R.attr.actionBarStyle, 0);
        int i = 15;
        this.f16756p = r.m5168g(15);
        if (z) {
            CharSequence o = r.m5160o(27);
            if (!TextUtils.isEmpty(o)) {
                this.f16748h = true;
                this.f16749i = o;
                if ((this.f16742b & 8) != 0) {
                    this.f16741a.setTitle(o);
                }
            }
            CharSequence o2 = r.m5160o(25);
            if (!TextUtils.isEmpty(o2)) {
                this.f16750j = o2;
                if ((this.f16742b & 8) != 0) {
                    this.f16741a.setSubtitle(o2);
                }
            }
            Drawable g = r.m5168g(20);
            if (g != null) {
                this.f16746f = g;
                m5153A();
            }
            Drawable g2 = r.m5168g(17);
            if (g2 != null) {
                this.f16745e = g2;
                m5153A();
            }
            if (this.f16747g == null && (drawable = this.f16756p) != null) {
                this.f16747g = drawable;
                m5151z();
            }
            mo5092p(r.m5165j(10, 0));
            int m = r.m5162m(9, 0);
            if (m != 0) {
                View inflate = LayoutInflater.from(this.f16741a.getContext()).inflate(m, (ViewGroup) this.f16741a, false);
                View view = this.f16744d;
                if (!(view == null || (this.f16742b & 16) == 0)) {
                    this.f16741a.removeView(view);
                }
                this.f16744d = inflate;
                if (!(inflate == null || (this.f16742b & 16) == 0)) {
                    this.f16741a.addView(inflate);
                }
                mo5092p(this.f16742b | 16);
            }
            int l = r.m5163l(13, 0);
            if (l > 0) {
                ViewGroup.LayoutParams layoutParams = this.f16741a.getLayoutParams();
                layoutParams.height = l;
                this.f16741a.setLayoutParams(layoutParams);
            }
            int e = r.m5170e(7, -1);
            int e2 = r.m5170e(3, -1);
            if (e >= 0 || e2 >= 0) {
                Toolbar toolbar2 = this.f16741a;
                int max = Math.max(e, 0);
                int max2 = Math.max(e2, 0);
                toolbar2.m12455d();
                toolbar2.f485t.m5214a(max, max2);
            }
            int m2 = r.m5162m(28, 0);
            if (m2 != 0) {
                Toolbar toolbar3 = this.f16741a;
                Context context = toolbar3.getContext();
                toolbar3.f477l = m2;
                TextView textView = toolbar3.f466b;
                if (textView != null) {
                    textView.setTextAppearance(context, m2);
                }
            }
            int m3 = r.m5162m(26, 0);
            if (m3 != 0) {
                Toolbar toolbar4 = this.f16741a;
                Context context2 = toolbar4.getContext();
                toolbar4.f478m = m3;
                TextView textView2 = toolbar4.f468c;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, m3);
                }
            }
            int m4 = r.m5162m(22, 0);
            if (m4 != 0) {
                this.f16741a.setPopupTheme(m4);
            }
        } else {
            if (this.f16741a.getNavigationIcon() != null) {
                this.f16756p = this.f16741a.getNavigationIcon();
            } else {
                i = 11;
            }
            this.f16742b = i;
        }
        r.f16731b.recycle();
        if (R.string.abc_action_bar_up_description != this.f16755o) {
            this.f16755o = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(this.f16741a.getNavigationContentDescription())) {
                int i2 = this.f16755o;
                this.f16751k = i2 != 0 ? mo5105c().getString(i2) : str;
                m5152y();
            }
        }
        this.f16751k = this.f16741a.getNavigationContentDescription();
        this.f16741a.setNavigationOnClickListener(new ToolbarWidgetWrapper(this));
    }

    /* renamed from: A */
    public final void m5153A() {
        Drawable drawable;
        int i = this.f16742b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.f16746f;
            if (drawable == null) {
                drawable = this.f16745e;
            }
        } else {
            drawable = this.f16745e;
        }
        this.f16741a.setLogo(drawable);
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: a */
    public void mo5107a(Menu menu, MenuPresenter.AbstractC3581a aVar) {
        MenuItemImpl iVar;
        if (this.f16754n == null) {
            ActionMenuPresenter cVar = new ActionMenuPresenter(this.f16741a.getContext());
            this.f16754n = cVar;
            cVar.f15076i = R.id.action_menu_presenter;
        }
        ActionMenuPresenter cVar2 = this.f16754n;
        cVar2.f15072e = aVar;
        Toolbar toolbar = this.f16741a;
        MenuBuilder gVar = (MenuBuilder) menu;
        if (gVar != null || toolbar.f464a != null) {
            toolbar.m12453f();
            MenuBuilder gVar2 = toolbar.f464a.f207p;
            if (gVar2 != gVar) {
                if (gVar2 != null) {
                    gVar2.m6660u(toolbar.f460T);
                    gVar2.m6660u(toolbar.f461U);
                }
                if (toolbar.f461U == null) {
                    toolbar.f461U = new Toolbar.C0081d();
                }
                cVar2.f16651r = true;
                if (gVar != null) {
                    gVar.m6671b(cVar2, toolbar.f475j);
                    gVar.m6671b(toolbar.f461U, toolbar.f475j);
                } else {
                    cVar2.mo5231b(toolbar.f475j, null);
                    Toolbar.C0081d dVar = toolbar.f461U;
                    MenuBuilder gVar3 = dVar.f492a;
                    if (!(gVar3 == null || (iVar = dVar.f493b) == null)) {
                        gVar3.mo6614d(iVar);
                    }
                    dVar.f492a = null;
                    cVar2.mo5227f(true);
                    toolbar.f461U.mo5227f(true);
                }
                toolbar.f464a.setPopupTheme(toolbar.f476k);
                toolbar.f464a.setPresenter(cVar2);
                toolbar.f460T = cVar2;
            }
        }
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: b */
    public boolean mo5106b() {
        return this.f16741a.m12443p();
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: c */
    public Context mo5105c() {
        return this.f16741a.getContext();
    }

    @Override // tencent.p488p.DecorToolbar
    public void collapseActionView() {
        Toolbar.C0081d dVar = this.f16741a.f461U;
        MenuItemImpl iVar = dVar == null ? null : dVar.f493b;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: d */
    public void mo5104d() {
        this.f16753m = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // tencent.p488p.DecorToolbar
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo5103e() {
        /*
            r4 = this;
            androidx.appcompat.widget.Toolbar r0 = r4.f16741a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f464a
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L22
            tencent.p.c r0 = r0.f211t
            if (r0 == 0) goto L1e
            tencent.p.c$c r3 = r0.f16656w
            if (r3 != 0) goto L19
            boolean r0 = r0.m5221o()
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = r2
            goto L1a
        L19:
            r0 = r1
        L1a:
            if (r0 == 0) goto L1e
            r0 = r1
            goto L1f
        L1e:
            r0 = r2
        L1f:
            if (r0 == 0) goto L22
            goto L23
        L22:
            r1 = r2
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p488p.C4239m0.mo5103e():boolean");
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: f */
    public boolean mo5102f() {
        ActionMenuView actionMenuView = this.f16741a.f464a;
        if (actionMenuView != null) {
            ActionMenuPresenter cVar = actionMenuView.f211t;
            if (cVar != null && cVar.m5223m()) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: g */
    public boolean mo5101g() {
        return this.f16741a.m12437v();
    }

    @Override // tencent.p488p.DecorToolbar
    public CharSequence getTitle() {
        return this.f16741a.getTitle();
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: h */
    public boolean mo5100h() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f16741a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f464a) != null && actionMenuView.f210s;
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: i */
    public void mo5099i() {
        ActionMenuPresenter cVar;
        ActionMenuView actionMenuView = this.f16741a.f464a;
        if (actionMenuView != null && (cVar = actionMenuView.f211t) != null) {
            cVar.m5228e();
        }
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: j */
    public void mo5098j(MenuPresenter.AbstractC3581a aVar, MenuBuilder.AbstractC3572a aVar2) {
        Toolbar toolbar = this.f16741a;
        toolbar.f462V = aVar;
        toolbar.f463W = aVar2;
        ActionMenuView actionMenuView = toolbar.f464a;
        if (actionMenuView != null) {
            actionMenuView.f212u = aVar;
            actionMenuView.f213v = aVar2;
        }
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: k */
    public void mo5097k(int i) {
        this.f16741a.setVisibility(i);
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: l */
    public void mo5096l(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f16743c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f16741a;
            if (parent == toolbar) {
                toolbar.removeView(this.f16743c);
            }
        }
        this.f16743c = null;
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: m */
    public ViewGroup mo5095m() {
        return this.f16741a;
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: n */
    public void mo5094n(boolean z) {
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: o */
    public boolean mo5093o() {
        Toolbar.C0081d dVar = this.f16741a.f461U;
        return (dVar == null || dVar.f493b == null) ? false : true;
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: p */
    public void mo5092p(int i) {
        View view;
        int i2 = this.f16742b ^ i;
        this.f16742b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m5152y();
                }
                m5151z();
            }
            if ((i2 & 3) != 0) {
                m5153A();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f16741a.setTitle(this.f16749i);
                    this.f16741a.setSubtitle(this.f16750j);
                } else {
                    this.f16741a.setTitle((CharSequence) null);
                    this.f16741a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.f16744d) != null) {
                if ((i & 16) != 0) {
                    this.f16741a.addView(view);
                } else {
                    this.f16741a.removeView(view);
                }
            }
        }
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: q */
    public int mo5091q() {
        return this.f16742b;
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: r */
    public Menu mo5090r() {
        return this.f16741a.getMenu();
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: s */
    public void mo5089s(int i) {
        this.f16746f = i != 0 ? AppCompatResources.m7561a(mo5105c(), i) : null;
        m5153A();
    }

    @Override // tencent.p488p.DecorToolbar
    public void setIcon(int i) {
        this.f16745e = i != 0 ? AppCompatResources.m7561a(mo5105c(), i) : null;
        m5153A();
    }

    @Override // tencent.p488p.DecorToolbar
    public void setWindowCallback(Window.Callback callback) {
        this.f16752l = callback;
    }

    @Override // tencent.p488p.DecorToolbar
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f16748h) {
            this.f16749i = charSequence;
            if ((this.f16742b & 8) != 0) {
                this.f16741a.setTitle(charSequence);
            }
        }
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: t */
    public int mo5088t() {
        return 0;
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: u */
    public ViewPropertyAnimatorCompat mo5087u(int i, long j) {
        ViewPropertyAnimatorCompat b = ViewCompat.m6537b(this.f16741a);
        b.m6507a(i == 0 ? 1.0f : 0.0f);
        b.m6505c(j);
        C4240a aVar = new C4240a(i);
        View view = b.f15300a.get();
        if (view != null) {
            b.m6503e(view, aVar);
        }
        return b;
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: v */
    public void mo5086v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: w */
    public void mo5085w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // tencent.p488p.DecorToolbar
    /* renamed from: x */
    public void mo5084x(boolean z) {
        this.f16741a.setCollapsible(z);
    }

    /* renamed from: y */
    public final void m5152y() {
        if ((this.f16742b & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f16751k)) {
            this.f16741a.setNavigationContentDescription(this.f16755o);
        } else {
            this.f16741a.setNavigationContentDescription(this.f16751k);
        }
    }

    /* renamed from: z */
    public final void m5151z() {
        if ((this.f16742b & 4) != 0) {
            Toolbar toolbar = this.f16741a;
            Drawable drawable = this.f16747g;
            if (drawable == null) {
                drawable = this.f16756p;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f16741a.setNavigationIcon((Drawable) null);
    }

    @Override // tencent.p488p.DecorToolbar
    public void setIcon(Drawable drawable) {
        this.f16745e = drawable;
        m5153A();
    }
}
