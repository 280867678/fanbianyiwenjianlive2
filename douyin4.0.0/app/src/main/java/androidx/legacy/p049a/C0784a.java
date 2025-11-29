package androidx.legacy.p049a;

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
public class C0784a implements DrawerLayout.AbstractC0676c {

    /* renamed from: b */
    private static final String f6913b = "ActionBarDrawerToggle";

    /* renamed from: c */
    private static final int[] f6914c = {16843531};

    /* renamed from: d */
    private static final float f6915d = 0.33333334f;

    /* renamed from: e */
    private static final int f6916e = 16908332;

    /* renamed from: a */
    final Activity f6917a;

    /* renamed from: f */
    private final AbstractC0785a f6918f;

    /* renamed from: g */
    private final DrawerLayout f6919g;

    /* renamed from: h */
    private boolean f6920h;

    /* renamed from: i */
    private boolean f6921i;

    /* renamed from: j */
    private Drawable f6922j;

    /* renamed from: k */
    private Drawable f6923k;

    /* renamed from: l */
    private C0788d f6924l;

    /* renamed from: m */
    private final int f6925m;

    /* renamed from: n */
    private final int f6926n;

    /* renamed from: o */
    private final int f6927o;

    /* renamed from: p */
    private C0787c f6928p;

    /* compiled from: ActionBarDrawerToggle.java */
    @Deprecated
    /* renamed from: androidx.legacy.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0785a {
        @Nullable
        /* renamed from: a */
        Drawable m37209a();

        /* renamed from: a */
        void m37208a(@StringRes int i);

        /* renamed from: a */
        void m37207a(Drawable drawable, @StringRes int i);
    }

    /* compiled from: ActionBarDrawerToggle.java */
    @Deprecated
    /* renamed from: androidx.legacy.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0786b {
        @Nullable
        /* renamed from: a */
        AbstractC0785a m37206a();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
    /* renamed from: b */
    public void mo37213b(int i) {
    }

    public C0784a(Activity activity, DrawerLayout drawerLayout, @DrawableRes int i, @StringRes int i2, @StringRes int i3) {
        this(activity, drawerLayout, !m37222a(activity), i, i2, i3);
    }

    /* renamed from: a */
    private static boolean m37222a(Context context) {
        return context.getApplicationInfo().targetSdkVersion >= 21 && Build.VERSION.SDK_INT >= 21;
    }

    public C0784a(Activity activity, DrawerLayout drawerLayout, boolean z, @DrawableRes int i, @StringRes int i2, @StringRes int i3) {
        this.f6920h = true;
        this.f6917a = activity;
        if (activity instanceof AbstractC0786b) {
            this.f6918f = ((AbstractC0786b) activity).m37206a();
        } else {
            this.f6918f = null;
        }
        this.f6919g = drawerLayout;
        this.f6925m = i;
        this.f6926n = i2;
        this.f6927o = i3;
        this.f6922j = m37211c();
        this.f6923k = ContextCompat.m39737a(activity, i);
        this.f6924l = new C0788d(this.f6923k);
        this.f6924l.m37203b(z ? f6915d : 0.0f);
    }

    /* renamed from: a */
    public void m37224a() {
        if (this.f6919g.m37949g(GravityCompat.f5497b)) {
            this.f6924l.m37204a(1.0f);
        } else {
            this.f6924l.m37204a(0.0f);
        }
        if (this.f6920h) {
            m37219a(this.f6924l, this.f6919g.m37949g(GravityCompat.f5497b) ? this.f6927o : this.f6926n);
        }
    }

    /* renamed from: a */
    public void m37220a(Drawable drawable) {
        if (drawable == null) {
            this.f6922j = m37211c();
            this.f6921i = false;
        } else {
            this.f6922j = drawable;
            this.f6921i = true;
        }
        if (!this.f6920h) {
            m37219a(this.f6922j, 0);
        }
    }

    /* renamed from: a */
    public void m37223a(int i) {
        m37220a(i != 0 ? ContextCompat.m39737a(this.f6917a, i) : null);
    }

    /* renamed from: a */
    public void m37215a(boolean z) {
        if (z != this.f6920h) {
            if (z) {
                m37219a(this.f6924l, this.f6919g.m37949g(GravityCompat.f5497b) ? this.f6927o : this.f6926n);
            } else {
                m37219a(this.f6922j, 0);
            }
            this.f6920h = z;
        }
    }

    /* renamed from: b */
    public boolean m37214b() {
        return this.f6920h;
    }

    /* renamed from: a */
    public void m37221a(Configuration configuration) {
        if (!this.f6921i) {
            this.f6922j = m37211c();
        }
        this.f6923k = ContextCompat.m39737a(this.f6917a, this.f6925m);
        m37224a();
    }

    /* renamed from: a */
    public boolean m37218a(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != f6916e || !this.f6920h) {
            return false;
        }
        if (this.f6919g.m37946h(GravityCompat.f5497b)) {
            this.f6919g.m37952f(GravityCompat.f5497b);
            return true;
        }
        this.f6919g.m37955e(GravityCompat.f5497b);
        return true;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
    /* renamed from: a */
    public void mo37216a(View view, float f) {
        float f2;
        float a = this.f6924l.m37205a();
        if (f > 0.5f) {
            f2 = Math.max(a, Math.max(0.0f, f - 0.5f) * 2.0f);
        } else {
            f2 = Math.min(a, f * 2.0f);
        }
        this.f6924l.m37204a(f2);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
    /* renamed from: a */
    public void mo37217a(View view) {
        this.f6924l.m37204a(1.0f);
        if (this.f6920h) {
            m37210c(this.f6927o);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
    /* renamed from: b */
    public void mo37212b(View view) {
        this.f6924l.m37204a(0.0f);
        if (this.f6920h) {
            m37210c(this.f6926n);
        }
    }

    /* renamed from: c */
    private Drawable m37211c() {
        Context context;
        AbstractC0785a aVar = this.f6918f;
        if (aVar != null) {
            return aVar.m37209a();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f6917a.getActionBar();
            if (actionBar != null) {
                context = actionBar.getThemedContext();
            } else {
                context = this.f6917a;
            }
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, f6914c, 16843470, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }
        TypedArray obtainStyledAttributes2 = this.f6917a.obtainStyledAttributes(f6914c);
        Drawable drawable2 = obtainStyledAttributes2.getDrawable(0);
        obtainStyledAttributes2.recycle();
        return drawable2;
    }

    /* renamed from: a */
    private void m37219a(Drawable drawable, int i) {
        AbstractC0785a aVar = this.f6918f;
        if (aVar != null) {
            aVar.m37207a(drawable, i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f6917a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i);
            }
        } else {
            if (this.f6928p == null) {
                this.f6928p = new C0787c(this.f6917a);
            }
            if (this.f6928p.f6929a != null) {
                try {
                    ActionBar actionBar2 = this.f6917a.getActionBar();
                    this.f6928p.f6929a.invoke(actionBar2, drawable);
                    this.f6928p.f6930b.invoke(actionBar2, Integer.valueOf(i));
                } catch (Exception e) {
                    Log.w(f6913b, "Couldn't set home-as-up indicator via JB-MR2 API", e);
                }
            } else if (this.f6928p.f6931c != null) {
                this.f6928p.f6931c.setImageDrawable(drawable);
            } else {
                Log.w(f6913b, "Couldn't set home-as-up indicator");
            }
        }
    }

    /* renamed from: c */
    private void m37210c(int i) {
        AbstractC0785a aVar = this.f6918f;
        if (aVar != null) {
            aVar.m37208a(i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f6917a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeActionContentDescription(i);
            }
        } else {
            if (this.f6928p == null) {
                this.f6928p = new C0787c(this.f6917a);
            }
            if (this.f6928p.f6929a != null) {
                try {
                    ActionBar actionBar2 = this.f6917a.getActionBar();
                    this.f6928p.f6930b.invoke(actionBar2, Integer.valueOf(i));
                    actionBar2.setSubtitle(actionBar2.getSubtitle());
                } catch (Exception e) {
                    Log.w(f6913b, "Couldn't set content description via JB-MR2 API", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.legacy.a.a$c */
    /* loaded from: classes.dex */
    public static class C0787c {

        /* renamed from: a */
        Method f6929a;

        /* renamed from: b */
        Method f6930b;

        /* renamed from: c */
        ImageView f6931c;

        C0787c(Activity activity) {
            try {
                this.f6929a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.f6930b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View findViewById = activity.findViewById(C0784a.f6916e);
                if (findViewById != null) {
                    ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                    if (viewGroup.getChildCount() == 2) {
                        View childAt = viewGroup.getChildAt(0);
                        View childAt2 = childAt.getId() != C0784a.f6916e ? childAt : viewGroup.getChildAt(1);
                        if (childAt2 instanceof ImageView) {
                            this.f6931c = (ImageView) childAt2;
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
    public class C0788d extends InsetDrawable implements Drawable.Callback {

        /* renamed from: b */
        private final boolean f6933b;

        /* renamed from: c */
        private final Rect f6934c;

        /* renamed from: d */
        private float f6935d;

        /* renamed from: e */
        private float f6936e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0788d(Drawable drawable) {
            super(drawable, 0);
            boolean z = false;
            this.f6933b = Build.VERSION.SDK_INT > 18 ? true : z;
            this.f6934c = new Rect();
        }

        /* renamed from: a */
        public void m37204a(float f) {
            this.f6935d = f;
            invalidateSelf();
        }

        /* renamed from: a */
        public float m37205a() {
            return this.f6935d;
        }

        /* renamed from: b */
        public void m37203b(float f) {
            this.f6936e = f;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            copyBounds(this.f6934c);
            canvas.save();
            int i = 1;
            boolean z = ViewCompat.m38953p(C0784a.this.f6917a.getWindow().getDecorView()) == 1;
            if (z) {
                i = -1;
            }
            float width = this.f6934c.width();
            canvas.translate((-this.f6936e) * width * this.f6935d * i, 0.0f);
            if (z && !this.f6933b) {
                canvas.translate(width, 0.0f);
                canvas.scale(-1.0f, 1.0f);
            }
            super.draw(canvas);
            canvas.restore();
        }
    }
}
