package com.tomatolive.library.http.interceptor;

import java.io.IOException;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20160x;
import okio.AbstractC20177d;
import okio.C20173c;
import okio.C20183j;
import okio.C20188o;

/* loaded from: classes5.dex */
public class GzipHeaderInterceptor implements AbstractC20158w {
    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19971ab a = aVar.mo7636a();
        if (a.m8566d() == null || a.m8570a("Content-Encoding") != null) {
            return aVar.mo7634a(a);
        }
        return aVar.mo7634a(a.m8564f().m8557a("Content-Encoding", "gzip").m8556a(a.m8569b(), requestBodyWithContentLength(gzip(a.m8566d()))).m8544d());
    }

    private AbstractC19973ac gzip(final AbstractC19973ac acVar) {
        return new AbstractC19973ac() { // from class: com.tomatolive.library.http.interceptor.GzipHeaderInterceptor.1
            @Override // okhttp3.AbstractC19973ac
            public long contentLength() {
                return -1L;
            }

            @Override // okhttp3.AbstractC19973ac
            public C20160x contentType() {
                return acVar.contentType();
            }

            @Override // okhttp3.AbstractC19973ac
            public void writeTo(AbstractC20177d dVar) throws IOException {
                AbstractC20177d a = C20188o.m7402a(new C20183j(dVar));
                acVar.writeTo(a);
                a.close();
            }
        };
    }

    private AbstractC19973ac requestBodyWithContentLength(final AbstractC19973ac acVar) throws IOException {
        final C20173c cVar = new C20173c();
        acVar.writeTo(cVar);
        return new AbstractC19973ac() { // from class: com.tomatolive.library.http.interceptor.GzipHeaderInterceptor.2
            @Override // okhttp3.AbstractC19973ac
            public C20160x contentType() {
                return acVar.contentType();
            }

            @Override // okhttp3.AbstractC19973ac
            public long contentLength() {
                return cVar.m7488a();
            }

            @Override // okhttp3.AbstractC19973ac
            public void writeTo(AbstractC20177d dVar) throws IOException {
                dVar.mo7376g(cVar.m7491E());
            }
        };
    }
}
