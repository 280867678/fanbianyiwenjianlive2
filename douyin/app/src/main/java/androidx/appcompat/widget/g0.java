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
import androidx.appcompat.R;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.i0;
import androidx.core.view.k0;

/* compiled from: ToolbarWidgetWrapper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class g0 implements o {
    private static final String s = "ToolbarWidgetWrapper";
    private static final int t = 3;
    private static final long u = 200;

    /* renamed from: a  reason: collision with root package name */
    Toolbar f249a;

    /* renamed from: b  reason: collision with root package name */
    private int f250b;

    /* renamed from: c  reason: collision with root package name */
    private View f251c;

    /* renamed from: d  reason: collision with root package name */
    private Spinner f252d;
    private View e;
    private Drawable f;
    private Drawable g;
    private Drawable h;
    private boolean i;
    CharSequence j;
    private CharSequence k;
    private CharSequence l;
    Window.Callback m;
    boolean n;
    private ActionMenuPresenter o;
    private int p;
    private int q;
    private Drawable r;

    /* compiled from: ToolbarWidgetWrapper.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        final androidx.appcompat.view.menu.a o0;

        a() {
            this.o0 = new androidx.appcompat.view.menu.a(g0.this.f249a.getContext(), 0, 16908332, 0, 0, g0.this.j);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g0 g0Var = g0.this;
            Window.Callback callback = g0Var.m;
            if (callback != null && g0Var.n) {
                callback.onMenuItemSelected(0, this.o0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarWidgetWrapper.java */
    /* loaded from: classes.dex */
    public class b extends k0 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f253a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f254b;

        b(int i) {
            this.f254b = i;
        }

        @Override // androidx.core.view.k0, androidx.core.view.j0
        public void a(View view) {
            this.f253a = true;
        }

        @Override // androidx.core.view.k0, androidx.core.view.j0
        public void b(View view) {
            if (!this.f253a) {
                g0.this.f249a.setVisibility(this.f254b);
            }
        }

        @Override // androidx.core.view.k0, androidx.core.view.j0
        public void c(View view) {
            g0.this.f249a.setVisibility(0);
        }
    }

    public g0(Toolbar toolbar, boolean z) {
        this(toolbar, z, R.string.abc_action_bar_up_description, R.drawable.abc_ic_ab_back_material);
    }

    private void A() {
        if ((this.f250b & 4) != 0) {
            Toolbar toolbar = this.f249a;
            Drawable drawable = this.h;
            if (drawable == null) {
                drawable = this.r;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f249a.setNavigationIcon((Drawable) null);
    }

    private void B() {
        Drawable drawable;
        int i = this.f250b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.g;
            if (drawable == null) {
                drawable = this.f;
            }
        } else {
            drawable = this.f;
        }
        this.f249a.setLogo(drawable);
    }

    private void c(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.f250b & 8) != 0) {
            this.f249a.setTitle(charSequence);
        }
    }

    private int x() {
        if (this.f249a.getNavigationIcon() == null) {
            return 11;
        }
        this.r = this.f249a.getNavigationIcon();
        return 15;
    }

    private void y() {
        if (this.f252d == null) {
            this.f252d = new AppCompatSpinner(getContext(), null, R.attr.actionDropDownStyle);
            this.f252d.setLayoutParams(new Toolbar.LayoutParams(-2, -2, 8388627));
        }
    }

    private void z() {
        if ((this.f250b & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.l)) {
            this.f249a.setNavigationContentDescription(this.q);
        } else {
            this.f249a.setNavigationContentDescription(this.l);
        }
    }

    @Override // androidx.appcompat.widget.o
    public void a(int i) {
        if (i != this.q) {
            this.q = i;
            if (TextUtils.isEmpty(this.f249a.getNavigationContentDescription())) {
                g(this.q);
            }
        }
    }

    @Override // androidx.appcompat.widget.o
    public void a(boolean z) {
    }

    @Override // androidx.appcompat.widget.o
    public void b(CharSequence charSequence) {
        this.k = charSequence;
        if ((this.f250b & 8) != 0) {
            this.f249a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.o
    public void collapseActionView() {
        this.f249a.c();
    }

    @Override // androidx.appcompat.widget.o
    public boolean d() {
        return this.f != null;
    }

    @Override // androidx.appcompat.widget.o
    public boolean e() {
        return this.f249a.b();
    }

    @Override // androidx.appcompat.widget.o
    public boolean f() {
        return this.g != null;
    }

    @Override // androidx.appcompat.widget.o
    public boolean g() {
        return this.f249a.h();
    }

    @Override // androidx.appcompat.widget.o
    public Context getContext() {
        return this.f249a.getContext();
    }

    @Override // androidx.appcompat.widget.o
    public CharSequence getTitle() {
        return this.f249a.getTitle();
    }

    @Override // androidx.appcompat.widget.o
    public int getVisibility() {
        return this.f249a.getVisibility();
    }

    @Override // androidx.appcompat.widget.o
    public boolean h() {
        return this.f249a.g();
    }

    @Override // androidx.appcompat.widget.o
    public boolean i() {
        return this.f249a.l();
    }

    @Override // androidx.appcompat.widget.o
    public void j() {
        this.f249a.d();
    }

    @Override // androidx.appcompat.widget.o
    public View k() {
        return this.e;
    }

    @Override // androidx.appcompat.widget.o
    public boolean l() {
        return this.f249a.f();
    }

    @Override // androidx.appcompat.widget.o
    public boolean m() {
        return this.f249a.j();
    }

    @Override // androidx.appcompat.widget.o
    public Menu n() {
        return this.f249a.getMenu();
    }

    @Override // androidx.appcompat.widget.o
    public boolean o() {
        return this.f251c != null;
    }

    @Override // androidx.appcompat.widget.o
    public int p() {
        return this.p;
    }

    @Override // androidx.appcompat.widget.o
    public ViewGroup q() {
        return this.f249a;
    }

    @Override // androidx.appcompat.widget.o
    public CharSequence r() {
        return this.f249a.getSubtitle();
    }

    @Override // androidx.appcompat.widget.o
    public int s() {
        return this.f250b;
    }

    @Override // androidx.appcompat.widget.o
    public void setIcon(int i) {
        setIcon(i != 0 ? androidx.appcompat.a.a.a.c(getContext(), i) : null);
    }

    @Override // androidx.appcompat.widget.o
    public void setLogo(int i) {
        b(i != 0 ? androidx.appcompat.a.a.a.c(getContext(), i) : null);
    }

    @Override // androidx.appcompat.widget.o
    public void setTitle(CharSequence charSequence) {
        this.i = true;
        c(charSequence);
    }

    @Override // androidx.appcompat.widget.o
    public void setVisibility(int i) {
        this.f249a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.o
    public void setWindowCallback(Window.Callback callback) {
        this.m = callback;
    }

    @Override // androidx.appcompat.widget.o
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.i) {
            c(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.o
    public int t() {
        Spinner spinner = this.f252d;
        if (spinner != null) {
            return spinner.getSelectedItemPosition();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.o
    public void u() {
        Log.i(s, "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.o
    public int v() {
        Spinner spinner = this.f252d;
        if (spinner != null) {
            return spinner.getCount();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.o
    public void w() {
        Log.i(s, "Progress display unsupported");
    }

    public g0(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.p = 0;
        this.q = 0;
        this.f249a = toolbar;
        this.j = toolbar.getTitle();
        this.k = toolbar.getSubtitle();
        this.i = this.j != null;
        this.h = toolbar.getNavigationIcon();
        f0 a2 = f0.a(toolbar.getContext(), null, R.styleable.ActionBar, R.attr.actionBarStyle, 0);
        this.r = a2.b(R.styleable.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence g = a2.g(R.styleable.ActionBar_title);
            if (!TextUtils.isEmpty(g)) {
                setTitle(g);
            }
            CharSequence g2 = a2.g(R.styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(g2)) {
                b(g2);
            }
            Drawable b2 = a2.b(R.styleable.ActionBar_logo);
            if (b2 != null) {
                b(b2);
            }
            Drawable b3 = a2.b(R.styleable.ActionBar_icon);
            if (b3 != null) {
                setIcon(b3);
            }
            if (this.h == null && (drawable = this.r) != null) {
                d(drawable);
            }
            b(a2.d(R.styleable.ActionBar_displayOptions, 0));
            int g3 = a2.g(R.styleable.ActionBar_customNavigationLayout, 0);
            if (g3 != 0) {
                a(LayoutInflater.from(this.f249a.getContext()).inflate(g3, (ViewGroup) this.f249a, false));
                b(this.f250b | 16);
            }
            int f = a2.f(R.styleable.ActionBar_height, 0);
            if (f > 0) {
                ViewGroup.LayoutParams layoutParams = this.f249a.getLayoutParams();
                layoutParams.height = f;
                this.f249a.setLayoutParams(layoutParams);
            }
            int b4 = a2.b(R.styleable.ActionBar_contentInsetStart, -1);
            int b5 = a2.b(R.styleable.ActionBar_contentInsetEnd, -1);
            if (b4 >= 0 || b5 >= 0) {
                this.f249a.b(Math.max(b4, 0), Math.max(b5, 0));
            }
            int g4 = a2.g(R.styleable.ActionBar_titleTextStyle, 0);
            if (g4 != 0) {
                Toolbar toolbar2 = this.f249a;
                toolbar2.b(toolbar2.getContext(), g4);
            }
            int g5 = a2.g(R.styleable.ActionBar_subtitleTextStyle, 0);
            if (g5 != 0) {
                Toolbar toolbar3 = this.f249a;
                toolbar3.a(toolbar3.getContext(), g5);
            }
            int g6 = a2.g(R.styleable.ActionBar_popupTheme, 0);
            if (g6 != 0) {
                this.f249a.setPopupTheme(g6);
            }
        } else {
            this.f250b = x();
        }
        a2.g();
        a(i);
        this.l = this.f249a.getNavigationContentDescription();
        this.f249a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.o
    public void d(int i) {
        i0 a2 = a(i, u);
        if (a2 != null) {
            a2.e();
        }
    }

    @Override // androidx.appcompat.widget.o
    public void e(int i) {
        View view;
        int i2 = this.p;
        if (i != i2) {
            if (i2 == 1) {
                Spinner spinner = this.f252d;
                if (spinner != null) {
                    ViewParent parent = spinner.getParent();
                    Toolbar toolbar = this.f249a;
                    if (parent == toolbar) {
                        toolbar.removeView(this.f252d);
                    }
                }
            } else if (i2 == 2 && (view = this.f251c) != null) {
                ViewParent parent2 = view.getParent();
                Toolbar toolbar2 = this.f249a;
                if (parent2 == toolbar2) {
                    toolbar2.removeView(this.f251c);
                }
            }
            this.p = i;
            if (i == 0) {
                return;
            }
            if (i == 1) {
                y();
                this.f249a.addView(this.f252d, 0);
            } else if (i == 2) {
                View view2 = this.f251c;
                if (view2 != null) {
                    this.f249a.addView(view2, 0);
                    Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f251c.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
                    layoutParams.f42a = 8388691;
                }
            } else {
                throw new IllegalArgumentException("Invalid navigation mode " + i);
            }
        }
    }

    @Override // androidx.appcompat.widget.o
    public void f(int i) {
        d(i != 0 ? androidx.appcompat.a.a.a.c(getContext(), i) : null);
    }

    @Override // androidx.appcompat.widget.o
    public void g(int i) {
        a(i == 0 ? null : getContext().getString(i));
    }

    @Override // androidx.appcompat.widget.o
    public void setIcon(Drawable drawable) {
        this.f = drawable;
        B();
    }

    @Override // androidx.appcompat.widget.o
    public void b(Drawable drawable) {
        this.g = drawable;
        B();
    }

    @Override // androidx.appcompat.widget.o
    public void c() {
        this.n = true;
    }

    @Override // androidx.appcompat.widget.o
    public void d(Drawable drawable) {
        this.h = drawable;
        A();
    }

    @Override // androidx.appcompat.widget.o
    public boolean a() {
        return this.f249a.i();
    }

    @Override // androidx.appcompat.widget.o
    public void c(int i) {
        Spinner spinner = this.f252d;
        if (spinner != null) {
            spinner.setSelection(i);
            return;
        }
        throw new IllegalStateException("Can't set dropdown selected position without an adapter");
    }

    @Override // androidx.appcompat.widget.o
    public void a(Menu menu, m.a aVar) {
        if (this.o == null) {
            this.o = new ActionMenuPresenter(this.f249a.getContext());
            this.o.a(R.id.action_menu_presenter);
        }
        this.o.a(aVar);
        this.f249a.a((f) menu, this.o);
    }

    @Override // androidx.appcompat.widget.o
    public void b(int i) {
        View view;
        int i2 = this.f250b ^ i;
        this.f250b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    z();
                }
                A();
            }
            if ((i2 & 3) != 0) {
                B();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f249a.setTitle(this.j);
                    this.f249a.setSubtitle(this.k);
                } else {
                    this.f249a.setTitle((CharSequence) null);
                    this.f249a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.e) != null) {
                if ((i & 16) != 0) {
                    this.f249a.addView(view);
                } else {
                    this.f249a.removeView(view);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.o
    public void c(Drawable drawable) {
        if (this.r != drawable) {
            this.r = drawable;
            A();
        }
    }

    @Override // androidx.appcompat.widget.o
    public void a(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f251c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f249a;
            if (parent == toolbar) {
                toolbar.removeView(this.f251c);
            }
        }
        this.f251c = scrollingTabContainerView;
        if (scrollingTabContainerView != null && this.p == 2) {
            this.f249a.addView(this.f251c, 0);
            Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f251c.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            layoutParams.f42a = 8388691;
            scrollingTabContainerView.setAllowCollapse(true);
        }
    }

    @Override // androidx.appcompat.widget.o
    public void b(boolean z) {
        this.f249a.setCollapsible(z);
    }

    @Override // androidx.appcompat.widget.o
    public void b(SparseArray<Parcelable> sparseArray) {
        this.f249a.restoreHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.o
    public int b() {
        return this.f249a.getHeight();
    }

    @Override // androidx.appcompat.widget.o
    public void a(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        y();
        this.f252d.setAdapter(spinnerAdapter);
        this.f252d.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // androidx.appcompat.widget.o
    public void a(View view) {
        View view2 = this.e;
        if (!(view2 == null || (this.f250b & 16) == 0)) {
            this.f249a.removeView(view2);
        }
        this.e = view;
        if (view != null && (this.f250b & 16) != 0) {
            this.f249a.addView(this.e);
        }
    }

    @Override // androidx.appcompat.widget.o
    public i0 a(int i, long j) {
        return ViewCompat.a(this.f249a).a(i == 0 ? 1.0f : 0.0f).a(j).a(new b(i));
    }

    @Override // androidx.appcompat.widget.o
    public void a(CharSequence charSequence) {
        this.l = charSequence;
        z();
    }

    @Override // androidx.appcompat.widget.o
    public void a(SparseArray<Parcelable> sparseArray) {
        this.f249a.saveHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.o
    public void a(Drawable drawable) {
        ViewCompat.a(this.f249a, drawable);
    }

    @Override // androidx.appcompat.widget.o
    public void a(m.a aVar, f.a aVar2) {
        this.f249a.a(aVar, aVar2);
    }
}
