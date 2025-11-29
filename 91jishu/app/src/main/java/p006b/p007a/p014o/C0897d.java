package p006b.p007a.p014o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import p006b.p007a.C0871i;

/* renamed from: b.a.o.d */
/* loaded from: classes.dex */
public class C0897d extends ContextWrapper {

    /* renamed from: a */
    private int f4774a;

    /* renamed from: b */
    private Resources.Theme f4775b;

    /* renamed from: c */
    private LayoutInflater f4776c;

    /* renamed from: d */
    private Configuration f4777d;

    /* renamed from: e */
    private Resources f4778e;

    public C0897d() {
        super(null);
    }

    public C0897d(Context context, int i) {
        super(context);
        this.f4774a = i;
    }

    public C0897d(Context context, Resources.Theme theme) {
        super(context);
        this.f4775b = theme;
    }

    /* renamed from: b */
    private Resources m22657b() {
        Resources resources;
        if (this.f4778e == null) {
            Configuration configuration = this.f4777d;
            if (configuration == null) {
                resources = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                resources = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources2 = super.getResources();
                Configuration configuration2 = new Configuration(resources2.getConfiguration());
                configuration2.updateFrom(this.f4777d);
                this.f4778e = new Resources(resources2.getAssets(), resources2.getDisplayMetrics(), configuration2);
            }
            this.f4778e = resources;
        }
        return this.f4778e;
    }

    /* renamed from: d */
    private void m22655d() {
        boolean z = this.f4775b == null;
        if (z) {
            this.f4775b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f4775b.setTo(theme);
            }
        }
        m22654e(this.f4775b, this.f4774a, z);
    }

    /* renamed from: a */
    public void m22658a(Configuration configuration) {
        if (this.f4778e == null) {
            if (this.f4777d != null) {
                throw new IllegalStateException("Override configuration has already been set");
            }
            this.f4777d = new Configuration(configuration);
            return;
        }
        throw new IllegalStateException("getResources() or getAssets() has already been called");
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: c */
    public int m22656c() {
        return this.f4774a;
    }

    /* renamed from: e */
    protected void m22654e(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m22657b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.f4776c == null) {
                this.f4776c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.f4776c;
        }
        return getBaseContext().getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f4775b;
        if (theme != null) {
            return theme;
        }
        if (this.f4774a == 0) {
            this.f4774a = C0871i.f4412e;
        }
        m22655d();
        return this.f4775b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f4774a != i) {
            this.f4774a = i;
            m22655d();
        }
    }
}
