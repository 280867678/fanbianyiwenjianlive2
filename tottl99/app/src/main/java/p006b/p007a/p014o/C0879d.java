package p006b.p007a.p014o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import p006b.p007a.C0853i;

/* renamed from: b.a.o.d */
/* loaded from: classes.dex */
public class C0879d extends ContextWrapper {

    /* renamed from: a */
    private int f4768a;

    /* renamed from: b */
    private Resources.Theme f4769b;

    /* renamed from: c */
    private LayoutInflater f4770c;

    /* renamed from: d */
    private Configuration f4771d;

    /* renamed from: e */
    private Resources f4772e;

    public C0879d() {
        super(null);
    }

    public C0879d(Context context, int i) {
        super(context);
        this.f4768a = i;
    }

    public C0879d(Context context, Resources.Theme theme) {
        super(context);
        this.f4769b = theme;
    }

    /* renamed from: b */
    private Resources m4976b() {
        Resources resources;
        if (this.f4772e == null) {
            Configuration configuration = this.f4771d;
            if (configuration == null) {
                resources = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                resources = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources2 = super.getResources();
                Configuration configuration2 = new Configuration(resources2.getConfiguration());
                configuration2.updateFrom(this.f4771d);
                this.f4772e = new Resources(resources2.getAssets(), resources2.getDisplayMetrics(), configuration2);
            }
            this.f4772e = resources;
        }
        return this.f4772e;
    }

    /* renamed from: d */
    private void m4977d() {
        boolean z = this.f4769b == null;
        if (z) {
            this.f4769b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f4769b.setTo(theme);
            }
        }
        mo5162e(this.f4769b, this.f4768a, z);
    }

    /* renamed from: a */
    public void mo5159a(Configuration configuration) {
        if (this.f4772e == null) {
            if (this.f4771d != null) {
                throw new IllegalStateException("Override configuration has already been set");
            }
            this.f4771d = new Configuration(configuration);
            return;
        }
        throw new IllegalStateException("getResources() or getAssets() has already been called");
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: c */
    public int mo5161c() {
        return this.f4768a;
    }

    /* renamed from: e */
    protected void mo5162e(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m4976b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.f4770c == null) {
                this.f4770c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.f4770c;
        }
        return getBaseContext().getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f4769b;
        if (theme != null) {
            return theme;
        }
        if (this.f4768a == 0) {
            this.f4768a = C0853i.f4406e;
        }
        m4977d();
        return this.f4769b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f4768a != i) {
            this.f4768a = i;
            m4977d();
        }
    }
}
