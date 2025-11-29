package com.kwai.sodler.lib.kwai.b;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import com.kwad.sdk.utils.q;

/* loaded from: classes6.dex */
public final class e extends ContextWrapper implements b {

    /* renamed from: a */
    private final Context f4012a;

    /* renamed from: b */
    private Resources.Theme f4013b;
    private int c;
    private String d;

    public e(Context context, String str) {
        super(context);
        this.c = -1;
        this.f4012a = context;
        this.d = str;
        this.c = ((Integer) q.a((Object) context, "getThemeResId", new Object[0])).intValue();
    }

    @Override // com.kwai.sodler.lib.kwai.b.b
    public final Context a() {
        return this.f4012a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return a.a(super.getApplicationContext(), this.d);
    }

    @Override // android.content.ContextWrapper
    public final Context getBaseContext() {
        return this.f4012a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        return a.a(super.getClassLoader(), this.d);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return a.a(super.getResources(), this.d);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return a.a(super.getSystemService(str), str, this);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme;
        try {
            theme = super.getTheme();
        } catch (Exception e) {
            e.printStackTrace();
            theme = null;
        }
        Resources.Theme theme2 = this.f4013b;
        if (theme2 == null || theme2 == theme) {
            this.f4013b = a.a(theme, theme2, this.c, this.d);
        }
        return this.f4013b;
    }

    @Override // android.content.Context
    public final void registerComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.f4012a.registerComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        this.c = i;
        super.setTheme(i);
    }

    @Override // android.content.Context
    public final void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.f4012a.unregisterComponentCallbacks(componentCallbacks);
    }
}
