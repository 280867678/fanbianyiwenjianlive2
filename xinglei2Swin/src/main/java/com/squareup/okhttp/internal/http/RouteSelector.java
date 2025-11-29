package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.Address;
import com.squareup.okhttp.Connection;
import com.squareup.okhttp.ConnectionPool;
import com.squareup.okhttp.Route;
import com.squareup.okhttp.internal.Dns;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.RouteDatabase;
import com.squareup.okhttp.internal.Util;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.net.ProxySelector;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLProtocolException;

public final class RouteSelector {
    public static final String SSL_V3 = "SSLv3";
    public static final String TLS_V1 = "TLSv1";
    private final Address address;
    private final Dns dns;
    private boolean hasNextProxy;
    private InetSocketAddress lastInetSocketAddress;
    private Proxy lastProxy;
    private int nextSocketAddressIndex;
    private String nextTlsVersion;
    private final ConnectionPool pool;
    private final List<Route> postponedRoutes = new LinkedList();
    private final ProxySelector proxySelector;
    private Iterator<Proxy> proxySelectorProxies;
    private final RouteDatabase routeDatabase;
    private InetAddress[] socketAddresses;
    private int socketPort;
    private final URI uri;
    private Proxy userSpecifiedProxy;

    public RouteSelector(Address address, URI uri, ProxySelector proxySelector, ConnectionPool connectionPool, Dns dns, RouteDatabase routeDatabase) {
        this.address = address;
        this.uri = uri;
        this.proxySelector = proxySelector;
        this.pool = connectionPool;
        this.dns = dns;
        this.routeDatabase = routeDatabase;
        resetNextProxy(uri, address.getProxy());
    }

    public boolean hasNext() {
        if (!(hasNextTlsVersion() || hasNextInetSocketAddress() || hasNextProxy())) {
            if (!hasNextPostponed()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.squareup.okhttp.Connection next(java.lang.String r6) throws java.io.IOException {
        /*
        r5 = this;
    L_0x0000:
        r0 = r5.pool;
        r1 = r5.address;
        r0 = r0.get(r1);
        if (r0 == 0) goto L_0x0024;
    L_0x000a:
        r1 = "GET";
        r1 = r6.equals(r1);
        if (r1 != 0) goto L_0x0023;
    L_0x0012:
        r1 = com.squareup.okhttp.internal.Internal.instance;
        r1 = r1.isReadable(r0);
        if (r1 == 0) goto L_0x001b;
    L_0x001a:
        goto L_0x0023;
    L_0x001b:
        r0 = r0.getSocket();
        r0.close();
        goto L_0x0000;
    L_0x0023:
        return r0;
    L_0x0024:
        r0 = r5.hasNextTlsVersion();
        if (r0 != 0) goto L_0x0062;
    L_0x002a:
        r0 = r5.hasNextInetSocketAddress();
        if (r0 != 0) goto L_0x0059;
    L_0x0030:
        r0 = r5.hasNextProxy();
        if (r0 != 0) goto L_0x004e;
    L_0x0036:
        r6 = r5.hasNextPostponed();
        if (r6 == 0) goto L_0x0048;
    L_0x003c:
        r6 = new com.squareup.okhttp.Connection;
        r0 = r5.pool;
        r1 = r5.nextPostponed();
        r6.<init>(r0, r1);
        return r6;
    L_0x0048:
        r6 = new java.util.NoSuchElementException;
        r6.<init>();
        throw r6;
    L_0x004e:
        r0 = r5.nextProxy();
        r5.lastProxy = r0;
        r0 = r5.lastProxy;
        r5.resetNextInetSocketAddress(r0);
    L_0x0059:
        r0 = r5.nextInetSocketAddress();
        r5.lastInetSocketAddress = r0;
        r5.resetNextTlsVersion();
    L_0x0062:
        r0 = r5.nextTlsVersion();
        r1 = new com.squareup.okhttp.Route;
        r2 = r5.address;
        r3 = r5.lastProxy;
        r4 = r5.lastInetSocketAddress;
        r1.<init>(r2, r3, r4, r0);
        r0 = r5.routeDatabase;
        r0 = r0.shouldPostpone(r1);
        if (r0 == 0) goto L_0x0083;
    L_0x0079:
        r0 = r5.postponedRoutes;
        r0.add(r1);
        r6 = r5.next(r6);
        return r6;
    L_0x0083:
        r6 = new com.squareup.okhttp.Connection;
        r0 = r5.pool;
        r6.<init>(r0, r1);
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.RouteSelector.next(java.lang.String):com.squareup.okhttp.Connection");
    }

    public void connectFailed(Connection connection, IOException iOException) {
        if (Internal.instance.recycleCount(connection) <= 0) {
            connection = connection.getRoute();
            if (connection.getProxy().type() != Type.DIRECT) {
                ProxySelector proxySelector = this.proxySelector;
                if (proxySelector != null) {
                    proxySelector.connectFailed(this.uri, connection.getProxy().address(), iOException);
                }
            }
            this.routeDatabase.failed(connection);
            if ((iOException instanceof SSLHandshakeException) == null && (iOException instanceof SSLProtocolException) == null) {
                while (hasNextTlsVersion() != null) {
                    this.routeDatabase.failed(new Route(this.address, this.lastProxy, this.lastInetSocketAddress, nextTlsVersion()));
                }
            }
        }
    }

    private void resetNextProxy(URI uri, Proxy proxy) {
        this.hasNextProxy = true;
        if (proxy != null) {
            this.userSpecifiedProxy = proxy;
            return;
        }
        uri = this.proxySelector.select(uri);
        if (uri != null) {
            this.proxySelectorProxies = uri.iterator();
        }
    }

    private boolean hasNextProxy() {
        return this.hasNextProxy;
    }

    private Proxy nextProxy() {
        Proxy proxy = this.userSpecifiedProxy;
        if (proxy != null) {
            this.hasNextProxy = false;
            return proxy;
        }
        if (this.proxySelectorProxies != null) {
            while (this.proxySelectorProxies.hasNext()) {
                proxy = (Proxy) this.proxySelectorProxies.next();
                if (proxy.type() != Type.DIRECT) {
                    return proxy;
                }
            }
        }
        this.hasNextProxy = false;
        return Proxy.NO_PROXY;
    }

    private void resetNextInetSocketAddress(Proxy proxy) throws UnknownHostException {
        this.socketAddresses = null;
        if (proxy.type() == Type.DIRECT) {
            proxy = this.uri.getHost();
            this.socketPort = Util.getEffectivePort(this.uri);
        } else {
            proxy = proxy.address();
            if (proxy instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy;
                String hostName = inetSocketAddress.getHostName();
                this.socketPort = inetSocketAddress.getPort();
                proxy = hostName;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Proxy.address() is not an InetSocketAddress: ");
                stringBuilder.append(proxy.getClass());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        this.socketAddresses = this.dns.getAllByName(proxy);
        this.nextSocketAddressIndex = null;
    }

    private boolean hasNextInetSocketAddress() {
        return this.socketAddresses != null;
    }

    private InetSocketAddress nextInetSocketAddress() throws UnknownHostException {
        InetAddress[] inetAddressArr = this.socketAddresses;
        int i = this.nextSocketAddressIndex;
        this.nextSocketAddressIndex = i + 1;
        InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddressArr[i], this.socketPort);
        if (this.nextSocketAddressIndex == this.socketAddresses.length) {
            this.socketAddresses = null;
            this.nextSocketAddressIndex = 0;
        }
        return inetSocketAddress;
    }

    private void resetNextTlsVersion() {
        this.nextTlsVersion = this.address.getSslSocketFactory() != null ? TLS_V1 : SSL_V3;
    }

    private boolean hasNextTlsVersion() {
        return this.nextTlsVersion != null;
    }

    private String nextTlsVersion() {
        String str = this.nextTlsVersion;
        if (str != null) {
            String str2 = TLS_V1;
            boolean equals = str.equals(str2);
            String str3 = SSL_V3;
            if (equals) {
                this.nextTlsVersion = str3;
                return str2;
            } else if (this.nextTlsVersion.equals(str3)) {
                this.nextTlsVersion = null;
                return str3;
            } else {
                throw new AssertionError();
            }
        }
        throw new IllegalStateException("No next TLS version");
    }

    private boolean hasNextPostponed() {
        return this.postponedRoutes.isEmpty() ^ 1;
    }

    private Route nextPostponed() {
        return (Route) this.postponedRoutes.remove(0);
    }
}
