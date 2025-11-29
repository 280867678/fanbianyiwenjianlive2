package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0072R;

/* loaded from: classes.dex */
public class ContextThemeWrapper extends ContextWrapper {

    /* renamed from: a */
    public int f499a;

    /* renamed from: b */
    public Resources.Theme f500b;

    /* renamed from: c */
    public LayoutInflater f501c;

    /* renamed from: d */
    public Configuration f502d;

    /* renamed from: e */
    public Resources f503e;

    public ContextThemeWrapper() {
        super(null);
    }

    /* renamed from: a */
    public void m42390a(Configuration configuration) {
        if (this.f503e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f502d == null) {
            this.f502d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: b */
    public int m42388b() {
        return this.f499a;
    }

    /* renamed from: c */
    public final void m42387c() {
        boolean z = this.f500b == null;
        if (z) {
            this.f500b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f500b.setTo(theme);
            }
        }
        m42389a(this.f500b, this.f499a, z);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m42391a();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f501c == null) {
            this.f501c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f501c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f500b;
        if (theme != null) {
            return theme;
        }
        if (this.f499a == 0) {
            this.f499a = C0072R.C0079style.Theme_AppCompat_Light;
        }
        m42387c();
        return this.f500b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f499a != i) {
            this.f499a = i;
            m42387c();
        }
    }

    public ContextThemeWrapper(Context context, @StyleRes int i) {
        super(context);
        this.f499a = i;
    }

    public ContextThemeWrapper(Context context, Resources.Theme theme) {
        super(context);
        this.f500b = theme;
    }

    /* renamed from: a */
    public final Resources m42391a() {
        if (this.f503e == null) {
            Configuration configuration = this.f502d;
            if (configuration == null) {
                this.f503e = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.f503e = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources = super.getResources();
                Configuration configuration2 = new Configuration(resources.getConfiguration());
                configuration2.updateFrom(this.f502d);
                this.f503e = new Resources(resources.getAssets(), resources.getDisplayMetrics(), configuration2);
            }
        }
        return this.f503e;
    }

    /* renamed from: a */
    public void m42389a(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }
}
