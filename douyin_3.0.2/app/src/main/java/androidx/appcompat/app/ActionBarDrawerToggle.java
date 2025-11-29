package androidx.appcompat.app;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBarDrawerToggleHoneycomb;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

/* renamed from: androidx.appcompat.app.a */
/* loaded from: classes.dex */
public class ActionBarDrawerToggle implements DrawerLayout.AbstractC0542c {

    /* renamed from: a */
    boolean f318a;

    /* renamed from: b */
    View.OnClickListener f319b;

    /* renamed from: c */
    private final AbstractC0104a f320c;

    /* renamed from: d */
    private final DrawerLayout f321d;

    /* renamed from: e */
    private DrawerArrowDrawable f322e;

    /* renamed from: f */
    private boolean f323f;

    /* renamed from: g */
    private Drawable f324g;

    /* renamed from: h */
    private boolean f325h;

    /* renamed from: i */
    private final int f326i;

    /* renamed from: j */
    private final int f327j;

    /* renamed from: k */
    private boolean f328k;

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0104a {
        /* renamed from: a */
        Drawable mo38723a();

        /* renamed from: a */
        void mo38722a(@StringRes int i);

        /* renamed from: a */
        void mo38721a(Drawable drawable, @StringRes int i);

        /* renamed from: b */
        Context mo38720b();

        /* renamed from: c */
        boolean mo38719c();
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0105b {
        @Nullable
        AbstractC0104a getDrawerToggleDelegate();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
    /* renamed from: b */
    public void mo33532b(int i) {
    }

    public ActionBarDrawerToggle(Activity activity, DrawerLayout drawerLayout, @StringRes int i, @StringRes int i2) {
        this(activity, null, drawerLayout, null, i, i2);
    }

    public ActionBarDrawerToggle(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, @StringRes int i, @StringRes int i2) {
        this(activity, toolbar, drawerLayout, null, i, i2);
    }

    ActionBarDrawerToggle(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, DrawerArrowDrawable drawerArrowDrawable, @StringRes int i, @StringRes int i2) {
        this.f323f = true;
        this.f318a = true;
        this.f328k = false;
        if (toolbar != null) {
            this.f320c = new C0107d(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.app.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ActionBarDrawerToggle.this.f318a) {
                        ActionBarDrawerToggle.this.m38731b();
                    } else if (ActionBarDrawerToggle.this.f319b != null) {
                        ActionBarDrawerToggle.this.f319b.onClick(view);
                    }
                }
            });
        } else if (activity instanceof AbstractC0105b) {
            this.f320c = ((AbstractC0105b) activity).getDrawerToggleDelegate();
        } else {
            this.f320c = new C0106c(activity);
        }
        this.f321d = drawerLayout;
        this.f326i = i;
        this.f327j = i2;
        if (drawerArrowDrawable == null) {
            this.f322e = new DrawerArrowDrawable(this.f320c.mo38720b());
        } else {
            this.f322e = drawerArrowDrawable;
        }
        this.f324g = m38724g();
    }

    /* renamed from: a */
    public void m38741a() {
        if (this.f321d.m34245g(GravityCompat.f4069b)) {
            m38740a(1.0f);
        } else {
            m38740a(0.0f);
        }
        if (this.f318a) {
            m38736a(this.f322e, this.f321d.m34245g(GravityCompat.f4069b) ? this.f327j : this.f326i);
        }
    }

    /* renamed from: a */
    public void m38738a(Configuration configuration) {
        if (!this.f325h) {
            this.f324g = m38724g();
        }
        m38741a();
    }

    /* renamed from: a */
    public boolean m38735a(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.f318a) {
            return false;
        }
        m38731b();
        return true;
    }

    /* renamed from: b */
    void m38731b() {
        int a = this.f321d.m34285a(GravityCompat.f4069b);
        if (this.f321d.m34242h(GravityCompat.f4069b) && a != 2) {
            this.f321d.m34248f(GravityCompat.f4069b);
        } else if (a != 1) {
            this.f321d.m34251e(GravityCompat.f4069b);
        }
    }

    /* renamed from: a */
    public void m38737a(Drawable drawable) {
        if (drawable == null) {
            this.f324g = m38724g();
            this.f325h = false;
        } else {
            this.f324g = drawable;
            this.f325h = true;
        }
        if (!this.f318a) {
            m38736a(this.f324g, 0);
        }
    }

    /* renamed from: a */
    public void m38739a(int i) {
        m38737a(i != 0 ? this.f321d.getResources().getDrawable(i) : null);
    }

    /* renamed from: c */
    public boolean m38729c() {
        return this.f318a;
    }

    /* renamed from: a */
    public void m38732a(boolean z) {
        if (z != this.f318a) {
            if (z) {
                m38736a(this.f322e, this.f321d.m34245g(GravityCompat.f4069b) ? this.f327j : this.f326i);
            } else {
                m38736a(this.f324g, 0);
            }
            this.f318a = z;
        }
    }

    @NonNull
    /* renamed from: d */
    public DrawerArrowDrawable m38727d() {
        return this.f322e;
    }

    /* renamed from: a */
    public void m38733a(@NonNull DrawerArrowDrawable drawerArrowDrawable) {
        this.f322e = drawerArrowDrawable;
        m38741a();
    }

    /* renamed from: b */
    public void m38730b(boolean z) {
        this.f323f = z;
        if (!z) {
            m38740a(0.0f);
        }
    }

    /* renamed from: e */
    public boolean m38726e() {
        return this.f323f;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
    /* renamed from: a */
    public void mo33535a(View view, float f) {
        if (this.f323f) {
            m38740a(Math.min(1.0f, Math.max(0.0f, f)));
        } else {
            m38740a(0.0f);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
    /* renamed from: a */
    public void mo33536a(View view) {
        m38740a(1.0f);
        if (this.f318a) {
            m38728c(this.f327j);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
    /* renamed from: b */
    public void mo33531b(View view) {
        m38740a(0.0f);
        if (this.f318a) {
            m38728c(this.f326i);
        }
    }

    /* renamed from: f */
    public View.OnClickListener m38725f() {
        return this.f319b;
    }

    /* renamed from: a */
    public void m38734a(View.OnClickListener onClickListener) {
        this.f319b = onClickListener;
    }

    /* renamed from: a */
    void m38736a(Drawable drawable, int i) {
        if (!this.f328k && !this.f320c.mo38719c()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            this.f328k = true;
        }
        this.f320c.mo38721a(drawable, i);
    }

    /* renamed from: c */
    void m38728c(int i) {
        this.f320c.mo38722a(i);
    }

    /* renamed from: g */
    Drawable m38724g() {
        return this.f320c.mo38723a();
    }

    /* renamed from: a */
    private void m38740a(float f) {
        if (f == 1.0f) {
            this.f322e.m38514b(true);
        } else if (f == 0.0f) {
            this.f322e.m38514b(false);
        }
        this.f322e.m38506f(f);
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.a$c */
    /* loaded from: classes.dex */
    private static class C0106c implements AbstractC0104a {

        /* renamed from: a */
        private final Activity f330a;

        /* renamed from: b */
        private ActionBarDrawerToggleHoneycomb.C0108a f331b;

        C0106c(Activity activity) {
            this.f330a = activity;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: a */
        public Drawable mo38723a() {
            if (Build.VERSION.SDK_INT < 18) {
                return ActionBarDrawerToggleHoneycomb.m38718a(this.f330a);
            }
            TypedArray obtainStyledAttributes = mo38720b().obtainStyledAttributes(null, new int[]{16843531}, 16843470, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: b */
        public Context mo38720b() {
            ActionBar actionBar = this.f330a.getActionBar();
            if (actionBar != null) {
                return actionBar.getThemedContext();
            }
            return this.f330a;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: c */
        public boolean mo38719c() {
            ActionBar actionBar = this.f330a.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: a */
        public void mo38721a(Drawable drawable, int i) {
            ActionBar actionBar = this.f330a.getActionBar();
            if (actionBar == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 18) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i);
                return;
            }
            actionBar.setDisplayShowHomeEnabled(true);
            this.f331b = ActionBarDrawerToggleHoneycomb.m38717a(this.f330a, drawable, i);
            actionBar.setDisplayShowHomeEnabled(false);
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: a */
        public void mo38722a(int i) {
            if (Build.VERSION.SDK_INT >= 18) {
                ActionBar actionBar = this.f330a.getActionBar();
                if (actionBar != null) {
                    actionBar.setHomeActionContentDescription(i);
                    return;
                }
                return;
            }
            this.f331b = ActionBarDrawerToggleHoneycomb.m38716a(this.f331b, this.f330a, i);
        }
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.a$d */
    /* loaded from: classes.dex */
    static class C0107d implements AbstractC0104a {

        /* renamed from: a */
        final Toolbar f332a;

        /* renamed from: b */
        final Drawable f333b;

        /* renamed from: c */
        final CharSequence f334c;

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: c */
        public boolean mo38719c() {
            return true;
        }

        C0107d(Toolbar toolbar) {
            this.f332a = toolbar;
            this.f333b = toolbar.getNavigationIcon();
            this.f334c = toolbar.getNavigationContentDescription();
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: a */
        public void mo38721a(Drawable drawable, @StringRes int i) {
            this.f332a.setNavigationIcon(drawable);
            mo38722a(i);
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: a */
        public void mo38722a(@StringRes int i) {
            if (i == 0) {
                this.f332a.setNavigationContentDescription(this.f334c);
            } else {
                this.f332a.setNavigationContentDescription(i);
            }
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: a */
        public Drawable mo38723a() {
            return this.f333b;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: b */
        public Context mo38720b() {
            return this.f332a.getContext();
        }
    }
}
