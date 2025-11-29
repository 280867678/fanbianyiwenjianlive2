package a.b.w.h;

import a.b.a.s0;
import a.b.w.a.a;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* compiled from: ContextThemeWrapper.java */
/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    private int f852a;

    /* renamed from: b  reason: collision with root package name */
    private Resources.Theme f853b;

    /* renamed from: c  reason: collision with root package name */
    private LayoutInflater f854c;

    /* renamed from: d  reason: collision with root package name */
    private Configuration f855d;

    /* renamed from: e  reason: collision with root package name */
    private Resources f856e;

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.f856e == null) {
            Configuration configuration = this.f855d;
            if (configuration == null) {
                this.f856e = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.f856e = createConfigurationContext(configuration).getResources();
            }
        }
        return this.f856e;
    }

    private void c() {
        boolean z = this.f853b == null;
        if (z) {
            this.f853b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f853b.setTo(theme);
            }
        }
        a(this.f853b, this.f852a, z);
    }

    public void a(Configuration configuration) {
        if (this.f856e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f855d == null) {
            this.f855d = new Configuration(configuration);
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
        if (this.f854c == null) {
            this.f854c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f854c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f853b;
        if (theme != null) {
            return theme;
        }
        if (this.f852a == 0) {
            this.f852a = a.k.Theme_AppCompat_Light;
        }
        c();
        return this.f853b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i2) {
        if (this.f852a != i2) {
            this.f852a = i2;
            c();
        }
    }

    public d(Context context, @s0 int i2) {
        super(context);
        this.f852a = i2;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f853b = theme;
    }

    public int a() {
        return this.f852a;
    }

    protected void a(Resources.Theme theme, int i2, boolean z) {
        theme.applyStyle(i2, true);
    }
}
