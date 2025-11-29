package com.kwad.sdk.core.network.a;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.kwad.sdk.core.network.i;
import com.kwad.sdk.core.network.j;
import com.kwad.sdk.core.network.k;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.kwai.f;

/* loaded from: classes6.dex */
public final class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f3329a = true;

    /* renamed from: b  reason: collision with root package name */
    private long f3330b = -1;
    private long c = -1;
    private long d = -1;
    private j e = new j();

    private static i a(j jVar) {
        i iVar = new i();
        iVar.d = jVar.d;
        iVar.f3338b = jVar.f3338b;
        iVar.c = jVar.c;
        iVar.e = jVar.e;
        iVar.f3337a = jVar.f3337a;
        iVar.f = jVar.f;
        return iVar;
    }

    private static boolean a(i iVar) {
        if (TextUtils.isEmpty(iVar.f3337a)) {
            return true;
        }
        String lowerCase = iVar.f3337a.toLowerCase();
        return lowerCase.contains("beta") || lowerCase.contains("test") || lowerCase.contains("staging");
    }

    private static void b(i iVar) {
        f fVar = (f) ServiceProvider.a(f.class);
        if (fVar != null) {
            float o = fVar.o();
            if (o != 0.0f && o <= 1.0f) {
                iVar.g = (int) (1.0f / o);
                return;
            }
            com.kwad.sdk.core.d.b.e("NetworkMonitorRecorder", "error rate invalid rate is :" + o);
        }
    }

    private static boolean b(long j) {
        return j != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: c */
    public d a(long j) {
        this.e.w = j;
        f("responseSize:" + j);
        return this;
    }

    private d d(long j) {
        this.e.y = j;
        f("totalCost:" + j);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: e */
    public d a(int i) {
        this.e.c = i;
        f("http_code:" + i);
        return this;
    }

    private d f(int i) {
        this.e.B = i;
        f("hasData:" + i);
        return this;
    }

    private static void f(String str) {
        if (f3329a) {
            com.kwad.sdk.core.d.b.a("NetworkMonitorRecorder", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: g */
    public d c(int i) {
        this.e.C = i;
        f("result:" + i);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: g */
    public d a(String str) {
        this.e.f3337a = str;
        if (!TextUtils.isEmpty(str)) {
            f("url:" + str);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: h */
    public d b(String str) {
        try {
            Uri parse = Uri.parse(str);
            this.e.f3338b = parse.getHost();
            f("host:" + this.e.f3338b);
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.e("NetworkMonitorRecorder", Log.getStackTraceString(e));
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: i */
    public d a() {
        this.e.q = SystemClock.elapsedRealtime();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: i */
    public d c(String str) {
        this.e.d = str;
        f(str);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: j */
    public d b() {
        this.c = SystemClock.elapsedRealtime();
        f("this.responseReceiveTime:" + this.c);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: j */
    public d d(String str) {
        this.e.e = str;
        f("reqType:" + str);
        l(com.kwad.sdk.f.kwai.a.a());
        o();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: k */
    public d c() {
        if (b(this.f3330b) && b(this.c)) {
            this.e.x = this.c - this.f3330b;
            f("info.waiting_response_cost:" + this.e.x);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: k */
    public d e(String str) {
        this.e.A = str;
        f("requestId:" + str);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: l */
    public d d() {
        if (b(this.e.q)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f3330b = elapsedRealtime;
            j jVar = this.e;
            jVar.k = elapsedRealtime - jVar.q;
            if (b(this.e.i)) {
                j jVar2 = this.e;
                jVar2.j = jVar2.k - this.e.i;
            }
            f("info.request_create_cost:" + this.e.k);
            f("info.requestAddParamsCost:" + this.e.j);
        }
        return this;
    }

    private d l(String str) {
        this.e.E = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: m */
    public d f() {
        if (b(this.c)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.d = elapsedRealtime;
            this.e.v = elapsedRealtime - this.c;
            f("info.response_parse_cost:" + this.e.v);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.a.b
    /* renamed from: n */
    public d g() {
        if (b(this.d)) {
            this.e.D = SystemClock.elapsedRealtime() - this.d;
            f("info.response_done_cost:" + this.e.D);
        }
        return this;
    }

    private d o() {
        this.e.G = (int) com.kwad.sdk.f.kwai.a.b();
        this.e.H = (int) com.kwad.sdk.f.kwai.a.c();
        this.e.I = (int) com.kwad.sdk.f.kwai.a.d();
        return this;
    }

    private void p() {
        f fVar = (f) ServiceProvider.a(f.class);
        if (fVar != null) {
            float n = fVar.n();
            if (n != 0.0f && n <= 1.0f) {
                this.e.g = (int) (1.0f / n);
                return;
            }
            com.kwad.sdk.core.d.b.e("NetworkMonitorRecorder", "success rate invalid rate is :" + n);
        }
    }

    private void q() {
        i a2 = a(this.e);
        b(a2);
        k kVar = (k) ServiceProvider.a(k.class);
        if (kVar != null) {
            kVar.a(a2);
        }
        f("reportError" + a2.toString());
    }

    @Override // com.kwad.sdk.core.network.a.b
    public final /* synthetic */ b b(int i) {
        return f(1);
    }

    @Override // com.kwad.sdk.core.network.a.b
    public final b d(int i) {
        this.e.F = i;
        if (i != 0) {
            this.e.f = 1;
        }
        return this;
    }

    @Override // com.kwad.sdk.core.network.a.b
    public final b e() {
        if (b(this.e.q)) {
            this.e.i = SystemClock.elapsedRealtime() - this.e.q;
            f("info.request_prepare_cost:" + this.e.i);
        }
        return this;
    }

    @Override // com.kwad.sdk.core.network.a.b
    public final void h() {
        if (a((i) this.e)) {
            return;
        }
        if (this.e.c != 200) {
            q();
            return;
        }
        long elapsedRealtime = b(this.e.q) ? SystemClock.elapsedRealtime() - this.e.q : -1L;
        d(elapsedRealtime);
        if (elapsedRealtime > 30000 || elapsedRealtime <= -1) {
            return;
        }
        p();
        k kVar = (k) ServiceProvider.a(k.class);
        if (kVar != null) {
            kVar.a(this.e);
        }
        f("report normal" + this.e.toString());
    }
}
