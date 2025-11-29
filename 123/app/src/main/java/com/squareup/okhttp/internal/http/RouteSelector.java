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
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLProtocolException;

/* loaded from: classes12.dex */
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
        return hasNextTlsVersion() || hasNextInetSocketAddress() || hasNextProxy() || hasNextPostponed();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.squareup.okhttp.Connection next(java.lang.String r6) throws java.io.IOException {
        /*
            r5 = this;
        L_0x0000:
            com.squareup.okhttp.ConnectionPool r0 = r5.pool
            com.squareup.okhttp.Address r1 = r5.address
            com.squareup.okhttp.Connection r0 = r0.get(r1)
            if (r0 == 0) goto L_0x0024
            java.lang.String r1 = "GET"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L_0x0023
            com.squareup.okhttp.internal.Internal r1 = com.squareup.okhttp.internal.Internal.instance
            boolean r1 = r1.isReadable(r0)
            if (r1 == 0) goto L_0x001b
            goto L_0x0023
        L_0x001b:
            java.net.Socket r0 = r0.getSocket()
            r0.close()
            goto L_0x0000
        L_0x0023:
            return r0
        L_0x0024:
            boolean r0 = r5.hasNextTlsVersion()
            if (r0 != 0) goto L_0x0062
            boolean r0 = r5.hasNextInetSocketAddress()
            if (r0 != 0) goto L_0x0059
            boolean r0 = r5.hasNextProxy()
            if (r0 != 0) goto L_0x004e
            boolean r6 = r5.hasNextPostponed()
            if (r6 == 0) goto L_0x0048
            com.squareup.okhttp.Connection r6 = new com.squareup.okhttp.Connection
            com.squareup.okhttp.ConnectionPool r0 = r5.pool
            com.squareup.okhttp.Route r1 = r5.nextPostponed()
            r6.<init>(r0, r1)
            return r6
        L_0x0048:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            r6.<init>()
            throw r6
        L_0x004e:
            java.net.Proxy r0 = r5.nextProxy()
            r5.lastProxy = r0
            java.net.Proxy r0 = r5.lastProxy
            r5.resetNextInetSocketAddress(r0)
        L_0x0059:
            java.net.InetSocketAddress r0 = r5.nextInetSocketAddress()
            r5.lastInetSocketAddress = r0
            r5.resetNextTlsVersion()
        L_0x0062:
            java.lang.String r0 = r5.nextTlsVersion()
            com.squareup.okhttp.Route r1 = new com.squareup.okhttp.Route
            com.squareup.okhttp.Address r2 = r5.address
            java.net.Proxy r3 = r5.lastProxy
            java.net.InetSocketAddress r4 = r5.lastInetSocketAddress
            r1.<init>(r2, r3, r4, r0)
            com.squareup.okhttp.internal.RouteDatabase r0 = r5.routeDatabase
            boolean r0 = r0.shouldPostpone(r1)
            if (r0 == 0) goto L_0x0083
            java.util.List<com.squareup.okhttp.Route> r0 = r5.postponedRoutes
            r0.add(r1)
            com.squareup.okhttp.Connection r6 = r5.next(r6)
            return r6
        L_0x0083:
            com.squareup.okhttp.Connection r6 = new com.squareup.okhttp.Connection
            com.squareup.okhttp.ConnectionPool r0 = r5.pool
            r6.<init>(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.RouteSelector.next(java.lang.String):com.squareup.okhttp.Connection");
    }

    public void connectFailed(Connection connection, IOException iOException) {
        ProxySelector proxySelector;
        if (Internal.instance.recycleCount(connection) <= 0) {
            Route route = connection.getRoute();
            if (!(route.getProxy().type() == Proxy.Type.DIRECT || (proxySelector = this.proxySelector) == null)) {
                proxySelector.connectFailed(this.uri, route.getProxy().address(), iOException);
            }
            this.routeDatabase.failed(route);
            if (!(iOException instanceof SSLHandshakeException) && !(iOException instanceof SSLProtocolException)) {
                while (hasNextTlsVersion()) {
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
        List<Proxy> select = this.proxySelector.select(uri);
        if (select != null) {
            this.proxySelectorProxies = select.iterator();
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
                Proxy next = this.proxySelectorProxies.next();
                if (next.type() != Proxy.Type.DIRECT) {
                    return next;
                }
            }
        }
        this.hasNextProxy = false;
        return Proxy.NO_PROXY;
    }

    private void resetNextInetSocketAddress(Proxy proxy) throws UnknownHostException {
        String str;
        this.socketAddresses = null;
        if (proxy.type() == Proxy.Type.DIRECT) {
            str = this.uri.getHost();
            this.socketPort = Util.getEffectivePort(this.uri);
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                String hostName = inetSocketAddress.getHostName();
                this.socketPort = inetSocketAddress.getPort();
                str = hostName;
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        this.socketAddresses = this.dns.getAllByName(str);
        this.nextSocketAddressIndex = 0;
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
        if (str == null) {
            throw new IllegalStateException("No next TLS version");
        } else if (str.equals(TLS_V1)) {
            this.nextTlsVersion = SSL_V3;
            return TLS_V1;
        } else if (this.nextTlsVersion.equals(SSL_V3)) {
            this.nextTlsVersion = null;
            return SSL_V3;
        } else {
            throw new AssertionError();
        }
    }

    private boolean hasNextPostponed() {
        return !this.postponedRoutes.isEmpty();
    }

    private Route nextPostponed() {
        return this.postponedRoutes.remove(0);
    }
}
