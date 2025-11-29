package com.squareup.okhttp.internal.p332b;

import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import com.squareup.okhttp.internal.AbstractC11884e;
import com.squareup.okhttp.internal.p331a.C11835b;
import java.io.IOException;
import java.net.CacheRequest;
import java.net.CacheResponse;
import java.net.ResponseCache;

/* renamed from: com.squareup.okhttp.internal.b.a */
/* loaded from: classes5.dex */
public final class C11869a implements AbstractC11884e {

    /* renamed from: a */
    private final ResponseCache f40345a;

    @Override // com.squareup.okhttp.internal.AbstractC11884e
    /* renamed from: a */
    public void mo32392a() {
    }

    @Override // com.squareup.okhttp.internal.AbstractC11884e
    /* renamed from: a */
    public void mo32391a(C11835b bVar) {
    }

    @Override // com.squareup.okhttp.internal.AbstractC11884e
    /* renamed from: a */
    public void mo32388a(C11958u uVar, C11958u uVar2) throws IOException {
    }

    @Override // com.squareup.okhttp.internal.AbstractC11884e
    /* renamed from: b */
    public void mo32387b(C11952s sVar) throws IOException {
    }

    public C11869a(ResponseCache responseCache) {
        this.f40345a = responseCache;
    }

    /* renamed from: b */
    public ResponseCache m32464b() {
        return this.f40345a;
    }

    @Override // com.squareup.okhttp.internal.AbstractC11884e
    /* renamed from: a */
    public C11958u mo32390a(C11952s sVar) throws IOException {
        CacheResponse c = m32458c(sVar);
        if (c == null) {
            return null;
        }
        return C11873e.m32428a(sVar, c);
    }

    @Override // com.squareup.okhttp.internal.AbstractC11884e
    /* renamed from: a */
    public CacheRequest mo32389a(C11958u uVar) throws IOException {
        return this.f40345a.put(uVar.m31943a().m31985b(), C11873e.m32419b(uVar));
    }

    /* renamed from: c */
    private CacheResponse m32458c(C11952s sVar) throws IOException {
        return this.f40345a.get(sVar.m31985b(), sVar.m31980d(), C11873e.m32429a(sVar));
    }
}
