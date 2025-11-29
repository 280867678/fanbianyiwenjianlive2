package org.apache.http.client.utils;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Stack;
import org.apache.http.HttpHost;
import org.apache.http.conn.routing.RouteInfo;
import org.apache.http.util.Args;
import org.apache.http.util.TextUtils;

/* loaded from: classes3.dex */
public class URIUtils {

    /* renamed from: a */
    public static final EnumSet<UriFlag> f42766a = EnumSet.noneOf(UriFlag.class);

    /* renamed from: b */
    public static final EnumSet<UriFlag> f42767b = EnumSet.of(UriFlag.DROP_FRAGMENT);

    /* renamed from: c */
    public static final EnumSet<UriFlag> f42768c = EnumSet.of(UriFlag.NORMALIZE);

    /* renamed from: d */
    public static final EnumSet<UriFlag> f42769d = EnumSet.of(UriFlag.DROP_FRAGMENT, UriFlag.NORMALIZE);

    /* loaded from: classes3.dex */
    public enum UriFlag {
        DROP_FRAGMENT,
        NORMALIZE
    }

    /* renamed from: a */
    public static URI m1918a(URI uri, HttpHost httpHost, EnumSet<UriFlag> enumSet) throws URISyntaxException {
        Args.m475a(uri, "URI");
        Args.m475a(enumSet, "URI flags");
        if (uri.isOpaque()) {
            return uri;
        }
        URIBuilder uRIBuilder = new URIBuilder(uri);
        if (httpHost != null) {
            uRIBuilder.m1927f(httpHost.m2111f());
            uRIBuilder.m1932d(httpHost.m2113d());
            uRIBuilder.m1948a(httpHost.m2112e());
        } else {
            uRIBuilder.m1927f(null);
            uRIBuilder.m1932d((String) null);
            uRIBuilder.m1948a(-1);
        }
        if (enumSet.contains(UriFlag.DROP_FRAGMENT)) {
            uRIBuilder.m1935c((String) null);
        }
        if (enumSet.contains(UriFlag.NORMALIZE)) {
            List<String> e = uRIBuilder.m1930e();
            ArrayList arrayList = new ArrayList(e);
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().isEmpty() && it.hasNext()) {
                    it.remove();
                }
            }
            if (arrayList.size() != e.size()) {
                uRIBuilder.m1931d(arrayList);
            }
        }
        if (uRIBuilder.m1922j()) {
            uRIBuilder.m1941a("");
        }
        return uRIBuilder.m1949a();
    }

    /* renamed from: b */
    public static URI m1916b(URI uri) throws URISyntaxException {
        if (uri.isOpaque() || uri.getAuthority() == null) {
            return uri;
        }
        URIBuilder uRIBuilder = new URIBuilder(uri);
        List<String> e = uRIBuilder.m1930e();
        Stack stack = new Stack();
        for (String str : e) {
            if (!".".equals(str)) {
                if (!"..".equals(str)) {
                    stack.push(str);
                } else if (!stack.isEmpty()) {
                    stack.pop();
                }
            }
        }
        if (stack.size() == 0) {
            stack.add("");
        }
        uRIBuilder.m1931d(stack);
        if (uRIBuilder.m1926g() != null) {
            uRIBuilder.m1927f(uRIBuilder.m1926g().toLowerCase(Locale.ROOT));
        }
        if (uRIBuilder.m1936c() != null) {
            uRIBuilder.m1932d(uRIBuilder.m1936c().toLowerCase(Locale.ROOT));
        }
        return uRIBuilder.m1949a();
    }

    /* renamed from: c */
    public static URI m1915c(URI uri) throws URISyntaxException {
        Args.m475a(uri, "URI");
        if (uri.isOpaque()) {
            return uri;
        }
        URIBuilder uRIBuilder = new URIBuilder(uri);
        if (uRIBuilder.m1924h() != null) {
            uRIBuilder.m1925g(null);
        }
        if (uRIBuilder.m1930e().isEmpty()) {
            uRIBuilder.m1941a("");
        }
        if (TextUtils.m425c(uRIBuilder.m1933d())) {
            uRIBuilder.m1929e("/");
        }
        if (uRIBuilder.m1936c() != null) {
            uRIBuilder.m1932d(uRIBuilder.m1936c().toLowerCase(Locale.ROOT));
        }
        uRIBuilder.m1935c((String) null);
        return uRIBuilder.m1949a();
    }

    /* renamed from: a */
    public static URI m1917a(URI uri, RouteInfo routeInfo, boolean z) throws URISyntaxException {
        if (uri == null) {
            return null;
        }
        if (routeInfo.mo1831d() == null || routeInfo.mo1833c()) {
            if (!uri.isAbsolute()) {
                return m1915c(uri);
            }
            return m1918a(uri, (HttpHost) null, z ? f42769d : f42767b);
        } else if (uri.isAbsolute()) {
            return m1915c(uri);
        } else {
            return m1918a(uri, routeInfo.mo1830e(), z ? f42769d : f42767b);
        }
    }

    /* renamed from: a */
    public static URI m1920a(URI uri, String str) {
        return m1919a(uri, URI.create(str));
    }

    /* renamed from: a */
    public static URI m1919a(URI uri, URI uri2) {
        URI uri3;
        Args.m475a(uri, "Base URI");
        Args.m475a(uri2, "Reference URI");
        String aSCIIString = uri2.toASCIIString();
        if (aSCIIString.startsWith("?")) {
            String aSCIIString2 = uri.toASCIIString();
            int indexOf = aSCIIString2.indexOf(63);
            if (indexOf > -1) {
                aSCIIString2 = aSCIIString2.substring(0, indexOf);
            }
            return URI.create(aSCIIString2 + aSCIIString);
        }
        if (aSCIIString.isEmpty()) {
            String aSCIIString3 = uri.resolve(URI.create("#")).toASCIIString();
            uri3 = URI.create(aSCIIString3.substring(0, aSCIIString3.indexOf(35)));
        } else {
            uri3 = uri.resolve(uri2);
        }
        try {
            return m1916b(uri3);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public static HttpHost m1921a(URI uri) {
        int indexOf;
        if (uri == null || !uri.isAbsolute()) {
            return null;
        }
        int port = uri.getPort();
        String host = uri.getHost();
        if (host == null && (host = uri.getAuthority()) != null) {
            int indexOf2 = host.indexOf(64);
            if (indexOf2 >= 0) {
                int i = indexOf2 + 1;
                if (host.length() > i) {
                    host = host.substring(i);
                } else {
                    host = null;
                }
            }
            if (host != null && (indexOf = host.indexOf(58)) >= 0) {
                int i2 = indexOf + 1;
                int i3 = 0;
                for (int i4 = i2; i4 < host.length() && Character.isDigit(host.charAt(i4)); i4++) {
                    i3++;
                }
                if (i3 > 0) {
                    try {
                        port = Integer.parseInt(host.substring(i2, i3 + i2));
                    } catch (NumberFormatException unused) {
                    }
                }
                host = host.substring(0, indexOf);
            }
        }
        String scheme = uri.getScheme();
        if (TextUtils.m426b(host)) {
            return null;
        }
        try {
            return new HttpHost(host, port, scheme);
        } catch (IllegalArgumentException unused2) {
            return null;
        }
    }
}
