package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import java.io.IOException;
import java.net.CacheRequest;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;

/* renamed from: com.squareup.okhttp.internal.a.h */
/* loaded from: classes5.dex */
public final class C11852h implements AbstractC11861o {

    /* renamed from: b */
    private final C11849f f40256b;

    /* renamed from: c */
    private final C11839d f40257c;

    public C11852h(C11849f fVar, C11839d dVar) {
        this.f40256b = fVar;
        this.f40257c = dVar;
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public AbstractC20203v mo32510a(C11952s sVar) throws IOException {
        long a = C11853i.m32551a(sVar);
        if (this.f40256b.f40236d) {
            if (a > 2147483647L) {
                throw new IllegalStateException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2 GiB.");
            } else if (a == -1) {
                return new C11856k();
            } else {
                mo32507b(sVar);
                return new C11856k((int) a);
            }
        } else if (C20551j.f63427b.equalsIgnoreCase(sVar.m31986a(C20552k.f63617g))) {
            mo32507b(sVar);
            return this.f40257c.m32601h();
        } else if (a != -1) {
            mo32507b(sVar);
            return this.f40257c.m32624a(a);
        } else {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public void mo32513a() throws IOException {
        this.f40257c.m32608d();
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public void mo32511a(C11856k kVar) throws IOException {
        this.f40257c.m32621a(kVar);
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: b */
    public void mo32507b(C11952s sVar) throws IOException {
        this.f40256b.m32578b();
        this.f40257c.m32619a(sVar.m31978e(), C11855j.m32538a(sVar, this.f40256b.m32566k().m32676d().m31880b().type(), this.f40256b.m32566k().m32667m()));
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: b */
    public C11958u.C11960a mo32508b() throws IOException {
        return this.f40257c.m32602g();
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: c */
    public void mo32506c() throws IOException {
        if (mo32505d()) {
            this.f40257c.m32626a();
        } else {
            this.f40257c.m32613b();
        }
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: d */
    public boolean mo32505d() {
        return !"close".equalsIgnoreCase(this.f40256b.m32570g().m31986a("Connection")) && !"close".equalsIgnoreCase(this.f40256b.m32569h().m31937b("Connection")) && !this.f40257c.m32610c();
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: e */
    public void mo32504e() throws IOException {
        this.f40257c.m32600i();
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public AbstractC20204w mo32509a(CacheRequest cacheRequest) throws IOException {
        if (!this.f40256b.m32561p()) {
            return this.f40257c.m32616a(cacheRequest, 0L);
        }
        if (C20551j.f63427b.equalsIgnoreCase(this.f40256b.m32569h().m31937b(C20552k.f63617g))) {
            return this.f40257c.m32615a(cacheRequest, this.f40256b);
        }
        long a = C11853i.m32550a(this.f40256b.m32569h());
        if (a != -1) {
            return this.f40257c.m32616a(cacheRequest, a);
        }
        return this.f40257c.m32617a(cacheRequest);
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public void mo32512a(C11849f fVar) throws IOException {
        this.f40257c.m32618a(fVar);
    }
}
