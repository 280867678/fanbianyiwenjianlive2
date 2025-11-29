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
import androidx.appcompat.app.b;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.h;
import androidx.drawerlayout.widget.DrawerLayout;

/* compiled from: ActionBarDrawerToggle.java */
/* loaded from: classes.dex */
public class a implements DrawerLayout.d {

    /* renamed from: a  reason: collision with root package name */
    private final b f81a;

    /* renamed from: b  reason: collision with root package name */
    private final DrawerLayout f82b;

    /* renamed from: c  reason: collision with root package name */
    private DrawerArrowDrawable f83c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f84d;
    private Drawable e;
    boolean f;
    private boolean g;
    private final int h;
    private final int i;
    View.OnClickListener j;
    private boolean k;

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0001a implements View.OnClickListener {
        View$OnClickListenerC0001a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            if (aVar.f) {
                aVar.g();
                return;
            }
            View.OnClickListener onClickListener = aVar.j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    public interface b {
        Drawable a();

        void a(@StringRes int i);

        void a(Drawable drawable, @StringRes int i);

        boolean b();

        Context c();
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    public interface c {
        @Nullable
        b getDrawerToggleDelegate();
    }

    public a(Activity activity, DrawerLayout drawerLayout, @StringRes int i, @StringRes int i2) {
        this(activity, null, drawerLayout, null, i, i2);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void a(int i) {
    }

    public void a(Configuration configuration) {
        if (!this.g) {
            this.e = b();
        }
        f();
    }

    public void b(boolean z) {
        this.f84d = z;
        if (!z) {
            a(0.0f);
        }
    }

    public void c(int i) {
        a(i != 0 ? this.f82b.getResources().getDrawable(i) : null);
    }

    public boolean d() {
        return this.f;
    }

    public boolean e() {
        return this.f84d;
    }

    public void f() {
        if (this.f82b.e(h.f1105b)) {
            a(1.0f);
        } else {
            a(0.0f);
        }
        if (this.f) {
            a(this.f83c, this.f82b.e(h.f1105b) ? this.i : this.h);
        }
    }

    void g() {
        int c2 = this.f82b.c(h.f1105b);
        if (this.f82b.f(h.f1105b) && c2 != 2) {
            this.f82b.a(h.f1105b);
        } else if (c2 != 1) {
            this.f82b.g(h.f1105b);
        }
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    static class e implements b {

        /* renamed from: a  reason: collision with root package name */
        final Toolbar f87a;

        /* renamed from: b  reason: collision with root package name */
        final Drawable f88b;

        /* renamed from: c  reason: collision with root package name */
        final CharSequence f89c;

        e(Toolbar toolbar) {
            this.f87a = toolbar;
            this.f88b = toolbar.getNavigationIcon();
            this.f89c = toolbar.getNavigationContentDescription();
        }

        @Override // androidx.appcompat.app.a.b
        public void a(Drawable drawable, @StringRes int i) {
            this.f87a.setNavigationIcon(drawable);
            a(i);
        }

        @Override // androidx.appcompat.app.a.b
        public boolean b() {
            return true;
        }

        @Override // androidx.appcompat.app.a.b
        public Context c() {
            return this.f87a.getContext();
        }

        @Override // androidx.appcompat.app.a.b
        public void a(@StringRes int i) {
            if (i == 0) {
                this.f87a.setNavigationContentDescription(this.f89c);
            } else {
                this.f87a.setNavigationContentDescription(i);
            }
        }

        @Override // androidx.appcompat.app.a.b
        public Drawable a() {
            return this.f88b;
        }
    }

    public a(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, @StringRes int i, @StringRes int i2) {
        this(activity, toolbar, drawerLayout, null, i, i2);
    }

    a(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, DrawerArrowDrawable drawerArrowDrawable, @StringRes int i, @StringRes int i2) {
        this.f84d = true;
        this.f = true;
        this.k = false;
        if (toolbar != null) {
            this.f81a = new e(toolbar);
            toolbar.setNavigationOnClickListener(new View$OnClickListenerC0001a());
        } else if (activity instanceof c) {
            this.f81a = ((c) activity).getDrawerToggleDelegate();
        } else {
            this.f81a = new d(activity);
        }
        this.f82b = drawerLayout;
        this.h = i;
        this.i = i2;
        if (drawerArrowDrawable == null) {
            this.f83c = new DrawerArrowDrawable(this.f81a.c());
        } else {
            this.f83c = drawerArrowDrawable;
        }
        this.e = b();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void b(View view) {
        a(0.0f);
        if (this.f) {
            b(this.h);
        }
    }

    public View.OnClickListener c() {
        return this.j;
    }

    public boolean a(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.f) {
            return false;
        }
        g();
        return true;
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    private static class d implements b {

        /* renamed from: a  reason: collision with root package name */
        private final Activity f85a;

        /* renamed from: b  reason: collision with root package name */
        private b.a f86b;

        d(Activity activity) {
            this.f85a = activity;
        }

        @Override // androidx.appcompat.app.a.b
        public Drawable a() {
            if (Build.VERSION.SDK_INT < 18) {
                return androidx.appcompat.app.b.a(this.f85a);
            }
            TypedArray obtainStyledAttributes = c().obtainStyledAttributes(null, new int[]{16843531}, 16843470, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }

        @Override // androidx.appcompat.app.a.b
        public boolean b() {
            ActionBar actionBar = this.f85a.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.a.b
        public Context c() {
            ActionBar actionBar = this.f85a.getActionBar();
            if (actionBar != null) {
                return actionBar.getThemedContext();
            }
            return this.f85a;
        }

        @Override // androidx.appcompat.app.a.b
        public void a(Drawable drawable, int i) {
            ActionBar actionBar = this.f85a.getActionBar();
            if (actionBar == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 18) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i);
                return;
            }
            actionBar.setDisplayShowHomeEnabled(true);
            this.f86b = androidx.appcompat.app.b.a(this.f85a, drawable, i);
            actionBar.setDisplayShowHomeEnabled(false);
        }

        @Override // androidx.appcompat.app.a.b
        public void a(int i) {
            if (Build.VERSION.SDK_INT >= 18) {
                ActionBar actionBar = this.f85a.getActionBar();
                if (actionBar != null) {
                    actionBar.setHomeActionContentDescription(i);
                    return;
                }
                return;
            }
            this.f86b = androidx.appcompat.app.b.a(this.f86b, this.f85a, i);
        }
    }

    public void a(Drawable drawable) {
        if (drawable == null) {
            this.e = b();
            this.g = false;
        } else {
            this.e = drawable;
            this.g = true;
        }
        if (!this.f) {
            a(this.e, 0);
        }
    }

    void b(int i) {
        this.f81a.a(i);
    }

    Drawable b() {
        return this.f81a.a();
    }

    public void a(boolean z) {
        if (z != this.f) {
            if (z) {
                a(this.f83c, this.f82b.e(h.f1105b) ? this.i : this.h);
            } else {
                a(this.e, 0);
            }
            this.f = z;
        }
    }

    @NonNull
    public DrawerArrowDrawable a() {
        return this.f83c;
    }

    public void a(@NonNull DrawerArrowDrawable drawerArrowDrawable) {
        this.f83c = drawerArrowDrawable;
        f();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void a(View view, float f) {
        if (this.f84d) {
            a(Math.min(1.0f, Math.max(0.0f, f)));
        } else {
            a(0.0f);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void a(View view) {
        a(1.0f);
        if (this.f) {
            b(this.i);
        }
    }

    public void a(View.OnClickListener onClickListener) {
        this.j = onClickListener;
    }

    void a(Drawable drawable, int i) {
        if (!this.k && !this.f81a.b()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            this.k = true;
        }
        this.f81a.a(drawable, i);
    }

    private void a(float f) {
        if (f == 1.0f) {
            this.f83c.b(true);
        } else if (f == 0.0f) {
            this.f83c.b(false);
        }
        this.f83c.f(f);
    }
}
