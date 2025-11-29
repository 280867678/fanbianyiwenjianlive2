package com.kwai.filedownloader.kwai;

import com.kwad.sdk.api.core.TLSConnectionUtils;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.kwai.h;
import com.kwai.filedownloader.e.c;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class c implements com.kwai.filedownloader.kwai.b {

    /* renamed from: a  reason: collision with root package name */
    protected URLConnection f3907a;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private Proxy f3908a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f3909b;
        private Integer c;
    }

    /* loaded from: classes6.dex */
    public static class b implements c.b {

        /* renamed from: a  reason: collision with root package name */
        private final a f3910a;

        public b() {
            this(null);
        }

        private b(a aVar) {
            this.f3910a = null;
        }

        @Override // com.kwai.filedownloader.e.c.b
        public final com.kwai.filedownloader.kwai.b a(String str) {
            return new c(str, this.f3910a);
        }
    }

    public c(String str, a aVar) {
        this(new URL(str), aVar);
    }

    private c(URL url, a aVar) {
        this.f3907a = (aVar == null || aVar.f3908a == null) ? url.openConnection() : url.openConnection(aVar.f3908a);
        try {
            TLSConnectionUtils.wrapHttpURLConnection(this.f3907a);
        } catch (Throwable unused) {
        }
        if (aVar != null) {
            if (aVar.f3909b != null) {
                this.f3907a.setReadTimeout(aVar.f3909b.intValue());
            }
            if (aVar.c == null) {
                return;
            }
            this.f3907a.setConnectTimeout(aVar.c.intValue());
        }
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final InputStream a() {
        return ((h) ServiceProvider.a(h.class)).a(this.f3907a.getInputStream());
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final String a(String str) {
        return this.f3907a.getHeaderField(str);
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final void a(String str, String str2) {
        this.f3907a.addRequestProperty(str, str2);
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final Map<String, List<String>> b() {
        return this.f3907a.getRequestProperties();
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final Map<String, List<String>> c() {
        return this.f3907a.getHeaderFields();
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final void d() {
        this.f3907a.connect();
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final int e() {
        URLConnection uRLConnection = this.f3907a;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final void f() {
    }
}
