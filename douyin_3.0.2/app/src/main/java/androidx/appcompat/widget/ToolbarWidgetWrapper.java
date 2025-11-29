package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.view.menu.ActionMenuItem;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.ag */
/* loaded from: classes.dex */
public class ToolbarWidgetWrapper implements DecorToolbar {

    /* renamed from: e */
    private static final String f1477e = "ToolbarWidgetWrapper";

    /* renamed from: f */
    private static final int f1478f = 3;

    /* renamed from: g */
    private static final long f1479g = 200;

    /* renamed from: a */
    Toolbar f1480a;

    /* renamed from: b */
    CharSequence f1481b;

    /* renamed from: c */
    Window.Callback f1482c;

    /* renamed from: d */
    boolean f1483d;

    /* renamed from: h */
    private int f1484h;

    /* renamed from: i */
    private View f1485i;

    /* renamed from: j */
    private Spinner f1486j;

    /* renamed from: k */
    private View f1487k;

    /* renamed from: l */
    private Drawable f1488l;

    /* renamed from: m */
    private Drawable f1489m;

    /* renamed from: n */
    private Drawable f1490n;

    /* renamed from: o */
    private boolean f1491o;

    /* renamed from: p */
    private CharSequence f1492p;

    /* renamed from: q */
    private CharSequence f1493q;

    /* renamed from: r */
    private ActionMenuPresenter f1494r;

    /* renamed from: s */
    private int f1495s;

    /* renamed from: t */
    private int f1496t;

    /* renamed from: u */
    private Drawable f1497u;

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo37552b(boolean z) {
    }

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z) {
        this(toolbar, z, C0060R.string.abc_action_bar_up_description, C0060R.C0061drawable.abc_ic_ab_back_material);
    }

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.f1495s = 0;
        this.f1496t = 0;
        this.f1480a = toolbar;
        this.f1481b = toolbar.getTitle();
        this.f1492p = toolbar.getSubtitle();
        this.f1491o = this.f1481b != null;
        this.f1490n = toolbar.getNavigationIcon();
        TintTypedArray a = TintTypedArray.m37787a(toolbar.getContext(), null, C0060R.styleable.ActionBar, C0060R.attr.actionBarStyle, 0);
        this.f1497u = a.m37797a(C0060R.styleable.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence d = a.m37778d(C0060R.styleable.ActionBar_title);
            if (!TextUtils.isEmpty(d)) {
                mo37553b(d);
            }
            CharSequence d2 = a.m37778d(C0060R.styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(d2)) {
                mo37548c(d2);
            }
            Drawable a2 = a.m37797a(C0060R.styleable.ActionBar_logo);
            if (a2 != null) {
                mo37555b(a2);
            }
            Drawable a3 = a.m37797a(C0060R.styleable.ActionBar_icon);
            if (a3 != null) {
                mo37567a(a3);
            }
            if (this.f1490n == null && (drawable = this.f1497u) != null) {
                mo37549c(drawable);
            }
            mo37550c(a.m37795a(C0060R.styleable.ActionBar_displayOptions, 0));
            int g = a.m37769g(C0060R.styleable.ActionBar_customNavigationLayout, 0);
            if (g != 0) {
                mo37564a(LayoutInflater.from(this.f1480a.getContext()).inflate(g, (ViewGroup) this.f1480a, false));
                mo37550c(this.f1484h | 16);
            }
            int f = a.m37771f(C0060R.styleable.ActionBar_height, 0);
            if (f > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1480a.getLayoutParams();
                layoutParams.height = f;
                this.f1480a.setLayoutParams(layoutParams);
            }
            int d3 = a.m37777d(C0060R.styleable.ActionBar_contentInsetStart, -1);
            int d4 = a.m37777d(C0060R.styleable.ActionBar_contentInsetEnd, -1);
            if (d3 >= 0 || d4 >= 0) {
                this.f1480a.m37879a(Math.max(d3, 0), Math.max(d4, 0));
            }
            int g2 = a.m37769g(C0060R.styleable.ActionBar_titleTextStyle, 0);
            if (g2 != 0) {
                Toolbar toolbar2 = this.f1480a;
                toolbar2.m37877a(toolbar2.getContext(), g2);
            }
            int g3 = a.m37769g(C0060R.styleable.ActionBar_subtitleTextStyle, 0);
            if (g3 != 0) {
                Toolbar toolbar3 = this.f1480a;
                toolbar3.m37861b(toolbar3.getContext(), g3);
            }
            int g4 = a.m37769g(C0060R.styleable.ActionBar_popupTheme, 0);
            if (g4 != 0) {
                this.f1480a.setPopupTheme(g4);
            }
        } else {
            this.f1484h = m37764B();
        }
        a.m37776e();
        mo37533i(i);
        this.f1493q = this.f1480a.getNavigationContentDescription();
        this.f1480a.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ag.1

            /* renamed from: a */
            final ActionMenuItem f1498a;

            {
                this.f1498a = new ActionMenuItem(ToolbarWidgetWrapper.this.f1480a.getContext(), 0, 16908332, 0, 0, ToolbarWidgetWrapper.this.f1481b);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ToolbarWidgetWrapper.this.f1482c != null && ToolbarWidgetWrapper.this.f1483d) {
                    ToolbarWidgetWrapper.this.f1482c.onMenuItemSelected(0, this.f1498a);
                }
            }
        });
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: i */
    public void mo37533i(int i) {
        if (i != this.f1496t) {
            this.f1496t = i;
            if (TextUtils.isEmpty(this.f1480a.getNavigationContentDescription())) {
                mo37535h(this.f1496t);
            }
        }
    }

    /* renamed from: B */
    private int m37764B() {
        if (this.f1480a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1497u = this.f1480a.getNavigationIcon();
        return 15;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public ViewGroup mo37570a() {
        return this.f1480a;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public Context mo37557b() {
        return this.f1480a.getContext();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public boolean mo37551c() {
        return this.f1480a.m37849h();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: d */
    public void mo37547d() {
        this.f1480a.m37848i();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37563a(Window.Callback callback) {
        this.f1482c = callback;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37559a(CharSequence charSequence) {
        if (!this.f1491o) {
            m37759e(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: e */
    public CharSequence mo37543e() {
        return this.f1480a.getTitle();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo37553b(CharSequence charSequence) {
        this.f1491o = true;
        m37759e(charSequence);
    }

    /* renamed from: e */
    private void m37759e(CharSequence charSequence) {
        this.f1481b = charSequence;
        if ((this.f1484h & 8) != 0) {
            this.f1480a.setTitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: f */
    public CharSequence mo37540f() {
        return this.f1480a.getSubtitle();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public void mo37548c(CharSequence charSequence) {
        this.f1492p = charSequence;
        if ((this.f1484h & 8) != 0) {
            this.f1480a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: g */
    public void mo37538g() {
        Log.i(f1477e, "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: h */
    public void mo37536h() {
        Log.i(f1477e, "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: i */
    public boolean mo37534i() {
        return this.f1488l != null;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: j */
    public boolean mo37532j() {
        return this.f1489m != null;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37569a(int i) {
        mo37567a(i != 0 ? AppCompatResources.m38901b(mo37557b(), i) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37567a(Drawable drawable) {
        this.f1488l = drawable;
        m37763C();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo37556b(int i) {
        mo37555b(i != 0 ? AppCompatResources.m38901b(mo37557b(), i) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo37555b(Drawable drawable) {
        this.f1489m = drawable;
        m37763C();
    }

    /* renamed from: C */
    private void m37763C() {
        Drawable drawable;
        int i = this.f1484h;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.f1489m;
            if (drawable == null) {
                drawable = this.f1488l;
            }
        } else {
            drawable = this.f1488l;
        }
        this.f1480a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: k */
    public boolean mo37530k() {
        return this.f1480a.m37881a();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: l */
    public boolean mo37529l() {
        return this.f1480a.m37864b();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: m */
    public boolean mo37528m() {
        return this.f1480a.m37858c();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: n */
    public boolean mo37527n() {
        return this.f1480a.m37855d();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: o */
    public boolean mo37526o() {
        return this.f1480a.m37853e();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: p */
    public void mo37525p() {
        this.f1483d = true;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37565a(Menu menu, MenuPresenter.AbstractC0159a aVar) {
        if (this.f1494r == null) {
            this.f1494r = new ActionMenuPresenter(this.f1480a.getContext());
            this.f1494r.m38332a(C0060R.C0062id.action_menu_presenter);
        }
        this.f1494r.mo14683a(aVar);
        this.f1480a.m37868a((MenuBuilder) menu, this.f1494r);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: q */
    public void mo37524q() {
        this.f1480a.m37851f();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: r */
    public int mo37523r() {
        return this.f1484h;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public void mo37550c(int i) {
        View view;
        int i2 = this.f1484h ^ i;
        this.f1484h = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m37760F();
                }
                m37761E();
            }
            if ((i2 & 3) != 0) {
                m37763C();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f1480a.setTitle(this.f1481b);
                    this.f1480a.setSubtitle(this.f1492p);
                } else {
                    this.f1480a.setTitle((CharSequence) null);
                    this.f1480a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.f1487k) != null) {
                if ((i & 16) != 0) {
                    this.f1480a.addView(view);
                } else {
                    this.f1480a.removeView(view);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37560a(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1485i;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1480a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1485i);
            }
        }
        this.f1485i = scrollingTabContainerView;
        if (scrollingTabContainerView != null && this.f1495s == 2) {
            this.f1480a.addView(this.f1485i, 0);
            Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f1485i.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.f78a = 8388691;
            scrollingTabContainerView.setAllowCollapse(true);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: s */
    public boolean mo37522s() {
        return this.f1485i != null;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: t */
    public boolean mo37521t() {
        return this.f1480a.m37850g();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37558a(boolean z) {
        this.f1480a.setCollapsible(z);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: u */
    public int mo37520u() {
        return this.f1495s;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: d */
    public void mo37546d(int i) {
        int i2 = this.f1495s;
        if (i != i2) {
            switch (i2) {
                case 1:
                    Spinner spinner = this.f1486j;
                    if (spinner != null) {
                        ViewParent parent = spinner.getParent();
                        Toolbar toolbar = this.f1480a;
                        if (parent == toolbar) {
                            toolbar.removeView(this.f1486j);
                            break;
                        }
                    }
                    break;
                case 2:
                    View view = this.f1485i;
                    if (view != null) {
                        ViewParent parent2 = view.getParent();
                        Toolbar toolbar2 = this.f1480a;
                        if (parent2 == toolbar2) {
                            toolbar2.removeView(this.f1485i);
                            break;
                        }
                    }
                    break;
            }
            this.f1495s = i;
            switch (i) {
                case 0:
                    return;
                case 1:
                    m37762D();
                    this.f1480a.addView(this.f1486j, 0);
                    return;
                case 2:
                    View view2 = this.f1485i;
                    if (view2 != null) {
                        this.f1480a.addView(view2, 0);
                        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f1485i.getLayoutParams();
                        layoutParams.width = -2;
                        layoutParams.height = -2;
                        layoutParams.f78a = 8388691;
                        return;
                    }
                    return;
                default:
                    throw new IllegalArgumentException("Invalid navigation mode " + i);
            }
        }
    }

    /* renamed from: D */
    private void m37762D() {
        if (this.f1486j == null) {
            this.f1486j = new AppCompatSpinner(mo37557b(), null, C0060R.attr.actionDropDownStyle);
            this.f1486j.setLayoutParams(new Toolbar.LayoutParams(-2, -2, 8388627));
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37562a(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        m37762D();
        this.f1486j.setAdapter(spinnerAdapter);
        this.f1486j.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: e */
    public void mo37542e(int i) {
        Spinner spinner = this.f1486j;
        if (spinner != null) {
            spinner.setSelection(i);
            return;
        }
        throw new IllegalStateException("Can't set dropdown selected position without an adapter");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: v */
    public int mo37519v() {
        Spinner spinner = this.f1486j;
        if (spinner != null) {
            return spinner.getSelectedItemPosition();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: w */
    public int mo37518w() {
        Spinner spinner = this.f1486j;
        if (spinner != null) {
            return spinner.getCount();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37564a(View view) {
        View view2 = this.f1487k;
        if (!(view2 == null || (this.f1484h & 16) == 0)) {
            this.f1480a.removeView(view2);
        }
        this.f1487k = view;
        if (view != null && (this.f1484h & 16) != 0) {
            this.f1480a.addView(this.f1487k);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: x */
    public View mo37517x() {
        return this.f1487k;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: f */
    public void mo37539f(int i) {
        ViewPropertyAnimatorCompat a = mo37568a(i, f1479g);
        if (a != null) {
            a.m34815e();
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public ViewPropertyAnimatorCompat mo37568a(final int i, long j) {
        return ViewCompat.m35344F(this.f1480a).m34830a(i == 0 ? 1.0f : 0.0f).m34829a(j).m34826a(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ag.2

            /* renamed from: c */
            private boolean f1502c = false;

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* renamed from: a */
            public void mo28499a(View view) {
                ToolbarWidgetWrapper.this.f1480a.setVisibility(0);
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* renamed from: b */
            public void mo28498b(View view) {
                if (!this.f1502c) {
                    ToolbarWidgetWrapper.this.f1480a.setVisibility(i);
                }
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* renamed from: c */
            public void mo34793c(View view) {
                this.f1502c = true;
            }
        });
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public void mo37549c(Drawable drawable) {
        this.f1490n = drawable;
        m37761E();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: g */
    public void mo37537g(int i) {
        mo37549c(i != 0 ? AppCompatResources.m38901b(mo37557b(), i) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: d */
    public void mo37545d(Drawable drawable) {
        if (this.f1497u != drawable) {
            this.f1497u = drawable;
            m37761E();
        }
    }

    /* renamed from: E */
    private void m37761E() {
        if ((this.f1484h & 4) != 0) {
            Toolbar toolbar = this.f1480a;
            Drawable drawable = this.f1490n;
            if (drawable == null) {
                drawable = this.f1497u;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f1480a.setNavigationIcon((Drawable) null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: d */
    public void mo37544d(CharSequence charSequence) {
        this.f1493q = charSequence;
        m37760F();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: h */
    public void mo37535h(int i) {
        mo37544d(i == 0 ? null : mo37557b().getString(i));
    }

    /* renamed from: F */
    private void m37760F() {
        if ((this.f1484h & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f1493q)) {
            this.f1480a.setNavigationContentDescription(this.f1496t);
        } else {
            this.f1480a.setNavigationContentDescription(this.f1493q);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37566a(SparseArray<Parcelable> sparseArray) {
        this.f1480a.saveHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo37554b(SparseArray<Parcelable> sparseArray) {
        this.f1480a.restoreHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: e */
    public void mo37541e(Drawable drawable) {
        ViewCompat.m35300a(this.f1480a, drawable);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: y */
    public int mo37516y() {
        return this.f1480a.getHeight();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: j */
    public void mo37531j(int i) {
        this.f1480a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: z */
    public int mo37515z() {
        return this.f1480a.getVisibility();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo37561a(MenuPresenter.AbstractC0159a aVar, MenuBuilder.AbstractC0150a aVar2) {
        this.f1480a.m37867a(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: A */
    public Menu mo37571A() {
        return this.f1480a.getMenu();
    }
}
