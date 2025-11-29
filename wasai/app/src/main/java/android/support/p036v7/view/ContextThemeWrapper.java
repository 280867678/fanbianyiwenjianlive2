package android.support.p036v7.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.support.p036v7.p037a.C0512a;
import android.view.LayoutInflater;

/* renamed from: android.support.v7.view.d */
/* loaded from: classes.dex */
public class ContextThemeWrapper extends ContextWrapper {

    /* renamed from: a */
    private int f3038a;

    /* renamed from: b */
    private Resources.Theme f3039b;

    /* renamed from: c */
    private LayoutInflater f3040c;

    /* renamed from: d */
    private Configuration f3041d;

    /* renamed from: e */
    private Resources f3042e;

    public ContextThemeWrapper() {
        super(null);
    }

    public ContextThemeWrapper(Context context, int i) {
        super(context);
        this.f3038a = i;
    }

    public ContextThemeWrapper(Context context, Resources.Theme theme) {
        super(context);
        this.f3039b = theme;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m23099b();
    }

    /* renamed from: b */
    private Resources m23099b() {
        if (this.f3042e == null) {
            if (this.f3041d == null) {
                this.f3042e = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.f3042e = createConfigurationContext(this.f3041d).getResources();
            }
        }
        return this.f3042e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f3038a != i) {
            this.f3038a = i;
            m23098c();
        }
    }

    /* renamed from: a */
    public int m23101a() {
        return this.f3038a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f3039b;
        if (theme != null) {
            return theme;
        }
        if (this.f3038a == 0) {
            this.f3038a = C0512a.C0521i.Theme_AppCompat_Light;
        }
        m23098c();
        return this.f3039b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f3040c == null) {
            this.f3040c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f3040c;
    }

    /* renamed from: a */
    protected void m23100a(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    /* renamed from: c */
    private void m23098c() {
        boolean z = this.f3039b == null;
        if (z) {
            this.f3039b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f3039b.setTo(theme);
            }
        }
        m23100a(this.f3039b, this.f3038a, z);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }
}
