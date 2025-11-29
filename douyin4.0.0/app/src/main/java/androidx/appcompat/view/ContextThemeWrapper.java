package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0060R;

/* renamed from: androidx.appcompat.view.d */
/* loaded from: classes.dex */
public class ContextThemeWrapper extends ContextWrapper {

    /* renamed from: a */
    private int f554a;

    /* renamed from: b */
    private Resources.Theme f555b;

    /* renamed from: c */
    private LayoutInflater f556c;

    /* renamed from: d */
    private Configuration f557d;

    /* renamed from: e */
    private Resources f558e;

    public ContextThemeWrapper() {
        super(null);
    }

    public ContextThemeWrapper(Context context, @StyleRes int i) {
        super(context);
        this.f554a = i;
    }

    public ContextThemeWrapper(Context context, Resources.Theme theme) {
        super(context);
        this.f555b = theme;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: a */
    public void m43329a(Configuration configuration) {
        if (this.f558e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f557d == null) {
            this.f557d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m43327b();
    }

    /* renamed from: b */
    private Resources m43327b() {
        if (this.f558e == null) {
            if (this.f557d == null) {
                this.f558e = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.f558e = createConfigurationContext(this.f557d).getResources();
            } else {
                Resources resources = super.getResources();
                Configuration configuration = new Configuration(resources.getConfiguration());
                configuration.updateFrom(this.f557d);
                this.f558e = new Resources(resources.getAssets(), resources.getDisplayMetrics(), configuration);
            }
        }
        return this.f558e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f554a != i) {
            this.f554a = i;
            m43326c();
        }
    }

    /* renamed from: a */
    public int m43330a() {
        return this.f554a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f555b;
        if (theme != null) {
            return theme;
        }
        if (this.f554a == 0) {
            this.f554a = C0060R.style.Theme_AppCompat_Light;
        }
        m43326c();
        return this.f555b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f556c == null) {
            this.f556c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f556c;
    }

    /* renamed from: a */
    protected void m43328a(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    /* renamed from: c */
    private void m43326c() {
        boolean z = this.f555b == null;
        if (z) {
            this.f555b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f555b.setTo(theme);
            }
        }
        m43328a(this.f555b, this.f554a, z);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }
}
