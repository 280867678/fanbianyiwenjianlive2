package com.kwai.sodler.lib;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.o;
import com.kwai.sodler.lib.ext.PluginError;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class d implements com.kwai.sodler.lib.a.d {

    /* renamed from: a  reason: collision with root package name */
    private final Context f3980a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, com.kwai.sodler.lib.a.a> f3981b = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context) {
        this.f3980a = context.getApplicationContext();
        try {
            ClassLoader classLoader = context.getClassLoader();
            if (!(classLoader instanceof BaseDexClassLoader)) {
                return;
            }
            com.kwai.sodler.lib.kwai.kwai.a.a((BaseDexClassLoader) classLoader);
        } catch (Exception e) {
            a.a("Sodler.loader", "DvaPathClassLoader.inject failed", e);
        }
    }

    private com.kwai.sodler.lib.a.a a(com.kwai.sodler.lib.a.f fVar, com.kwai.sodler.lib.a.a aVar) {
        String f = aVar.f();
        File file = new File(f);
        new StringBuilder("Loading plugin, path = ").append(f);
        com.kwai.sodler.lib.a.e b2 = fVar.b();
        if (file.exists()) {
            String i = fVar.i();
            String a2 = fVar.a();
            com.kwai.sodler.lib.a.a a3 = a(i);
            if (a3 != null) {
                new StringBuilder("The current plugin has been loaded, id = ").append(a2);
                return a3;
            }
            aVar.b(i);
            aVar.a(a2);
            if (b2.f().c(i, a2)) {
                String b3 = b2.f().b(i, a2);
                if (o.b(b3)) {
                    aVar.c(b3);
                    aVar.b(this.f3980a, b3);
                    a(i, aVar);
                    return aVar;
                }
            }
            String a4 = b2.f().a(aVar);
            aVar.c(a4);
            new StringBuilder("installed .").append(a4);
            aVar.b(this.f3980a, a4);
            a(i, aVar);
            if (f.endsWith(b2.c().f())) {
                o.d(f);
            }
            return aVar;
        }
        throw new PluginError.LoadError("Apk file not exist.", 3001);
    }

    private void a(com.kwai.sodler.lib.a.f fVar, PluginError pluginError) {
        new StringBuilder("onError state = ").append(fVar.c());
        fVar.a(-5);
        fVar.a(pluginError);
        d(fVar);
    }

    private synchronized void a(String str, com.kwai.sodler.lib.a.a aVar) {
        if (aVar != null) {
            if (aVar.d()) {
                this.f3981b.put(str, aVar);
            }
        }
    }

    private static void b(com.kwai.sodler.lib.a.f fVar) {
        new StringBuilder("onPreLoad state = ").append(fVar.c());
        fVar.b().h();
    }

    private static void c(com.kwai.sodler.lib.a.f fVar) {
        new StringBuilder("onCanceled state = ").append(fVar.c());
        fVar.a(-7);
        fVar.b().h().a(fVar);
    }

    private static void d(com.kwai.sodler.lib.a.f fVar) {
        PluginError loadError;
        new StringBuilder("onPostLoad state = ").append(fVar.c());
        if (fVar.c() == 0) {
            com.kwai.sodler.lib.a.a m = fVar.m();
            if (m != null) {
                fVar.b().h().a(fVar, m);
                return;
            }
            fVar.a(-1);
        }
        if (fVar.g() != null) {
            loadError = fVar.g() instanceof PluginError ? (PluginError) fVar.g() : new PluginError.LoadError(fVar.g(), 4011);
        } else {
            loadError = new PluginError.LoadError("Can not get plugin instance " + fVar.c(), 4011);
        }
        fVar.b().h().a(fVar, loadError);
    }

    @Override // com.kwai.sodler.lib.a.d
    public final synchronized com.kwai.sodler.lib.a.a a(String str) {
        com.kwai.sodler.lib.a.a aVar = this.f3981b.get(str);
        if (aVar != null) {
            if (!aVar.d()) {
                return null;
            }
        }
        return aVar;
    }

    @Override // com.kwai.sodler.lib.a.d
    public final com.kwai.sodler.lib.a.f a(com.kwai.sodler.lib.a.f fVar) {
        new StringBuilder("Loading plugin, id = ").append(fVar.i());
        fVar.b("Load");
        b(fVar);
        if (fVar.f()) {
            c(fVar);
            return fVar;
        }
        fVar.s();
        com.kwai.sodler.lib.a.a aVar = this.f3981b.get(fVar.i());
        if (aVar != null && aVar.d()) {
            fVar.a((com.kwai.sodler.lib.a.f) aVar);
            new StringBuilder("Load plugin success, path = ").append(aVar.f());
            fVar.a(0);
            d(fVar);
            return fVar;
        }
        List<com.kwai.sodler.lib.c.a> q = fVar.q();
        com.kwai.sodler.lib.c.b a2 = f.a(fVar);
        if (a2 == null) {
            fVar.a(-1);
            d(fVar);
            return fVar;
        }
        com.kwai.sodler.lib.c.a aVar2 = null;
        if (q != null && !q.isEmpty()) {
            for (com.kwai.sodler.lib.c.a aVar3 : q) {
                if (a2.f3979b.equals(aVar3.f3977b)) {
                    aVar2 = aVar3;
                } else {
                    fVar.b().f().a(fVar.i(), aVar3.f3977b);
                }
            }
        }
        if (aVar2 != null) {
            String b2 = fVar.b().f().b(aVar2.f3976a, aVar2.f3977b);
            new StringBuilder("-------本地已存在--------").append(b2);
            fVar.c(b2);
            fVar.d(b2);
            fVar.a(1);
            fVar.a(aVar2.f3977b);
        } else if (!ac.c(this.f3980a) && (a2.g || (a2.h && fVar.k() > 0))) {
            a(fVar, new PluginError.NotWifiDownloadError("It can be downloaded only on WiFi", (int) PluginError.ERROR_UPD_NOT_WIFI_DOWNLOAD));
            return fVar;
        } else {
            fVar.b().e().a(fVar);
        }
        if (fVar.c() != 1) {
            d(fVar);
            return fVar;
        }
        String l = fVar.l();
        new StringBuilder("-------更新成功或者获取到本地成功------------").append(l);
        if (TextUtils.isEmpty(l)) {
            fVar.a(-1);
            d(fVar);
            return fVar;
        }
        com.kwai.sodler.lib.a.a a3 = fVar.g(l).a(a2);
        if (fVar.f()) {
            c(fVar);
            return fVar;
        }
        try {
            fVar.a((com.kwai.sodler.lib.a.f) a(fVar, a3));
            new StringBuilder("Load plugin success, path = ").append(l);
            fVar.a(0);
            d(fVar);
            return fVar;
        } catch (PluginError.InstallError e) {
            e = e;
            a(fVar, e);
            return fVar;
        } catch (PluginError.LoadError e2) {
            e = e2;
            a(fVar, e);
            return fVar;
        } catch (Throwable th) {
            a.a("Sodler.loader", "Load plugin failed, path = " + l, th);
            a(fVar, new PluginError.InstallError("Load or install plugin failed", 4004));
            return fVar;
        }
    }
}
