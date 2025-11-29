package org.apache.http.conn.scheme;

import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpHost;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class SchemeRegistry {

    /* renamed from: a */
    public final ConcurrentHashMap<String, Scheme> f42868a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public final Scheme m1818a(HttpHost httpHost) {
        Args.m475a(httpHost, "Host");
        return m1816b(httpHost.m2111f());
    }

    /* renamed from: b */
    public final Scheme m1816b(String str) {
        Scheme a = m1819a(str);
        if (a != null) {
            return a;
        }
        throw new IllegalStateException("Scheme '" + str + "' not registered.");
    }

    /* renamed from: a */
    public final Scheme m1819a(String str) {
        Args.m475a(str, "Scheme name");
        return this.f42868a.get(str);
    }

    /* renamed from: a */
    public final Scheme m1817a(Scheme scheme) {
        Args.m475a(scheme, "Scheme");
        return this.f42868a.put(scheme.m1822b(), scheme);
    }
}
