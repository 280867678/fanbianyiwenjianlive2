package org.apache.http.impl.conn;

import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;

@Deprecated
/* loaded from: classes3.dex */
public final class SchemeRegistryFactory {
    /* renamed from: a */
    public static SchemeRegistry m977a() {
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.m1817a(new Scheme("http", 80, PlainSocketFactory.m1825a()));
        schemeRegistry.m1817a(new Scheme("https", 443, SSLSocketFactory.getSocketFactory()));
        return schemeRegistry;
    }

    /* renamed from: b */
    public static SchemeRegistry m976b() {
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.m1817a(new Scheme("http", 80, PlainSocketFactory.m1825a()));
        schemeRegistry.m1817a(new Scheme("https", 443, SSLSocketFactory.getSystemSocketFactory()));
        return schemeRegistry;
    }
}
