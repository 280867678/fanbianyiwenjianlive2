package com.kwad.components.core.webview.jshandler;

import android.content.Context;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.av;

/* loaded from: classes6.dex */
public final class k implements com.kwad.sdk.core.webview.kwai.a {

    /* loaded from: classes6.dex */
    public static final class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public String f2899a;

        /* renamed from: b  reason: collision with root package name */
        public int f2900b;
        public String c;
        public int d;
        public int e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public int m;
        public String n;
        public int o;
        public String p;
        public String q;
        public int r;
        public int s;
        public int t;
        public int u;

        public static a a() {
            a aVar = new a();
            aVar.f2899a = BuildConfig.VERSION_NAME;
            aVar.f2900b = BuildConfig.VERSION_CODE;
            aVar.c = ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).e();
            aVar.d = ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).f();
            aVar.e = 1;
            Context a2 = ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a();
            aVar.f = com.kwad.sdk.utils.j.a(a2);
            aVar.g = ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).c();
            aVar.h = ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).b();
            aVar.i = String.valueOf(com.kwad.sdk.utils.ac.f(a2));
            aVar.j = av.n();
            aVar.k = av.e();
            aVar.l = av.g();
            aVar.m = 1;
            aVar.n = av.q();
            aVar.o = av.r();
            aVar.p = av.s();
            aVar.q = av.d();
            aVar.r = av.k(a2);
            aVar.s = av.l(a2);
            aVar.t = com.kwad.sdk.b.kwai.a.a(a2);
            aVar.u = com.kwad.sdk.b.kwai.a.a(a2, 50.0f);
            return aVar;
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "getKsPlayableDeviceInfo";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        cVar.a(a.a());
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
