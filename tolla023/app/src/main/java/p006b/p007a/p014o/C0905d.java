package p006b.p007a.p014o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import p006b.p007a.C0879i;

/* renamed from: b.a.o.d */
/* loaded from: classes.dex */
public class C0905d extends ContextWrapper {

    /* renamed from: a */
    private int f4759a;

    /* renamed from: b */
    private Resources.Theme f4760b;

    /* renamed from: c */
    private LayoutInflater f4761c;

    /* renamed from: d */
    private Configuration f4762d;

    /* renamed from: e */
    private Resources f4763e;

    public C0905d() {
        super(null);
    }

    public C0905d(Context context, int i) {
        super(context);
        this.f4759a = i;
    }

    public C0905d(Context context, Resources.Theme theme) {
        super(context);
        this.f4760b = theme;
    }

    /* renamed from: b */
    private Resources m23702b() {
        Resources resources;
        if (this.f4763e == null) {
            Configuration configuration = this.f4762d;
            if (configuration == null) {
                resources = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                resources = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources2 = super.getResources();
                Configuration configuration2 = new Configuration(resources2.getConfiguration());
                configuration2.updateFrom(this.f4762d);
                this.f4763e = new Resources(resources2.getAssets(), resources2.getDisplayMetrics(), configuration2);
            }
            this.f4763e = resources;
        }
        return this.f4763e;
    }

    /* renamed from: d */
    private void m23700d() {
        boolean z = this.f4760b == null;
        if (z) {
            this.f4760b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f4760b.setTo(theme);
            }
        }
        m23699e(this.f4760b, this.f4759a, z);
    }

    /* renamed from: a */
    public void m23703a(Configuration configuration) {
        if (this.f4763e == null) {
            if (this.f4762d != null) {
                throw new IllegalStateException("Override configuration has already been set");
            }
            this.f4762d = new Configuration(configuration);
            return;
        }
        throw new IllegalStateException("getResources() or getAssets() has already been called");
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: c */
    public int m23701c() {
        return this.f4759a;
    }

    /* renamed from: e */
    protected void m23699e(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m23702b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.f4761c == null) {
                this.f4761c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.f4761c;
        }
        return getBaseContext().getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f4760b;
        if (theme != null) {
            return theme;
        }
        if (this.f4759a == 0) {
            this.f4759a = C0879i.f4397e;
        }
        m23700d();
        return this.f4760b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f4759a != i) {
            this.f4759a = i;
            m23700d();
        }
    }
}
