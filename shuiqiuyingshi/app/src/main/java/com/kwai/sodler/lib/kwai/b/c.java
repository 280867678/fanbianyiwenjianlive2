package com.kwai.sodler.lib.kwai.b;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import com.kwad.sdk.utils.q;

/* loaded from: classes6.dex */
public final class c extends ContextThemeWrapper implements b {

    /* renamed from: a */
    private final ContextThemeWrapper f4008a;

    /* renamed from: b */
    private Resources.Theme f4009b;
    private int c;
    private String d;

    public c(ContextThemeWrapper contextThemeWrapper, String str) {
        super(contextThemeWrapper, 0);
        this.f4008a = contextThemeWrapper;
        this.d = str;
        this.c = ((Integer) q.a((Object) contextThemeWrapper, "getThemeResId", new Object[0])).intValue();
    }

    @Override // com.kwai.sodler.lib.kwai.b.b
    public final Context a() {
        return this.f4008a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return a.a(super.getApplicationContext(), this.d);
    }

    @Override // android.content.ContextWrapper
    public final Context getBaseContext() {
        return this.f4008a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        return a.a(super.getClassLoader(), this.d);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return a.a(super.getResources(), this.d);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return a.a(this.f4008a.getSystemService(str), str, this);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme;
        try {
            theme = super.getTheme();
        } catch (Exception e) {
            e.printStackTrace();
            theme = null;
        }
        Resources.Theme theme2 = this.f4009b;
        if (theme2 == null || theme2 == theme) {
            this.f4009b = a.a(theme, theme2, this.c, this.d);
        }
        return this.f4009b;
    }

    @Override // android.content.Context
    public final void registerComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.f4008a.registerComponentCallbacks(componentCallbacks);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        this.c = i;
        super.setTheme(i);
    }

    @Override // android.content.Context
    public final void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.f4008a.unregisterComponentCallbacks(componentCallbacks);
    }
}
