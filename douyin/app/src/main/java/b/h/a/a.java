package b.h.a;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import androidx.core.view.h;
import androidx.drawerlayout.widget.DrawerLayout;
import java.lang.reflect.Method;

/* compiled from: ActionBarDrawerToggle.java */
@Deprecated
/* loaded from: classes.dex */
public class a implements DrawerLayout.d {
    private static final String m = "ActionBarDrawerToggle";
    private static final int[] n = {16843531};
    private static final float o = 0.33333334f;
    private static final int p = 16908332;

    /* renamed from: a  reason: collision with root package name */
    final Activity f2503a;

    /* renamed from: b  reason: collision with root package name */
    private final AbstractC0081a f2504b;

    /* renamed from: c  reason: collision with root package name */
    private final DrawerLayout f2505c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2506d;
    private boolean e;
    private Drawable f;
    private Drawable g;
    private d h;
    private final int i;
    private final int j;
    private final int k;
    private c l;

    /* compiled from: ActionBarDrawerToggle.java */
    @Deprecated
    /* renamed from: b.h.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0081a {
        @Nullable
        Drawable a();

        void a(@StringRes int i);

        void a(Drawable drawable, @StringRes int i);
    }

    /* compiled from: ActionBarDrawerToggle.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface b {
        @Nullable
        AbstractC0081a getDrawerToggleDelegate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        Method f2507a;

        /* renamed from: b  reason: collision with root package name */
        Method f2508b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f2509c;

        c(Activity activity) {
            try {
                this.f2507a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.f2508b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View findViewById = activity.findViewById(a.p);
                if (findViewById != null) {
                    ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                    if (viewGroup.getChildCount() == 2) {
                        View childAt = viewGroup.getChildAt(0);
                        View childAt2 = childAt.getId() != a.p ? childAt : viewGroup.getChildAt(1);
                        if (childAt2 instanceof ImageView) {
                            this.f2509c = (ImageView) childAt2;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    public class d extends InsetDrawable implements Drawable.Callback {
        private final boolean o0;
        private final Rect p0;
        private float q0;
        private float r0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Drawable drawable) {
            super(drawable, 0);
            boolean z = false;
            this.o0 = Build.VERSION.SDK_INT > 18 ? true : z;
            this.p0 = new Rect();
        }

        public float a() {
            return this.q0;
        }

        public void b(float f) {
            this.q0 = f;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            copyBounds(this.p0);
            canvas.save();
            int i = 1;
            boolean z = ViewCompat.y(a.this.f2503a.getWindow().getDecorView()) == 1;
            if (z) {
                i = -1;
            }
            float width = this.p0.width();
            canvas.translate((-this.r0) * width * this.q0 * i, 0.0f);
            if (z && !this.o0) {
                canvas.translate(width, 0.0f);
                canvas.scale(-1.0f, 1.0f);
            }
            super.draw(canvas);
            canvas.restore();
        }

        public void a(float f) {
            this.r0 = f;
            invalidateSelf();
        }
    }

    public a(Activity activity, DrawerLayout drawerLayout, @DrawableRes int i, @StringRes int i2, @StringRes int i3) {
        this(activity, drawerLayout, !a(activity), i, i2, i3);
    }

    private static boolean a(Context context) {
        return context.getApplicationInfo().targetSdkVersion >= 21 && Build.VERSION.SDK_INT >= 21;
    }

    private Drawable c() {
        Context context;
        AbstractC0081a aVar = this.f2504b;
        if (aVar != null) {
            return aVar.a();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f2503a.getActionBar();
            if (actionBar != null) {
                context = actionBar.getThemedContext();
            } else {
                context = this.f2503a;
            }
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, n, 16843470, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }
        TypedArray obtainStyledAttributes2 = this.f2503a.obtainStyledAttributes(n);
        Drawable drawable2 = obtainStyledAttributes2.getDrawable(0);
        obtainStyledAttributes2.recycle();
        return drawable2;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void a(int i) {
    }

    public void b() {
        if (this.f2505c.e(h.f1105b)) {
            this.h.b(1.0f);
        } else {
            this.h.b(0.0f);
        }
        if (this.f2506d) {
            a(this.h, this.f2505c.e(h.f1105b) ? this.k : this.j);
        }
    }

    public a(Activity activity, DrawerLayout drawerLayout, boolean z, @DrawableRes int i, @StringRes int i2, @StringRes int i3) {
        this.f2506d = true;
        this.f2503a = activity;
        if (activity instanceof b) {
            this.f2504b = ((b) activity).getDrawerToggleDelegate();
        } else {
            this.f2504b = null;
        }
        this.f2505c = drawerLayout;
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.f = c();
        this.g = androidx.core.content.c.c(activity, i);
        this.h = new d(this.g);
        this.h.a(z ? o : 0.0f);
    }

    public void a(Drawable drawable) {
        if (drawable == null) {
            this.f = c();
            this.e = false;
        } else {
            this.f = drawable;
            this.e = true;
        }
        if (!this.f2506d) {
            a(this.f, 0);
        }
    }

    public void b(int i) {
        a(i != 0 ? androidx.core.content.c.c(this.f2503a, i) : null);
    }

    public void a(boolean z) {
        if (z != this.f2506d) {
            if (z) {
                a(this.h, this.f2505c.e(h.f1105b) ? this.k : this.j);
            } else {
                a(this.f, 0);
            }
            this.f2506d = z;
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void b(View view) {
        this.h.b(0.0f);
        if (this.f2506d) {
            c(this.j);
        }
    }

    public boolean a() {
        return this.f2506d;
    }

    private void c(int i) {
        AbstractC0081a aVar = this.f2504b;
        if (aVar != null) {
            aVar.a(i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f2503a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeActionContentDescription(i);
            }
        } else {
            if (this.l == null) {
                this.l = new c(this.f2503a);
            }
            if (this.l.f2507a != null) {
                try {
                    ActionBar actionBar2 = this.f2503a.getActionBar();
                    this.l.f2508b.invoke(actionBar2, Integer.valueOf(i));
                    actionBar2.setSubtitle(actionBar2.getSubtitle());
                } catch (Exception e) {
                    Log.w(m, "Couldn't set content description via JB-MR2 API", e);
                }
            }
        }
    }

    public void a(Configuration configuration) {
        if (!this.e) {
            this.f = c();
        }
        this.g = androidx.core.content.c.c(this.f2503a, this.i);
        b();
    }

    public boolean a(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != p || !this.f2506d) {
            return false;
        }
        if (this.f2505c.f(h.f1105b)) {
            this.f2505c.a(h.f1105b);
            return true;
        }
        this.f2505c.g(h.f1105b);
        return true;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void a(View view, float f) {
        float f2;
        float a2 = this.h.a();
        if (f > 0.5f) {
            f2 = Math.max(a2, Math.max(0.0f, f - 0.5f) * 2.0f);
        } else {
            f2 = Math.min(a2, f * 2.0f);
        }
        this.h.b(f2);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void a(View view) {
        this.h.b(1.0f);
        if (this.f2506d) {
            c(this.k);
        }
    }

    private void a(Drawable drawable, int i) {
        AbstractC0081a aVar = this.f2504b;
        if (aVar != null) {
            aVar.a(drawable, i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f2503a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i);
            }
        } else {
            if (this.l == null) {
                this.l = new c(this.f2503a);
            }
            c cVar = this.l;
            if (cVar.f2507a != null) {
                try {
                    ActionBar actionBar2 = this.f2503a.getActionBar();
                    this.l.f2507a.invoke(actionBar2, drawable);
                    this.l.f2508b.invoke(actionBar2, Integer.valueOf(i));
                } catch (Exception e) {
                    Log.w(m, "Couldn't set home-as-up indicator via JB-MR2 API", e);
                }
            } else {
                ImageView imageView = cVar.f2509c;
                if (imageView != null) {
                    imageView.setImageDrawable(drawable);
                } else {
                    Log.w(m, "Couldn't set home-as-up indicator");
                }
            }
        }
    }
}
