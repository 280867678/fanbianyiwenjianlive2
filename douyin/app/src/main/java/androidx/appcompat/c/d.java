package androidx.appcompat.c;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;

/* compiled from: ContextThemeWrapper.java */
/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    private int f121a;

    /* renamed from: b  reason: collision with root package name */
    private Resources.Theme f122b;

    /* renamed from: c  reason: collision with root package name */
    private LayoutInflater f123c;

    /* renamed from: d  reason: collision with root package name */
    private Configuration f124d;
    private Resources e;

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.e == null) {
            Configuration configuration = this.f124d;
            if (configuration == null) {
                this.e = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.e = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources = super.getResources();
                Configuration configuration2 = new Configuration(resources.getConfiguration());
                configuration2.updateFrom(this.f124d);
                this.e = new Resources(resources.getAssets(), resources.getDisplayMetrics(), configuration2);
            }
        }
        return this.e;
    }

    private void c() {
        boolean z = this.f122b == null;
        if (z) {
            this.f122b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f122b.setTo(theme);
            }
        }
        a(this.f122b, this.f121a, z);
    }

    public void a(Configuration configuration) {
        if (this.e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f124d == null) {
            this.f124d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f123c == null) {
            this.f123c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f123c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f122b;
        if (theme != null) {
            return theme;
        }
        if (this.f121a == 0) {
            this.f121a = R.style.Theme_AppCompat_Light;
        }
        c();
        return this.f122b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f121a != i) {
            this.f121a = i;
            c();
        }
    }

    public d(Context context, @StyleRes int i) {
        super(context);
        this.f121a = i;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f122b = theme;
    }

    public int a() {
        return this.f121a;
    }

    protected void a(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }
}
