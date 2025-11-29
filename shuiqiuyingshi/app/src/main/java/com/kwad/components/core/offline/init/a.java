package com.kwad.components.core.offline.init;

import android.content.Context;
import com.kwad.components.core.j.e;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.utils.as;
import com.kwai.sodler.lib.ext.PluginError;
import com.kwai.sodler.lib.ext.b;

/* loaded from: classes6.dex */
public abstract class a {
    public void b(Context context) {
        String a2;
        String str;
        com.kwad.sdk.core.d.b.a(a(), "initReal");
        if (!b()) {
            a2 = a();
            str = "initReal disable";
        } else {
            String a3 = a();
            com.kwad.sdk.core.d.b.a(a3, "initReal disableOfflineComponents: " + com.kwad.components.core.a.f2491b + " , isDevelopEnable: " + com.kwad.components.core.a.c + " , DEBUG: false");
            if (com.kwad.components.core.a.f2491b.booleanValue()) {
                b(context, getClass().getClassLoader());
            } else {
                c(context);
            }
            a2 = a();
            str = "initReal end";
        }
        com.kwad.sdk.core.d.b.a(a2, str);
    }

    public void b(Context context, ClassLoader classLoader) {
        boolean z;
        try {
            z = a(context, classLoader);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.a(th);
            z = false;
        }
        as.a(context, c(), d(), z);
    }

    private void c(final Context context) {
        com.kwai.sodler.lib.c.b g = g();
        String a2 = a();
        com.kwad.sdk.core.d.b.a(a2, "loadComponents pluginInfo: " + g);
        com.kwai.sodler.kwai.a.a(context, g, new b.a() { // from class: com.kwad.components.core.offline.init.a.2
            {
                a.this = this;
            }

            @Override // com.kwai.sodler.lib.ext.b.C0338b, com.kwai.sodler.lib.ext.b
            public void a(com.kwai.sodler.lib.b.a aVar, PluginError pluginError) {
                super.a((AnonymousClass2) aVar, pluginError);
                String a3 = a.this.a();
                com.kwad.sdk.core.d.b.a(a3, "loadComponents failed error: " + pluginError);
            }

            @Override // com.kwai.sodler.lib.ext.b.C0338b, com.kwai.sodler.lib.ext.b
            public void a(com.kwai.sodler.lib.b.a aVar, com.kwai.sodler.lib.kwai.a aVar2) {
                super.a((AnonymousClass2) aVar, (com.kwai.sodler.lib.b.a) aVar2);
                String a3 = a.this.a();
                if (aVar2 == null) {
                    com.kwad.sdk.core.d.b.a(a3, "loadComponents failed plugin null");
                    return;
                }
                com.kwad.sdk.core.d.b.a(a3, "loadComponents success");
                a.this.b(context, aVar2.a());
            }
        });
    }

    private com.kwai.sodler.lib.c.b g() {
        com.kwai.sodler.lib.c.b bVar = new com.kwai.sodler.lib.c.b();
        bVar.f3978a = c();
        bVar.e = true;
        bVar.g = false;
        bVar.c = com.kwad.sdk.core.network.idc.a.a().a(e());
        bVar.f3979b = d();
        bVar.f = f();
        return bVar;
    }

    public final <T extends IOfflineCompo> T a(ClassLoader classLoader, String str) {
        T t;
        String a2 = a();
        com.kwad.sdk.core.d.b.a(a2, "onOfflineComponentsLoaded classLoader:" + classLoader);
        try {
            t = (T) classLoader.loadClass(str).newInstance();
        } catch (Throwable th) {
            String a3 = a();
            com.kwad.sdk.core.d.b.a(a3, "loadClass or instance failed: " + str, th);
            t = null;
        }
        String a4 = a();
        com.kwad.sdk.core.d.b.a(a4, "onOfflineComponentsLoaded components: " + t);
        return t;
    }

    protected abstract String a();

    public final void a(final Context context) {
        final boolean b2 = as.b(context, c(), d());
        String a2 = a();
        com.kwad.sdk.core.d.b.a(a2, "init isSuccessLoaded: " + b2);
        e.a(new e.a() { // from class: com.kwad.components.core.offline.init.a.1
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.j.e.a
            public final void a() {
                if (b2) {
                    com.kwad.sdk.core.d.b.a(a.this.a(), "init onCacheLoaded");
                    a.this.b(context);
                }
            }

            @Override // com.kwad.components.core.j.e.a
            public final void a(SdkConfigData sdkConfigData) {
                if (!b2) {
                    com.kwad.sdk.core.d.b.a(a.this.a(), "init onConfigRefresh");
                    a.this.b(context);
                }
            }
        });
    }

    protected abstract boolean a(Context context, ClassLoader classLoader);

    public boolean b() {
        return true;
    }

    protected abstract String c();

    protected abstract String d();

    protected abstract String e();

    protected abstract String f();
}
