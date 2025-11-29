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
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.ActionMenuItem;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/* loaded from: classes.dex */
public class ToolbarWidgetWrapper implements DecorToolbar {

    /* renamed from: a */
    public Toolbar f1402a;

    /* renamed from: b */
    public int f1403b;

    /* renamed from: c */
    public View f1404c;

    /* renamed from: d */
    public View f1405d;

    /* renamed from: e */
    public Drawable f1406e;

    /* renamed from: f */
    public Drawable f1407f;

    /* renamed from: g */
    public Drawable f1408g;

    /* renamed from: h */
    public boolean f1409h;

    /* renamed from: i */
    public CharSequence f1410i;

    /* renamed from: j */
    public CharSequence f1411j;

    /* renamed from: k */
    public CharSequence f1412k;

    /* renamed from: l */
    public Window.Callback f1413l;

    /* renamed from: m */
    public boolean f1414m;

    /* renamed from: n */
    public ActionMenuPresenter f1415n;

    /* renamed from: o */
    public int f1416o;

    /* renamed from: p */
    public int f1417p;

    /* renamed from: q */
    public Drawable f1418q;

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z) {
        this(toolbar, z, C0072R.string.abc_action_bar_up_description, C0072R.C0075drawable.abc_ic_ab_back_material);
    }

    /* renamed from: a */
    public void m41622a(Drawable drawable) {
        this.f1407f = drawable;
        m41590s();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo41616a(boolean z) {
    }

    /* renamed from: b */
    public void m41612b(CharSequence charSequence) {
        this.f1411j = charSequence;
        if ((this.f1403b & 8) != 0) {
            this.f1402a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public Context mo41610c() {
        return this.f1402a.getContext();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void collapseActionView() {
        this.f1402a.m41645c();
    }

    /* renamed from: d */
    public void m41606d(int i) {
        if (i != this.f1417p) {
            this.f1417p = i;
            if (TextUtils.isEmpty(this.f1402a.getNavigationContentDescription())) {
                mo41614b(this.f1417p);
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: e */
    public boolean mo41604e() {
        return this.f1402a.m41631n();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: f */
    public void mo41603f() {
        this.f1414m = true;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: g */
    public boolean mo41602g() {
        return this.f1402a.m41632m();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public CharSequence getTitle() {
        return this.f1402a.getTitle();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: h */
    public boolean mo41601h() {
        return this.f1402a.m41634k();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: i */
    public Menu mo41600i() {
        return this.f1402a.getMenu();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: j */
    public int mo41599j() {
        return this.f1416o;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: k */
    public ViewGroup mo41598k() {
        return this.f1402a;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: l */
    public void mo41597l() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: m */
    public void mo41596m() {
        this.f1402a.m41642d();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: n */
    public int mo41595n() {
        return this.f1403b;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: o */
    public void mo41594o() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    /* renamed from: p */
    public final int m41593p() {
        if (this.f1402a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1418q = this.f1402a.getNavigationIcon();
        return 15;
    }

    /* renamed from: q */
    public final void m41592q() {
        if ((this.f1403b & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f1412k)) {
            this.f1402a.setNavigationContentDescription(this.f1417p);
        } else {
            this.f1402a.setNavigationContentDescription(this.f1412k);
        }
    }

    /* renamed from: r */
    public final void m41591r() {
        if ((this.f1403b & 4) != 0) {
            Toolbar toolbar = this.f1402a;
            Drawable drawable = this.f1408g;
            if (drawable == null) {
                drawable = this.f1418q;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f1402a.setNavigationIcon((Drawable) null);
    }

    /* renamed from: s */
    public final void m41590s() {
        Drawable drawable;
        int i = this.f1403b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.f1407f;
            if (drawable == null) {
                drawable = this.f1406e;
            }
        } else {
            drawable = this.f1406e;
        }
        this.f1402a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setIcon(int i) {
        setIcon(i != 0 ? AppCompatResources.m42475c(mo41610c(), i) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setVisibility(int i) {
        this.f1402a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setWindowCallback(Window.Callback callback) {
        this.f1413l = callback;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f1409h) {
            m41605d(charSequence);
        }
    }

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.f1416o = 0;
        this.f1417p = 0;
        this.f1402a = toolbar;
        this.f1410i = toolbar.getTitle();
        this.f1411j = toolbar.getSubtitle();
        this.f1409h = this.f1410i != null;
        this.f1408g = toolbar.getNavigationIcon();
        TintTypedArray a = TintTypedArray.m41679a(toolbar.getContext(), null, C0072R.styleable.ActionBar, C0072R.attr.actionBarStyle, 0);
        this.f1418q = a.m41677b(C0072R.styleable.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence e = a.m41670e(C0072R.styleable.ActionBar_title);
            if (!TextUtils.isEmpty(e)) {
                m41608c(e);
            }
            CharSequence e2 = a.m41670e(C0072R.styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(e2)) {
                m41612b(e2);
            }
            Drawable b = a.m41677b(C0072R.styleable.ActionBar_logo);
            if (b != null) {
                m41622a(b);
            }
            Drawable b2 = a.m41677b(C0072R.styleable.ActionBar_icon);
            if (b2 != null) {
                setIcon(b2);
            }
            if (this.f1408g == null && (drawable = this.f1418q) != null) {
                m41613b(drawable);
            }
            mo41624a(a.m41671d(C0072R.styleable.ActionBar_displayOptions, 0));
            int g = a.m41665g(C0072R.styleable.ActionBar_customNavigationLayout, 0);
            if (g != 0) {
                m41620a(LayoutInflater.from(this.f1402a.getContext()).inflate(g, (ViewGroup) this.f1402a, false));
                mo41624a(this.f1403b | 16);
            }
            int f = a.m41667f(C0072R.styleable.ActionBar_height, 0);
            if (f > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1402a.getLayoutParams();
                layoutParams.height = f;
                this.f1402a.setLayoutParams(layoutParams);
            }
            int b3 = a.m41675b(C0072R.styleable.ActionBar_contentInsetStart, -1);
            int b4 = a.m41675b(C0072R.styleable.ActionBar_contentInsetEnd, -1);
            if (b3 >= 0 || b4 >= 0) {
                this.f1402a.m41662a(Math.max(b3, 0), Math.max(b4, 0));
            }
            int g2 = a.m41665g(C0072R.styleable.ActionBar_titleTextStyle, 0);
            if (g2 != 0) {
                Toolbar toolbar2 = this.f1402a;
                toolbar2.m41648b(toolbar2.getContext(), g2);
            }
            int g3 = a.m41665g(C0072R.styleable.ActionBar_subtitleTextStyle, 0);
            if (g3 != 0) {
                Toolbar toolbar3 = this.f1402a;
                toolbar3.m41661a(toolbar3.getContext(), g3);
            }
            int g4 = a.m41665g(C0072R.styleable.ActionBar_popupTheme, 0);
            if (g4 != 0) {
                this.f1402a.setPopupTheme(g4);
            }
        } else {
            this.f1403b = m41593p();
        }
        a.m41678b();
        m41606d(i);
        this.f1412k = this.f1402a.getNavigationContentDescription();
        this.f1402a.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ToolbarWidgetWrapper.1

            /* renamed from: a */
            public final ActionMenuItem f1419a;

            {
                this.f1419a = new ActionMenuItem(ToolbarWidgetWrapper.this.f1402a.getContext(), 0, 16908332, 0, 0, ToolbarWidgetWrapper.this.f1410i);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ToolbarWidgetWrapper toolbarWidgetWrapper = ToolbarWidgetWrapper.this;
                Window.Callback callback = toolbarWidgetWrapper.f1413l;
                if (callback != null && toolbarWidgetWrapper.f1414m) {
                    callback.onMenuItemSelected(0, this.f1419a);
                }
            }
        });
    }

    /* renamed from: c */
    public void m41608c(CharSequence charSequence) {
        this.f1409h = true;
        m41605d(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setIcon(Drawable drawable) {
        this.f1406e = drawable;
        m41590s();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public boolean mo41625a() {
        return this.f1402a.m41650b();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo41621a(Menu menu, MenuPresenter.Callback callback) {
        if (this.f1415n == null) {
            this.f1415n = new ActionMenuPresenter(this.f1402a.getContext());
            this.f1415n.m42340a(C0072R.C0076id.action_menu_presenter);
        }
        this.f1415n.mo42210a(callback);
        this.f1402a.m41654a((MenuBuilder) menu, this.f1415n);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public boolean mo41615b() {
        return this.f1402a.m41633l();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public void mo41609c(int i) {
        m41622a(i != 0 ? AppCompatResources.m42475c(mo41610c(), i) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo41611b(boolean z) {
        this.f1402a.setCollapsible(z);
    }

    /* renamed from: d */
    public final void m41605d(CharSequence charSequence) {
        this.f1410i = charSequence;
        if ((this.f1403b & 8) != 0) {
            this.f1402a.setTitle(charSequence);
        }
    }

    /* renamed from: b */
    public void m41613b(Drawable drawable) {
        this.f1408g = drawable;
        m41591r();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo41614b(int i) {
        m41617a(i == 0 ? null : mo41610c().getString(i));
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: d */
    public boolean mo41607d() {
        return this.f1402a.m41627r();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo41624a(int i) {
        View view;
        int i2 = this.f1403b ^ i;
        this.f1403b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m41592q();
                }
                m41591r();
            }
            if ((i2 & 3) != 0) {
                m41590s();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f1402a.setTitle(this.f1410i);
                    this.f1402a.setSubtitle(this.f1411j);
                } else {
                    this.f1402a.setTitle((CharSequence) null);
                    this.f1402a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.f1405d) != null) {
                if ((i & 16) != 0) {
                    this.f1402a.addView(view);
                } else {
                    this.f1402a.removeView(view);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo41618a(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1404c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1402a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1404c);
            }
        }
        this.f1404c = scrollingTabContainerView;
        if (scrollingTabContainerView != null && this.f1416o == 2) {
            this.f1402a.addView(this.f1404c, 0);
            Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f1404c.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            layoutParams.f110a = 8388691;
            scrollingTabContainerView.setAllowCollapse(true);
        }
    }

    /* renamed from: a */
    public void m41620a(View view) {
        View view2 = this.f1405d;
        if (!(view2 == null || (this.f1403b & 16) == 0)) {
            this.f1402a.removeView(view2);
        }
        this.f1405d = view;
        if (view != null && (this.f1403b & 16) != 0) {
            this.f1402a.addView(this.f1405d);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public ViewPropertyAnimatorCompat mo41623a(final int i, long j) {
        return ViewCompat.m39655a(this.f1402a).m39535a(i == 0 ? 1.0f : 0.0f).m39534a(j).m39531a(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ToolbarWidgetWrapper.2

            /* renamed from: a */
            public boolean f1420a = false;

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* renamed from: a */
            public void mo39525a(View view) {
                this.f1420a = true;
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* renamed from: b */
            public void mo39524b(View view) {
                if (!this.f1420a) {
                    ToolbarWidgetWrapper.this.f1402a.setVisibility(i);
                }
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* renamed from: c */
            public void mo39523c(View view) {
                ToolbarWidgetWrapper.this.f1402a.setVisibility(0);
            }
        });
    }

    /* renamed from: a */
    public void m41617a(CharSequence charSequence) {
        this.f1412k = charSequence;
        m41592q();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo41619a(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f1402a.m41653a(callback, callback2);
    }
}
