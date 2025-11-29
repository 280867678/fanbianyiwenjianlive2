package com.kwad.sdk.core.webview.a;

import android.content.Context;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.components.c;
import com.kwad.sdk.components.f;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.kwai.d;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.ao;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.av;
import com.kwad.sdk.utils.j;

/* loaded from: classes6.dex */
public final class a implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: com.kwad.sdk.core.webview.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static final class C0320a extends com.kwad.sdk.core.response.kwai.a {
        public String A;
        public String B;
        public int C;
        public int D;

        /* renamed from: a  reason: collision with root package name */
        public String f3517a;

        /* renamed from: b  reason: collision with root package name */
        public int f3518b;
        public String c;
        public String d;
        public int e;
        public int f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        public String n;
        public String o;
        public String p;
        public int q;
        public String r;
        public int s;
        public String t;
        public String u;
        public String v;
        public int w;
        public int x;
        public String y;
        public String z;

        public static C0320a a() {
            C0320a c0320a = new C0320a();
            c0320a.f3517a = BuildConfig.VERSION_NAME;
            c0320a.f3518b = BuildConfig.VERSION_CODE;
            c0320a.c = "4.0.0";
            c0320a.d = ((d) ServiceProvider.a(d.class)).e();
            c0320a.e = ((d) ServiceProvider.a(d.class)).f();
            c0320a.f = 1;
            Context a2 = ((d) ServiceProvider.a(d.class)).a();
            c0320a.g = j.a(a2);
            c0320a.h = ((d) ServiceProvider.a(d.class)).c();
            c0320a.i = ((d) ServiceProvider.a(d.class)).b();
            c0320a.j = "";
            c0320a.k = as.f();
            f fVar = (f) c.a(f.class);
            if (fVar != null) {
                c0320a.l = fVar.a();
            }
            c0320a.m = String.valueOf(ac.f(a2));
            c0320a.n = av.n();
            c0320a.o = av.e();
            c0320a.p = av.g();
            c0320a.q = 1;
            c0320a.r = av.q();
            c0320a.s = av.r();
            c0320a.t = av.s();
            c0320a.u = av.d();
            c0320a.v = ao.e();
            c0320a.w = av.k(a2);
            c0320a.x = av.l(a2);
            c0320a.y = ao.b(a2);
            c0320a.z = ao.a();
            c0320a.A = ao.c(a2);
            c0320a.B = ao.d(a2);
            c0320a.C = com.kwad.sdk.b.kwai.a.a(a2);
            c0320a.D = com.kwad.sdk.b.kwai.a.a(a2, 50.0f);
            return c0320a;
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "getDeviceInfo";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        cVar.a(C0320a.a());
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
