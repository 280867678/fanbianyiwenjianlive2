package com.kwad.components.core;

import android.content.Context;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.config.item.i;
import com.kwad.sdk.core.config.item.l;
import com.kwad.sdk.core.download.a;
import com.kwad.sdk.core.network.j;
import com.kwad.sdk.core.network.k;
import com.kwad.sdk.core.report.r;
import com.kwad.sdk.core.response.a.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.kwai.f;
import com.kwad.sdk.service.kwai.h;
import com.kwai.sodler.lib.a.g;
import com.kwai.sodler.lib.ext.PluginError;
import com.kwai.sodler.lib.ext.c;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a implements com.kwad.sdk.core.download.d {
        private a() {
        }

        /* synthetic */ a(byte b2) {
            this();
        }

        @Override // com.kwad.sdk.core.download.d
        public final void a(int i, AdTemplate adTemplate) {
            if (i != 1) {
                return;
            }
            com.kwad.sdk.core.report.a.d(adTemplate, (JSONObject) null);
        }
    }

    /* renamed from: com.kwad.components.core.b$b  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0277b implements com.kwad.sdk.service.kwai.b {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class c implements com.kwad.sdk.service.kwai.d {
        private c() {
        }

        /* synthetic */ c(byte b2) {
            this();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final Context a() {
            return KsAdSDKImpl.get().getContext();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final boolean a(AdTemplate adTemplate) {
            com.kwad.components.kwai.kwai.a aVar = (com.kwad.components.kwai.kwai.a) com.kwad.sdk.components.c.a(com.kwad.components.kwai.kwai.a.class);
            return aVar != null && aVar.c();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final String b() {
            return KsAdSDKImpl.get().getAppId();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final String c() {
            return KsAdSDKImpl.get().getAppName();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final boolean d() {
            return KsAdSDKImpl.get().getIsExternal();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final String e() {
            return KsAdSDKImpl.get().getApiVersion();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final int f() {
            return KsAdSDKImpl.get().getApiVersionCode();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final boolean g() {
            return KsAdSDKImpl.get().isPersonalRecommend();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final boolean h() {
            return KsAdSDKImpl.get().isProgrammaticRecommend();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final String i() {
            return KsAdSDKImpl.get().getSDKVersion();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final boolean j() {
            return KsAdSDKImpl.get().isDebugLogEnable();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final SdkConfig k() {
            return KsAdSDKImpl.get().getSdkConfig();
        }

        @Override // com.kwad.sdk.service.kwai.d
        public final e l() {
            com.kwad.components.kwai.kwai.a aVar = (com.kwad.components.kwai.kwai.a) com.kwad.sdk.components.c.a(com.kwad.components.kwai.kwai.a.class);
            if (aVar != null) {
                return aVar.d();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class d implements f {
        private d() {
        }

        /* synthetic */ d(byte b2) {
            this();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final int a(Context context) {
            return com.kwad.sdk.core.config.item.c.a(context);
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean a() {
            return com.kwad.sdk.core.config.d.t();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean a(long j) {
            return com.kwad.sdk.core.config.d.a(j);
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean a(String str) {
            return com.kwad.sdk.core.config.a.a(str);
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean b() {
            return com.kwad.sdk.core.config.d.u();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean c() {
            return com.kwad.sdk.core.config.d.v();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean d() {
            return com.kwad.sdk.core.config.d.s();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final String e() {
            return com.kwad.sdk.core.config.d.y();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final String f() {
            return com.kwad.sdk.core.config.d.z();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final List<String> g() {
            return com.kwad.sdk.core.config.d.c();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final String h() {
            return com.kwad.sdk.core.config.d.L();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean i() {
            return com.kwad.sdk.core.config.d.M();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean j() {
            return com.kwad.sdk.core.config.d.Q();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean k() {
            return com.kwad.sdk.core.config.d.x();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final String l() {
            return KsAdSDKImpl.get().getAppId();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean m() {
            return com.kwad.sdk.core.config.d.N();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final float n() {
            return com.kwad.sdk.core.config.d.O();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final float o() {
            return com.kwad.sdk.core.config.d.P();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean p() {
            return com.kwad.sdk.core.config.d.ag();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final boolean q() {
            return com.kwad.sdk.core.config.d.ah();
        }

        @Override // com.kwad.sdk.service.kwai.f
        public final int r() {
            return com.kwad.sdk.core.config.d.b();
        }
    }

    public static AdHttpProxy a() {
        if (com.kwad.components.core.a.c.booleanValue()) {
            return g();
        }
        try {
            return com.kwad.sdk.core.network.kwai.b.a() != null ? new com.kwad.sdk.core.network.b.b() : new com.kwad.sdk.core.network.b.a();
        } catch (Throwable unused) {
            return new com.kwad.sdk.core.network.b.a();
        }
    }

    public static void a(Context context) {
        c.a aVar = new c.a();
        aVar.a("sodler");
        aVar.a(((i) com.kwad.sdk.core.config.d.a(context, com.kwad.sdk.core.config.c.aB)).b().intValue());
        aVar.a(false);
        aVar.b(((com.kwad.sdk.core.config.item.d) com.kwad.sdk.core.config.d.a(context, com.kwad.sdk.core.config.c.aA)).b().booleanValue());
        com.kwai.sodler.kwai.a.a(context, aVar.a());
        com.kwai.sodler.kwai.a.a(new g.a() { // from class: com.kwad.components.core.b.1
            @Override // com.kwai.sodler.lib.a.g.a
            public final void a(com.kwai.sodler.lib.a.f fVar, File file) {
                try {
                    com.kwad.sdk.core.download.a.a(fVar.p(), file, (a.b) null, -1, true);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.b.a("Sodler", "download failed url: " + fVar.p(), th);
                    if (th instanceof Exception) {
                        com.kwad.sdk.core.network.idc.a.a().a(fVar.p(), th);
                    }
                    throw new PluginError.UpdateError(th.getMessage(), -4);
                }
            }
        });
    }

    public static void b() {
        ServiceProvider.a(com.kwad.sdk.service.kwai.e.class, new com.kwad.sdk.service.kwai.e() { // from class: com.kwad.components.core.b.2
            @Override // com.kwad.sdk.service.kwai.e
            public final Class<?> a(Class<?> cls) {
                return KsAdSDKImpl.getProxyRealClass(cls);
            }

            @Override // com.kwad.sdk.service.kwai.e
            public final Object a() {
                return KsAdSDKImpl.get().getProxyForHttp();
            }
        });
    }

    public static void c() {
        ServiceProvider.a(com.kwad.sdk.service.kwai.d.class, new c((byte) 0));
        ServiceProvider.a(f.class, new d((byte) 0));
    }

    public static void d() {
        ServiceProvider.a(com.kwad.sdk.service.kwai.a.class, new com.kwad.sdk.service.kwai.a() { // from class: com.kwad.components.core.b.3
            @Override // com.kwad.sdk.service.kwai.a
            public final File a(String str) {
                return com.kwad.sdk.core.diskcache.a.a.a().b(str);
            }

            @Override // com.kwad.sdk.service.kwai.a
            public final void a(boolean z, String str, String str2, String str3) {
                com.kwad.sdk.core.diskcache.a.a.a().a(str);
            }
        });
    }

    public static void e() {
        ServiceProvider.a(com.kwad.sdk.service.kwai.b.class, new C0277b());
    }

    public static void f() {
        ServiceProvider.a(h.class, new h() { // from class: com.kwad.components.core.b.4
            @Override // com.kwad.sdk.service.kwai.h
            public final InputStream a(InputStream inputStream) {
                com.kwad.components.core.k.b.a();
                return com.kwad.components.core.k.b.a(inputStream);
            }

            @Override // com.kwad.sdk.service.kwai.h
            public final boolean a() {
                com.kwad.components.core.k.b.a();
                return com.kwad.components.core.k.b.b();
            }

            @Override // com.kwad.sdk.service.kwai.h
            public final int b() {
                com.kwad.components.core.k.b.a();
                return com.kwad.components.core.k.b.c();
            }

            @Override // com.kwad.sdk.service.kwai.h
            public final int c() {
                return com.kwad.components.core.k.b.a().d();
            }
        });
        ServiceProvider.a(k.class, new k() { // from class: com.kwad.components.core.b.5
            @Override // com.kwad.sdk.core.network.k
            public final com.kwad.sdk.core.b a() {
                return com.kwad.components.core.j.kwai.c.a();
            }

            @Override // com.kwad.sdk.core.network.k
            public final void a(com.kwad.sdk.core.network.i iVar) {
                com.kwad.sdk.core.report.k.a(iVar);
            }

            @Override // com.kwad.sdk.core.network.k
            public final void a(j jVar) {
                com.kwad.sdk.core.report.k.a(jVar);
            }
        });
        h();
    }

    private static AdHttpProxy g() {
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        return new Random().nextInt(2) == 0 ? new com.kwad.sdk.core.network.b.b() : new com.kwad.sdk.core.network.b.a();
    }

    private static void h() {
        ServiceProvider.a(r.class, new r() { // from class: com.kwad.components.core.b.6
            @Override // com.kwad.sdk.core.report.r
            public final int a() {
                return com.kwad.sdk.core.config.d.f();
            }

            @Override // com.kwad.sdk.core.report.r
            public final boolean a(long j) {
                l lVar = com.kwad.sdk.core.config.c.K;
                return l.a(j);
            }

            @Override // com.kwad.sdk.core.report.r
            public final int b() {
                com.kwad.components.kwai.kwai.a aVar = (com.kwad.components.kwai.kwai.a) com.kwad.sdk.components.c.a(com.kwad.components.kwai.kwai.a.class);
                if (aVar != null) {
                    return aVar.a();
                }
                return 0;
            }
        });
        ServiceProvider.a(com.kwad.sdk.core.download.d.class, new a((byte) 0));
        ServiceProvider.a(com.kwad.sdk.core.video.kwai.f.class, new com.kwad.sdk.core.video.kwai.f() { // from class: com.kwad.components.core.b.7
            @Override // com.kwad.sdk.core.video.kwai.f
            public final boolean a() {
                return com.kwad.sdk.core.config.d.e();
            }

            @Override // com.kwad.sdk.core.video.kwai.f
            public final boolean b() {
                return com.kwad.sdk.core.config.d.p();
            }

            @Override // com.kwad.sdk.core.video.kwai.f
            public final boolean c() {
                return com.kwad.sdk.core.config.d.h();
            }

            @Override // com.kwad.sdk.core.video.kwai.f
            public final boolean d() {
                return ((com.kwad.components.kwai.kwai.a) com.kwad.sdk.components.c.a(com.kwad.components.kwai.kwai.a.class)).b();
            }
        });
    }
}
