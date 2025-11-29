package tencent.p426n;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* renamed from: tencent.n.c */
/* loaded from: classes.dex */
public class ContextThemeWrapper extends ContextWrapper {

    /* renamed from: a */
    public int f14077a;

    /* renamed from: b */
    public Resources.Theme f14078b;

    /* renamed from: c */
    public LayoutInflater f14079c;

    /* renamed from: d */
    public Configuration f14080d;

    /* renamed from: e */
    public Resources f14081e;

    public ContextThemeWrapper() {
        super(null);
    }

    /* renamed from: a */
    public void m6940a(Configuration configuration) {
        if (this.f14081e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f14080d == null) {
            this.f14080d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: b */
    public final void m6939b() {
        if (this.f14078b == null) {
            this.f14078b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f14078b.setTo(theme);
            }
        }
        this.f14078b.applyStyle(this.f14077a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f14081e == null) {
            Configuration configuration = this.f14080d;
            if (configuration == null) {
                this.f14081e = super.getResources();
            } else {
                this.f14081e = createConfigurationContext(configuration).getResources();
            }
        }
        return this.f14081e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f14079c == null) {
            this.f14079c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f14079c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f14078b;
        if (theme != null) {
            return theme;
        }
        if (this.f14077a == 0) {
            this.f14077a = 2131755526;
        }
        m6939b();
        return this.f14078b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f14077a != i) {
            this.f14077a = i;
            m6939b();
        }
    }

    public ContextThemeWrapper(Context context, int i) {
        super(context);
        this.f14077a = i;
    }

    public ContextThemeWrapper(Context context, Resources.Theme theme) {
        super(context);
        this.f14078b = theme;
    }
}
