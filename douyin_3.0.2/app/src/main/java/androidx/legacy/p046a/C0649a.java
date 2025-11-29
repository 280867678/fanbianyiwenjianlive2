package androidx.legacy.p046a;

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
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import java.lang.reflect.Method;

/* compiled from: ActionBarDrawerToggle.java */
@Deprecated
/* renamed from: androidx.legacy.a.a */
/* loaded from: classes.dex */
public class C0649a implements DrawerLayout.AbstractC0542c {

    /* renamed from: b */
    private static final String f5458b = "ActionBarDrawerToggle";

    /* renamed from: c */
    private static final int[] f5459c = {16843531};

    /* renamed from: d */
    private static final float f5460d = 0.33333334f;

    /* renamed from: e */
    private static final int f5461e = 16908332;

    /* renamed from: a */
    final Activity f5462a;

    /* renamed from: f */
    private final AbstractC0650a f5463f;

    /* renamed from: g */
    private final DrawerLayout f5464g;

    /* renamed from: h */
    private boolean f5465h;

    /* renamed from: i */
    private boolean f5466i;

    /* renamed from: j */
    private Drawable f5467j;

    /* renamed from: k */
    private Drawable f5468k;

    /* renamed from: l */
    private C0653d f5469l;

    /* renamed from: m */
    private final int f5470m;

    /* renamed from: n */
    private final int f5471n;

    /* renamed from: o */
    private final int f5472o;

    /* renamed from: p */
    private C0652c f5473p;

    /* compiled from: ActionBarDrawerToggle.java */
    @Deprecated
    /* renamed from: androidx.legacy.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0650a {
        @Nullable
        /* renamed from: a */
        Drawable m33528a();

        /* renamed from: a */
        void m33527a(@StringRes int i);

        /* renamed from: a */
        void m33526a(Drawable drawable, @StringRes int i);
    }

    /* compiled from: ActionBarDrawerToggle.java */
    @Deprecated
    /* renamed from: androidx.legacy.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0651b {
        @Nullable
        /* renamed from: a */
        AbstractC0650a m33525a();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
    /* renamed from: b */
    public void mo33532b(int i) {
    }

    public C0649a(Activity activity, DrawerLayout drawerLayout, @DrawableRes int i, @StringRes int i2, @StringRes int i3) {
        this(activity, drawerLayout, !m33541a(activity), i, i2, i3);
    }

    /* renamed from: a */
    private static boolean m33541a(Context context) {
        return context.getApplicationInfo().targetSdkVersion >= 21 && Build.VERSION.SDK_INT >= 21;
    }

    public C0649a(Activity activity, DrawerLayout drawerLayout, boolean z, @DrawableRes int i, @StringRes int i2, @StringRes int i3) {
        this.f5465h = true;
        this.f5462a = activity;
        if (activity instanceof AbstractC0651b) {
            this.f5463f = ((AbstractC0651b) activity).m33525a();
        } else {
            this.f5463f = null;
        }
        this.f5464g = drawerLayout;
        this.f5470m = i;
        this.f5471n = i2;
        this.f5472o = i3;
        this.f5467j = m33530c();
        this.f5468k = ContextCompat.m35941a(activity, i);
        this.f5469l = new C0653d(this.f5468k);
        this.f5469l.m33522b(z ? f5460d : 0.0f);
    }

    /* renamed from: a */
    public void m33543a() {
        if (this.f5464g.m34245g(GravityCompat.f4069b)) {
            this.f5469l.m33523a(1.0f);
        } else {
            this.f5469l.m33523a(0.0f);
        }
        if (this.f5465h) {
            m33538a(this.f5469l, this.f5464g.m34245g(GravityCompat.f4069b) ? this.f5472o : this.f5471n);
        }
    }

    /* renamed from: a */
    public void m33539a(Drawable drawable) {
        if (drawable == null) {
            this.f5467j = m33530c();
            this.f5466i = false;
        } else {
            this.f5467j = drawable;
            this.f5466i = true;
        }
        if (!this.f5465h) {
            m33538a(this.f5467j, 0);
        }
    }

    /* renamed from: a */
    public void m33542a(int i) {
        m33539a(i != 0 ? ContextCompat.m35941a(this.f5462a, i) : null);
    }

    /* renamed from: a */
    public void m33534a(boolean z) {
        if (z != this.f5465h) {
            if (z) {
                m33538a(this.f5469l, this.f5464g.m34245g(GravityCompat.f4069b) ? this.f5472o : this.f5471n);
            } else {
                m33538a(this.f5467j, 0);
            }
            this.f5465h = z;
        }
    }

    /* renamed from: b */
    public boolean m33533b() {
        return this.f5465h;
    }

    /* renamed from: a */
    public void m33540a(Configuration configuration) {
        if (!this.f5466i) {
            this.f5467j = m33530c();
        }
        this.f5468k = ContextCompat.m35941a(this.f5462a, this.f5470m);
        m33543a();
    }

    /* renamed from: a */
    public boolean m33537a(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != f5461e || !this.f5465h) {
            return false;
        }
        if (this.f5464g.m34242h(GravityCompat.f4069b)) {
            this.f5464g.m34248f(GravityCompat.f4069b);
            return true;
        }
        this.f5464g.m34251e(GravityCompat.f4069b);
        return true;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
    /* renamed from: a */
    public void mo33535a(View view, float f) {
        float f2;
        float a = this.f5469l.m33524a();
        if (f > 0.5f) {
            f2 = Math.max(a, Math.max(0.0f, f - 0.5f) * 2.0f);
        } else {
            f2 = Math.min(a, f * 2.0f);
        }
        this.f5469l.m33523a(f2);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
    /* renamed from: a */
    public void mo33536a(View view) {
        this.f5469l.m33523a(1.0f);
        if (this.f5465h) {
            m33529c(this.f5472o);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
    /* renamed from: b */
    public void mo33531b(View view) {
        this.f5469l.m33523a(0.0f);
        if (this.f5465h) {
            m33529c(this.f5471n);
        }
    }

    /* renamed from: c */
    private Drawable m33530c() {
        Context context;
        AbstractC0650a aVar = this.f5463f;
        if (aVar != null) {
            return aVar.m33528a();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f5462a.getActionBar();
            if (actionBar != null) {
                context = actionBar.getThemedContext();
            } else {
                context = this.f5462a;
            }
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, f5459c, 16843470, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }
        TypedArray obtainStyledAttributes2 = this.f5462a.obtainStyledAttributes(f5459c);
        Drawable drawable2 = obtainStyledAttributes2.getDrawable(0);
        obtainStyledAttributes2.recycle();
        return drawable2;
    }

    /* renamed from: a */
    private void m33538a(Drawable drawable, int i) {
        AbstractC0650a aVar = this.f5463f;
        if (aVar != null) {
            aVar.m33526a(drawable, i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f5462a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i);
            }
        } else {
            if (this.f5473p == null) {
                this.f5473p = new C0652c(this.f5462a);
            }
            if (this.f5473p.f5474a != null) {
                try {
                    ActionBar actionBar2 = this.f5462a.getActionBar();
                    this.f5473p.f5474a.invoke(actionBar2, drawable);
                    this.f5473p.f5475b.invoke(actionBar2, Integer.valueOf(i));
                } catch (Exception e) {
                    Log.w(f5458b, "Couldn't set home-as-up indicator via JB-MR2 API", e);
                }
            } else if (this.f5473p.f5476c != null) {
                this.f5473p.f5476c.setImageDrawable(drawable);
            } else {
                Log.w(f5458b, "Couldn't set home-as-up indicator");
            }
        }
    }

    /* renamed from: c */
    private void m33529c(int i) {
        AbstractC0650a aVar = this.f5463f;
        if (aVar != null) {
            aVar.m33527a(i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f5462a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeActionContentDescription(i);
            }
        } else {
            if (this.f5473p == null) {
                this.f5473p = new C0652c(this.f5462a);
            }
            if (this.f5473p.f5474a != null) {
                try {
                    ActionBar actionBar2 = this.f5462a.getActionBar();
                    this.f5473p.f5475b.invoke(actionBar2, Integer.valueOf(i));
                    actionBar2.setSubtitle(actionBar2.getSubtitle());
                } catch (Exception e) {
                    Log.w(f5458b, "Couldn't set content description via JB-MR2 API", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.legacy.a.a$c */
    /* loaded from: classes.dex */
    public static class C0652c {

        /* renamed from: a */
        Method f5474a;

        /* renamed from: b */
        Method f5475b;

        /* renamed from: c */
        ImageView f5476c;

        C0652c(Activity activity) {
            try {
                this.f5474a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.f5475b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View findViewById = activity.findViewById(C0649a.f5461e);
                if (findViewById != null) {
                    ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                    if (viewGroup.getChildCount() == 2) {
                        View childAt = viewGroup.getChildAt(0);
                        View childAt2 = childAt.getId() != C0649a.f5461e ? childAt : viewGroup.getChildAt(1);
                        if (childAt2 instanceof ImageView) {
                            this.f5476c = (ImageView) childAt2;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.legacy.a.a$d */
    /* loaded from: classes.dex */
    public class C0653d extends InsetDrawable implements Drawable.Callback {

        /* renamed from: b */
        private final boolean f5478b;

        /* renamed from: c */
        private final Rect f5479c;

        /* renamed from: d */
        private float f5480d;

        /* renamed from: e */
        private float f5481e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0653d(Drawable drawable) {
            super(drawable, 0);
            boolean z = false;
            this.f5478b = Build.VERSION.SDK_INT > 18 ? true : z;
            this.f5479c = new Rect();
        }

        /* renamed from: a */
        public void m33523a(float f) {
            this.f5480d = f;
            invalidateSelf();
        }

        /* renamed from: a */
        public float m33524a() {
            return this.f5480d;
        }

        /* renamed from: b */
        public void m33522b(float f) {
            this.f5481e = f;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            copyBounds(this.f5479c);
            canvas.save();
            int i = 1;
            boolean z = ViewCompat.m35191p(C0649a.this.f5462a.getWindow().getDecorView()) == 1;
            if (z) {
                i = -1;
            }
            float width = this.f5479c.width();
            canvas.translate((-this.f5481e) * width * this.f5480d * i, 0.0f);
            if (z && !this.f5478b) {
                canvas.translate(width, 0.0f);
                canvas.scale(-1.0f, 1.0f);
            }
            super.draw(canvas);
            canvas.restore();
        }
    }
}
