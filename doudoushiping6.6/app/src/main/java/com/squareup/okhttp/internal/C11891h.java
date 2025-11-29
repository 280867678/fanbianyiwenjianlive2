package com.squareup.okhttp.internal;

import com.squareup.okhttp.C11962w;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: com.squareup.okhttp.internal.h */
/* loaded from: classes5.dex */
public final class C11891h {

    /* renamed from: a */
    private final Set<C11962w> f40398a = new LinkedHashSet();

    /* renamed from: a */
    public synchronized void m32371a(C11962w wVar) {
        this.f40398a.add(wVar);
    }

    /* renamed from: b */
    public synchronized void m32370b(C11962w wVar) {
        this.f40398a.remove(wVar);
    }

    /* renamed from: c */
    public synchronized boolean m32369c(C11962w wVar) {
        return this.f40398a.contains(wVar);
    }

    /* renamed from: a */
    public synchronized int m32372a() {
        return this.f40398a.size();
    }
}
