package org.apache.http.impl.conn;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.conn.DnsResolver;

/* loaded from: classes3.dex */
public class InMemoryDnsResolver implements DnsResolver {

    /* renamed from: a */
    public final Log f43705a = LogFactory.m2191c(InMemoryDnsResolver.class);

    /* renamed from: b */
    public final Map<String, InetAddress[]> f43706b = new ConcurrentHashMap();

    @Override // org.apache.http.conn.DnsResolver
    public InetAddress[] resolve(String str) throws UnknownHostException {
        InetAddress[] inetAddressArr = this.f43706b.get(str);
        if (this.f43705a.mo2129d()) {
            Log log = this.f43705a;
            log.mo2136b("Resolving " + str + " to " + Arrays.deepToString(inetAddressArr));
        }
        if (inetAddressArr != null) {
            return inetAddressArr;
        }
        throw new UnknownHostException(str + " cannot be resolved");
    }
}
