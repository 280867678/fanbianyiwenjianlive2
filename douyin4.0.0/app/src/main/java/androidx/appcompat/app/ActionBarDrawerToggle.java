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
public class ActionBarDrawerToggle implements DrawerLayout.AbstractC0676c {

    /* renamed from: a */
    boolean f315a;

    /* renamed from: b */
    View.OnClickListener f316b;

    /* renamed from: c */
    private final AbstractC0107a f317c;

    /* renamed from: d */
    private final DrawerLayout f318d;

    /* renamed from: e */
    private DrawerArrowDrawable f319e;

    /* renamed from: f */
    private boolean f320f;

    /* renamed from: g */
    private Drawable f321g;

    /* renamed from: h */
    private boolean f322h;

    /* renamed from: i */
    private final int f323i;

    /* renamed from: j */
    private final int f324j;

    /* renamed from: k */
    private boolean f325k;

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0107a {
        /* renamed from: a */
        Drawable mo43648a();

        /* renamed from: a */
        void mo43647a(@StringRes int i);

        /* renamed from: a */
        void mo43646a(Drawable drawable, @StringRes int i);

        /* renamed from: b */
        Context mo43645b();

        /* renamed from: c */
        boolean mo43644c();
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0108b {
        @Nullable
        AbstractC0107a getDrawerToggleDelegate();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
    /* renamed from: b */
    public void mo37213b(int i) {
    }

    public ActionBarDrawerToggle(Activity activity, DrawerLayout drawerLayout, @StringRes int i, @StringRes int i2) {
        this(activity, null, drawerLayout, null, i, i2);
    }

    public ActionBarDrawerToggle(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, @StringRes int i, @StringRes int i2) {
        this(activity, toolbar, drawerLayout, null, i, i2);
    }

    ActionBarDrawerToggle(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, DrawerArrowDrawable drawerArrowDrawable, @StringRes int i, @StringRes int i2) {
        this.f320f = true;
        this.f315a = true;
        this.f325k = false;
        if (toolbar != null) {
            this.f317c = new C0110d(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.app.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ActionBarDrawerToggle.this.f315a) {
                        ActionBarDrawerToggle.this.m43656b();
                    } else if (ActionBarDrawerToggle.this.f316b != null) {
                        ActionBarDrawerToggle.this.f316b.onClick(view);
                    }
                }
            });
        } else if (activity instanceof AbstractC0108b) {
            this.f317c = ((AbstractC0108b) activity).getDrawerToggleDelegate();
        } else {
            this.f317c = new C0109c(activity);
        }
        this.f318d = drawerLayout;
        this.f323i = i;
        this.f324j = i2;
        if (drawerArrowDrawable == null) {
            this.f319e = new DrawerArrowDrawable(this.f317c.mo43645b());
        } else {
            this.f319e = drawerArrowDrawable;
        }
        this.f321g = m43649g();
    }

    /* renamed from: a */
    public void m43666a() {
        if (this.f318d.m37949g(GravityCompat.f5497b)) {
            m43665a(1.0f);
        } else {
            m43665a(0.0f);
        }
        if (this.f315a) {
            m43661a(this.f319e, this.f318d.m37949g(GravityCompat.f5497b) ? this.f324j : this.f323i);
        }
    }

    /* renamed from: a */
    public void m43663a(Configuration configuration) {
        if (!this.f322h) {
            this.f321g = m43649g();
        }
        m43666a();
    }

    /* renamed from: a */
    public boolean m43660a(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.f315a) {
            return false;
        }
        m43656b();
        return true;
    }

    /* renamed from: b */
    void m43656b() {
        int a = this.f318d.m37989a(GravityCompat.f5497b);
        if (this.f318d.m37946h(GravityCompat.f5497b) && a != 2) {
            this.f318d.m37952f(GravityCompat.f5497b);
        } else if (a != 1) {
            this.f318d.m37955e(GravityCompat.f5497b);
        }
    }

    /* renamed from: a */
    public void m43662a(Drawable drawable) {
        if (drawable == null) {
            this.f321g = m43649g();
            this.f322h = false;
        } else {
            this.f321g = drawable;
            this.f322h = true;
        }
        if (!this.f315a) {
            m43661a(this.f321g, 0);
        }
    }

    /* renamed from: a */
    public void m43664a(int i) {
        m43662a(i != 0 ? this.f318d.getResources().getDrawable(i) : null);
    }

    /* renamed from: c */
    public boolean m43654c() {
        return this.f315a;
    }

    /* renamed from: a */
    public void m43657a(boolean z) {
        if (z != this.f315a) {
            if (z) {
                m43661a(this.f319e, this.f318d.m37949g(GravityCompat.f5497b) ? this.f324j : this.f323i);
            } else {
                m43661a(this.f321g, 0);
            }
            this.f315a = z;
        }
    }

    @NonNull
    /* renamed from: d */
    public DrawerArrowDrawable m43652d() {
        return this.f319e;
    }

    /* renamed from: a */
    public void m43658a(@NonNull DrawerArrowDrawable drawerArrowDrawable) {
        this.f319e = drawerArrowDrawable;
        m43666a();
    }

    /* renamed from: b */
    public void m43655b(boolean z) {
        this.f320f = z;
        if (!z) {
            m43665a(0.0f);
        }
    }

    /* renamed from: e */
    public boolean m43651e() {
        return this.f320f;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
    /* renamed from: a */
    public void mo37216a(View view, float f) {
        if (this.f320f) {
            m43665a(Math.min(1.0f, Math.max(0.0f, f)));
        } else {
            m43665a(0.0f);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
    /* renamed from: a */
    public void mo37217a(View view) {
        m43665a(1.0f);
        if (this.f315a) {
            m43653c(this.f324j);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
    /* renamed from: b */
    public void mo37212b(View view) {
        m43665a(0.0f);
        if (this.f315a) {
            m43653c(this.f323i);
        }
    }

    /* renamed from: f */
    public View.OnClickListener m43650f() {
        return this.f316b;
    }

    /* renamed from: a */
    public void m43659a(View.OnClickListener onClickListener) {
        this.f316b = onClickListener;
    }

    /* renamed from: a */
    void m43661a(Drawable drawable, int i) {
        if (!this.f325k && !this.f317c.mo43644c()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            this.f325k = true;
        }
        this.f317c.mo43646a(drawable, i);
    }

    /* renamed from: c */
    void m43653c(int i) {
        this.f317c.mo43647a(i);
    }

    /* renamed from: g */
    Drawable m43649g() {
        return this.f317c.mo43648a();
    }

    /* renamed from: a */
    private void m43665a(float f) {
        if (f == 1.0f) {
            this.f319e.m43438b(true);
        } else if (f == 0.0f) {
            this.f319e.m43438b(false);
        }
        this.f319e.m43430f(f);
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.a$c */
    /* loaded from: classes.dex */
    private static class C0109c implements AbstractC0107a {

        /* renamed from: a */
        private final Activity f327a;

        /* renamed from: b */
        private ActionBarDrawerToggleHoneycomb.C0111a f328b;

        C0109c(Activity activity) {
            this.f327a = activity;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: a */
        public Drawable mo43648a() {
            if (Build.VERSION.SDK_INT < 18) {
                return ActionBarDrawerToggleHoneycomb.m43643a(this.f327a);
            }
            TypedArray obtainStyledAttributes = mo43645b().obtainStyledAttributes(null, new int[]{16843531}, 16843470, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: b */
        public Context mo43645b() {
            ActionBar actionBar = this.f327a.getActionBar();
            if (actionBar != null) {
                return actionBar.getThemedContext();
            }
            return this.f327a;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: c */
        public boolean mo43644c() {
            ActionBar actionBar = this.f327a.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: a */
        public void mo43646a(Drawable drawable, int i) {
            ActionBar actionBar = this.f327a.getActionBar();
            if (actionBar == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 18) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i);
                return;
            }
            actionBar.setDisplayShowHomeEnabled(true);
            this.f328b = ActionBarDrawerToggleHoneycomb.m43642a(this.f327a, drawable, i);
            actionBar.setDisplayShowHomeEnabled(false);
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: a */
        public void mo43647a(int i) {
            if (Build.VERSION.SDK_INT >= 18) {
                ActionBar actionBar = this.f327a.getActionBar();
                if (actionBar != null) {
                    actionBar.setHomeActionContentDescription(i);
                    return;
                }
                return;
            }
            this.f328b = ActionBarDrawerToggleHoneycomb.m43641a(this.f328b, this.f327a, i);
        }
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.a$d */
    /* loaded from: classes.dex */
    static class C0110d implements AbstractC0107a {

        /* renamed from: a */
        final Toolbar f329a;

        /* renamed from: b */
        final Drawable f330b;

        /* renamed from: c */
        final CharSequence f331c;

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: c */
        public boolean mo43644c() {
            return true;
        }

        C0110d(Toolbar toolbar) {
            this.f329a = toolbar;
            this.f330b = toolbar.getNavigationIcon();
            this.f331c = toolbar.getNavigationContentDescription();
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: a */
        public void mo43646a(Drawable drawable, @StringRes int i) {
            this.f329a.setNavigationIcon(drawable);
            mo43647a(i);
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: a */
        public void mo43647a(@StringRes int i) {
            if (i == 0) {
                this.f329a.setNavigationContentDescription(this.f331c);
            } else {
                this.f329a.setNavigationContentDescription(i);
            }
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: a */
        public Drawable mo43648a() {
            return this.f330b;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: b */
        public Context mo43645b() {
            return this.f329a.getContext();
        }
    }
}
