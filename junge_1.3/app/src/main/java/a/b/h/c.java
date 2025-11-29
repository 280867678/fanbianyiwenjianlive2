package a.b.h;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* loaded from: classes.dex */
public class c extends ContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    public int f158a;

    /* renamed from: b  reason: collision with root package name */
    public Resources.Theme f159b;

    /* renamed from: c  reason: collision with root package name */
    public LayoutInflater f160c;

    /* renamed from: d  reason: collision with root package name */
    public Resources f161d;

    public c() {
        super(null);
    }

    public c(Context context, int i) {
        super(context);
        this.f158a = i;
    }

    public final void a() {
        if (this.f159b == null) {
            this.f159b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f159b.setTo(theme);
            }
        }
        this.f159b.applyStyle(this.f158a, true);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f161d == null) {
            this.f161d = super.getResources();
        }
        return this.f161d;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f160c == null) {
            this.f160c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f160c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f159b;
        if (theme != null) {
            return theme;
        }
        if (this.f158a == 0) {
            this.f158a = 2131820979;
        }
        a();
        return this.f159b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f158a != i) {
            this.f158a = i;
            a();
        }
    }
}
