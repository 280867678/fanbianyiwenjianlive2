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
    private static final String f1471e = "ToolbarWidgetWrapper";

    /* renamed from: f */
    private static final int f1472f = 3;

    /* renamed from: g */
    private static final long f1473g = 200;

    /* renamed from: a */
    Toolbar f1474a;

    /* renamed from: b */
    CharSequence f1475b;

    /* renamed from: c */
    Window.Callback f1476c;

    /* renamed from: d */
    boolean f1477d;

    /* renamed from: h */
    private int f1478h;

    /* renamed from: i */
    private View f1479i;

    /* renamed from: j */
    private Spinner f1480j;

    /* renamed from: k */
    private View f1481k;

    /* renamed from: l */
    private Drawable f1482l;

    /* renamed from: m */
    private Drawable f1483m;

    /* renamed from: n */
    private Drawable f1484n;

    /* renamed from: o */
    private boolean f1485o;

    /* renamed from: p */
    private CharSequence f1486p;

    /* renamed from: q */
    private CharSequence f1487q;

    /* renamed from: r */
    private ActionMenuPresenter f1488r;

    /* renamed from: s */
    private int f1489s;

    /* renamed from: t */
    private int f1490t;

    /* renamed from: u */
    private Drawable f1491u;

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo42472b(boolean z) {
    }

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z) {
        this(toolbar, z, C0060R.string.abc_action_bar_up_description, C0060R.C0061drawable.abc_ic_ab_back_material);
    }

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.f1489s = 0;
        this.f1490t = 0;
        this.f1474a = toolbar;
        this.f1475b = toolbar.getTitle();
        this.f1486p = toolbar.getSubtitle();
        this.f1485o = this.f1475b != null;
        this.f1484n = toolbar.getNavigationIcon();
        TintTypedArray a = TintTypedArray.m42708a(toolbar.getContext(), null, C0060R.styleable.ActionBar, C0060R.attr.actionBarStyle, 0);
        this.f1491u = a.m42718a(C0060R.styleable.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence d = a.m42699d(C0060R.styleable.ActionBar_title);
            if (!TextUtils.isEmpty(d)) {
                mo42473b(d);
            }
            CharSequence d2 = a.m42699d(C0060R.styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(d2)) {
                mo42468c(d2);
            }
            Drawable a2 = a.m42718a(C0060R.styleable.ActionBar_logo);
            if (a2 != null) {
                mo42475b(a2);
            }
            Drawable a3 = a.m42718a(C0060R.styleable.ActionBar_icon);
            if (a3 != null) {
                mo42487a(a3);
            }
            if (this.f1484n == null && (drawable = this.f1491u) != null) {
                mo42469c(drawable);
            }
            mo42470c(a.m42716a(C0060R.styleable.ActionBar_displayOptions, 0));
            int g = a.m42689g(C0060R.styleable.ActionBar_customNavigationLayout, 0);
            if (g != 0) {
                mo42484a(LayoutInflater.from(this.f1474a.getContext()).inflate(g, (ViewGroup) this.f1474a, false));
                mo42470c(this.f1478h | 16);
            }
            int f = a.m42692f(C0060R.styleable.ActionBar_height, 0);
            if (f > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1474a.getLayoutParams();
                layoutParams.height = f;
                this.f1474a.setLayoutParams(layoutParams);
            }
            int d3 = a.m42698d(C0060R.styleable.ActionBar_contentInsetStart, -1);
            int d4 = a.m42698d(C0060R.styleable.ActionBar_contentInsetEnd, -1);
            if (d3 >= 0 || d4 >= 0) {
                this.f1474a.m42800a(Math.max(d3, 0), Math.max(d4, 0));
            }
            int g2 = a.m42689g(C0060R.styleable.ActionBar_titleTextStyle, 0);
            if (g2 != 0) {
                Toolbar toolbar2 = this.f1474a;
                toolbar2.m42798a(toolbar2.getContext(), g2);
            }
            int g3 = a.m42689g(C0060R.styleable.ActionBar_subtitleTextStyle, 0);
            if (g3 != 0) {
                Toolbar toolbar3 = this.f1474a;
                toolbar3.m42782b(toolbar3.getContext(), g3);
            }
            int g4 = a.m42689g(C0060R.styleable.ActionBar_popupTheme, 0);
            if (g4 != 0) {
                this.f1474a.setPopupTheme(g4);
            }
        } else {
            this.f1478h = m42684B();
        }
        a.m42694f();
        mo42453i(i);
        this.f1487q = this.f1474a.getNavigationContentDescription();
        this.f1474a.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ag.1

            /* renamed from: a */
            final ActionMenuItem f1492a;

            {
                this.f1492a = new ActionMenuItem(ToolbarWidgetWrapper.this.f1474a.getContext(), 0, 16908332, 0, 0, ToolbarWidgetWrapper.this.f1475b);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ToolbarWidgetWrapper.this.f1476c != null && ToolbarWidgetWrapper.this.f1477d) {
                    ToolbarWidgetWrapper.this.f1476c.onMenuItemSelected(0, this.f1492a);
                }
            }
        });
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: i */
    public void mo42453i(int i) {
        if (i != this.f1490t) {
            this.f1490t = i;
            if (TextUtils.isEmpty(this.f1474a.getNavigationContentDescription())) {
                mo42455h(this.f1490t);
            }
        }
    }

    /* renamed from: B */
    private int m42684B() {
        if (this.f1474a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1491u = this.f1474a.getNavigationIcon();
        return 15;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public ViewGroup mo42490a() {
        return this.f1474a;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public Context mo42477b() {
        return this.f1474a.getContext();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public boolean mo42471c() {
        return this.f1474a.m42771h();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: d */
    public void mo42467d() {
        this.f1474a.m42770i();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42483a(Window.Callback callback) {
        this.f1476c = callback;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42479a(CharSequence charSequence) {
        if (!this.f1485o) {
            m42679e(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: e */
    public CharSequence mo42463e() {
        return this.f1474a.getTitle();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo42473b(CharSequence charSequence) {
        this.f1485o = true;
        m42679e(charSequence);
    }

    /* renamed from: e */
    private void m42679e(CharSequence charSequence) {
        this.f1475b = charSequence;
        if ((this.f1478h & 8) != 0) {
            this.f1474a.setTitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: f */
    public CharSequence mo42460f() {
        return this.f1474a.getSubtitle();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public void mo42468c(CharSequence charSequence) {
        this.f1486p = charSequence;
        if ((this.f1478h & 8) != 0) {
            this.f1474a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: g */
    public void mo42458g() {
        Log.i(f1471e, "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: h */
    public void mo42456h() {
        Log.i(f1471e, "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: i */
    public boolean mo42454i() {
        return this.f1482l != null;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: j */
    public boolean mo42452j() {
        return this.f1483m != null;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42489a(int i) {
        mo42487a(i != 0 ? AppCompatResources.m43834b(mo42477b(), i) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42487a(Drawable drawable) {
        this.f1482l = drawable;
        m42683C();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo42476b(int i) {
        mo42475b(i != 0 ? AppCompatResources.m43834b(mo42477b(), i) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo42475b(Drawable drawable) {
        this.f1483m = drawable;
        m42683C();
    }

    /* renamed from: C */
    private void m42683C() {
        Drawable drawable;
        int i = this.f1478h;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.f1483m;
            if (drawable == null) {
                drawable = this.f1482l;
            }
        } else {
            drawable = this.f1482l;
        }
        this.f1474a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: k */
    public boolean mo42450k() {
        return this.f1474a.m42802a();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: l */
    public boolean mo42449l() {
        return this.f1474a.m42785b();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: m */
    public boolean mo42448m() {
        return this.f1474a.m42779c();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: n */
    public boolean mo42447n() {
        return this.f1474a.m42776d();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: o */
    public boolean mo42446o() {
        return this.f1474a.m42774e();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: p */
    public void mo42445p() {
        this.f1477d = true;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42485a(Menu menu, MenuPresenter.AbstractC0163a aVar) {
        if (this.f1488r == null) {
            this.f1488r = new ActionMenuPresenter(this.f1474a.getContext());
            this.f1488r.m43256a(C0060R.C0062id.action_menu_presenter);
        }
        this.f1488r.mo17268a(aVar);
        this.f1474a.m42789a((MenuBuilder) menu, this.f1488r);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: q */
    public void mo42444q() {
        this.f1474a.m42773f();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: r */
    public int mo42443r() {
        return this.f1478h;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public void mo42470c(int i) {
        View view;
        int i2 = this.f1478h ^ i;
        this.f1478h = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m42680F();
                }
                m42681E();
            }
            if ((i2 & 3) != 0) {
                m42683C();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f1474a.setTitle(this.f1475b);
                    this.f1474a.setSubtitle(this.f1486p);
                } else {
                    this.f1474a.setTitle((CharSequence) null);
                    this.f1474a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.f1481k) != null) {
                if ((i & 16) != 0) {
                    this.f1474a.addView(view);
                } else {
                    this.f1474a.removeView(view);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42480a(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1479i;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1474a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1479i);
            }
        }
        this.f1479i = scrollingTabContainerView;
        if (scrollingTabContainerView != null && this.f1489s == 2) {
            this.f1474a.addView(this.f1479i, 0);
            Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f1479i.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.f78a = 8388691;
            scrollingTabContainerView.setAllowCollapse(true);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: s */
    public boolean mo42442s() {
        return this.f1479i != null;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: t */
    public boolean mo42441t() {
        return this.f1474a.m42772g();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42478a(boolean z) {
        this.f1474a.setCollapsible(z);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: u */
    public int mo42440u() {
        return this.f1489s;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: d */
    public void mo42466d(int i) {
        int i2 = this.f1489s;
        if (i != i2) {
            switch (i2) {
                case 1:
                    Spinner spinner = this.f1480j;
                    if (spinner != null) {
                        ViewParent parent = spinner.getParent();
                        Toolbar toolbar = this.f1474a;
                        if (parent == toolbar) {
                            toolbar.removeView(this.f1480j);
                            break;
                        }
                    }
                    break;
                case 2:
                    View view = this.f1479i;
                    if (view != null) {
                        ViewParent parent2 = view.getParent();
                        Toolbar toolbar2 = this.f1474a;
                        if (parent2 == toolbar2) {
                            toolbar2.removeView(this.f1479i);
                            break;
                        }
                    }
                    break;
            }
            this.f1489s = i;
            switch (i) {
                case 0:
                    return;
                case 1:
                    m42682D();
                    this.f1474a.addView(this.f1480j, 0);
                    return;
                case 2:
                    View view2 = this.f1479i;
                    if (view2 != null) {
                        this.f1474a.addView(view2, 0);
                        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f1479i.getLayoutParams();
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
    private void m42682D() {
        if (this.f1480j == null) {
            this.f1480j = new AppCompatSpinner(mo42477b(), null, C0060R.attr.actionDropDownStyle);
            this.f1480j.setLayoutParams(new Toolbar.LayoutParams(-2, -2, 8388627));
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42482a(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        m42682D();
        this.f1480j.setAdapter(spinnerAdapter);
        this.f1480j.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: e */
    public void mo42462e(int i) {
        Spinner spinner = this.f1480j;
        if (spinner != null) {
            spinner.setSelection(i);
            return;
        }
        throw new IllegalStateException("Can't set dropdown selected position without an adapter");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: v */
    public int mo42439v() {
        Spinner spinner = this.f1480j;
        if (spinner != null) {
            return spinner.getSelectedItemPosition();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: w */
    public int mo42438w() {
        Spinner spinner = this.f1480j;
        if (spinner != null) {
            return spinner.getCount();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42484a(View view) {
        View view2 = this.f1481k;
        if (!(view2 == null || (this.f1478h & 16) == 0)) {
            this.f1474a.removeView(view2);
        }
        this.f1481k = view;
        if (view != null && (this.f1478h & 16) != 0) {
            this.f1474a.addView(this.f1481k);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: x */
    public View mo42437x() {
        return this.f1481k;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: f */
    public void mo42459f(int i) {
        ViewPropertyAnimatorCompat a = mo42488a(i, f1473g);
        if (a != null) {
            a.m38567e();
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public ViewPropertyAnimatorCompat mo42488a(final int i, long j) {
        return ViewCompat.m39112F(this.f1474a).m38582a(i == 0 ? 1.0f : 0.0f).m38581a(j).m38578a(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ag.2

            /* renamed from: c */
            private boolean f1496c = false;

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* renamed from: a */
            public void mo32343a(View view) {
                ToolbarWidgetWrapper.this.f1474a.setVisibility(0);
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* renamed from: b */
            public void mo32342b(View view) {
                if (!this.f1496c) {
                    ToolbarWidgetWrapper.this.f1474a.setVisibility(i);
                }
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* renamed from: c */
            public void mo38545c(View view) {
                this.f1496c = true;
            }
        });
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: c */
    public void mo42469c(Drawable drawable) {
        this.f1484n = drawable;
        m42681E();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: g */
    public void mo42457g(int i) {
        mo42469c(i != 0 ? AppCompatResources.m43834b(mo42477b(), i) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: d */
    public void mo42465d(Drawable drawable) {
        if (this.f1491u != drawable) {
            this.f1491u = drawable;
            m42681E();
        }
    }

    /* renamed from: E */
    private void m42681E() {
        if ((this.f1478h & 4) != 0) {
            Toolbar toolbar = this.f1474a;
            Drawable drawable = this.f1484n;
            if (drawable == null) {
                drawable = this.f1491u;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f1474a.setNavigationIcon((Drawable) null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: d */
    public void mo42464d(CharSequence charSequence) {
        this.f1487q = charSequence;
        m42680F();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: h */
    public void mo42455h(int i) {
        mo42464d(i == 0 ? null : mo42477b().getString(i));
    }

    /* renamed from: F */
    private void m42680F() {
        if ((this.f1478h & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f1487q)) {
            this.f1474a.setNavigationContentDescription(this.f1490t);
        } else {
            this.f1474a.setNavigationContentDescription(this.f1487q);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42486a(SparseArray<Parcelable> sparseArray) {
        this.f1474a.saveHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: b */
    public void mo42474b(SparseArray<Parcelable> sparseArray) {
        this.f1474a.restoreHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: e */
    public void mo42461e(Drawable drawable) {
        ViewCompat.m39067a(this.f1474a, drawable);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: y */
    public int mo42436y() {
        return this.f1474a.getHeight();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: j */
    public void mo42451j(int i) {
        this.f1474a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: z */
    public int mo42435z() {
        return this.f1474a.getVisibility();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: a */
    public void mo42481a(MenuPresenter.AbstractC0163a aVar, MenuBuilder.AbstractC0154a aVar2) {
        this.f1474a.m42788a(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* renamed from: A */
    public Menu mo42491A() {
        return this.f1474a.getMenu();
    }
}
