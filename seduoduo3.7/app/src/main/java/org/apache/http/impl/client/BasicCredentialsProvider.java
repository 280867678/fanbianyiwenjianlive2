package org.apache.http.impl.client;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.Credentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicCredentialsProvider implements CredentialsProvider {

    /* renamed from: a */
    public final ConcurrentHashMap<AuthScope, Credentials> f43236a = new ConcurrentHashMap<>();

    @Override // org.apache.http.client.CredentialsProvider
    /* renamed from: a */
    public void mo1419a(AuthScope authScope, Credentials credentials) {
        Args.m475a(authScope, "Authentication scope");
        this.f43236a.put(authScope, credentials);
    }

    public String toString() {
        return this.f43236a.toString();
    }

    /* renamed from: a */
    public static Credentials m1504a(Map<AuthScope, Credentials> map, AuthScope authScope) {
        Credentials credentials = map.get(authScope);
        if (credentials != null) {
            return credentials;
        }
        int i = -1;
        AuthScope authScope2 = null;
        for (AuthScope authScope3 : map.keySet()) {
            int a = authScope.m2096a(authScope3);
            if (a > i) {
                authScope2 = authScope3;
                i = a;
            }
        }
        return authScope2 != null ? map.get(authScope2) : credentials;
    }

    @Override // org.apache.http.client.CredentialsProvider
    /* renamed from: a */
    public Credentials mo1420a(AuthScope authScope) {
        Args.m475a(authScope, "Authentication scope");
        return m1504a(this.f43236a, authScope);
    }
}
