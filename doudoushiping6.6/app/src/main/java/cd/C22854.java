package cd;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̗̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22854 extends ContextWrapper {
    private LayoutInflater mInflater;
    private Resources mResources;

    /* renamed from: ̗̖̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private Resources.Theme f69326;

    /* renamed from: ̗̙̖̖̖̙̖  reason: not valid java name and contains not printable characters */
    private int f69327;

    /* renamed from: ̗̙̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private Configuration f69328;

    public C22854() {
        super(null);
    }

    public C22854(Context context, @AbstractC22958 int i) {
        super(context);
        this.f69327 = i;
    }

    public C22854(Context context, Resources.Theme theme) {
        super(context);
        this.f69326 = theme;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public void applyOverrideConfiguration(Configuration configuration) {
        if (this.mResources != null) {
            throw new IllegalStateException(CryptoBox.decrypt("BB565448776722DED121E9CF852C1310F86D18F880C6FCBC28619E00369257825282CC6F5993C353BC00B4F4C70161FFCF857C3EB49DA3D3"));
        } else if (this.f69328 == null) {
            this.f69328 = new Configuration(configuration);
        } else {
            throw new IllegalStateException(CryptoBox.decrypt("56CC94F3B4984303408FF5FE8BFDE749E6DD7D197DD8CC50E4DC4EFC5F4203603970A9496180F01624C6711C5F457233"));
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m73294();
    }

    /* renamed from: ̖̗̖̙̗  reason: not valid java name and contains not printable characters */
    private Resources m73294() {
        if (this.mResources == null) {
            if (this.f69328 == null) {
                this.mResources = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.mResources = createConfigurationContext(this.f69328).getResources();
            }
        }
        return this.mResources;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f69327 != i) {
            this.f69327 = i;
            m73295();
        }
    }

    /* renamed from: ̖̗̙̗̙  reason: not valid java name and contains not printable characters */
    public int m73296() {
        return this.f69327;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f69326;
        if (theme != null) {
            return theme;
        }
        if (this.f69327 == 0) {
            this.f69327 = C22831.Theme_AppCompat_Light;
        }
        m73295();
        return this.f69326;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!CryptoBox.decrypt("C6AF466F975BB7A904AA7F170186D626").equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.mInflater == null) {
            this.mInflater = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.mInflater;
    }

    protected void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    /* renamed from: ̖̗̙̗̗  reason: not valid java name and contains not printable characters */
    private void m73295() {
        boolean z = this.f69326 == null;
        if (z) {
            this.f69326 = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f69326.setTo(theme);
            }
        }
        onApplyThemeResource(this.f69326, this.f69327, z);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }
}
