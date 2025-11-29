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
    private int f556a;

    /* renamed from: b */
    private Resources.Theme f557b;

    /* renamed from: c */
    private LayoutInflater f558c;

    /* renamed from: d */
    private Configuration f559d;

    /* renamed from: e */
    private Resources f560e;

    public ContextThemeWrapper() {
        super(null);
    }

    public ContextThemeWrapper(Context context, @StyleRes int i) {
        super(context);
        this.f556a = i;
    }

    public ContextThemeWrapper(Context context, Resources.Theme theme) {
        super(context);
        this.f557b = theme;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: a */
    public void m38405a(Configuration configuration) {
        if (this.f560e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f559d == null) {
            this.f559d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m38403b();
    }

    /* renamed from: b */
    private Resources m38403b() {
        if (this.f560e == null) {
            if (this.f559d == null) {
                this.f560e = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.f560e = createConfigurationContext(this.f559d).getResources();
            }
        }
        return this.f560e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f556a != i) {
            this.f556a = i;
            m38402c();
        }
    }

    /* renamed from: a */
    public int m38406a() {
        return this.f556a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f557b;
        if (theme != null) {
            return theme;
        }
        if (this.f556a == 0) {
            this.f556a = C0060R.style.Theme_AppCompat_Light;
        }
        m38402c();
        return this.f557b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f558c == null) {
            this.f558c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f558c;
    }

    /* renamed from: a */
    protected void m38404a(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    /* renamed from: c */
    private void m38402c() {
        boolean z = this.f557b == null;
        if (z) {
            this.f557b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f557b.setTo(theme);
            }
        }
        m38404a(this.f557b, this.f556a, z);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }
}
