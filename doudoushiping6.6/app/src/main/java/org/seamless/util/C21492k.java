package org.seamless.util;

import com.xiaomi.mipush.sdk.C16737c;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.BitSet;

/* renamed from: org.seamless.util.k */
/* loaded from: classes.dex */
public class C21492k {

    /* renamed from: g */
    static final /* synthetic */ boolean f66621g = !C21492k.class.desiredAssertionStatus();

    /* renamed from: a */
    public static final BitSet f66615a = new BitSet() { // from class: org.seamless.util.URIUtil$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            for (int i = 97; i <= 122; i++) {
                set(i);
            }
            for (int i2 = 65; i2 <= 90; i2++) {
                set(i2);
            }
            for (int i3 = 48; i3 <= 57; i3++) {
                set(i3);
            }
            set(33);
            set(36);
            set(38);
            set(39);
            set(40);
            set(41);
            set(42);
            set(43);
            set(44);
            set(59);
            set(61);
            set(45);
            set(46);
            set(95);
            set(126);
            set(58);
            set(64);
        }
    };

    /* renamed from: b */
    public static final BitSet f66616b = new BitSet() { // from class: org.seamless.util.URIUtil$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            or(C21492k.f66615a);
            clear(59);
        }
    };

    /* renamed from: c */
    public static final BitSet f66617c = new BitSet() { // from class: org.seamless.util.URIUtil$3
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            or(C21492k.f66615a);
            clear(59);
            clear(61);
        }
    };

    /* renamed from: d */
    public static final BitSet f66618d = new BitSet() { // from class: org.seamless.util.URIUtil$4
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            or(C21492k.f66615a);
            clear(59);
        }
    };

    /* renamed from: e */
    public static final BitSet f66619e = new BitSet() { // from class: org.seamless.util.URIUtil$5
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            or(C21492k.f66615a);
            set(47);
            set(63);
            clear(61);
            clear(38);
            clear(43);
        }
    };

    /* renamed from: f */
    public static final BitSet f66620f = new BitSet() { // from class: org.seamless.util.URIUtil$6
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            or(C21492k.f66615a);
            set(47);
            set(63);
        }
    };

    /* renamed from: a */
    public static URI m1218a(URI uri, String str) throws IllegalArgumentException {
        return m1217a(uri, URI.create(str));
    }

    /* renamed from: a */
    public static URI m1217a(URI uri, URI uri2) throws IllegalArgumentException {
        if (uri == null && !uri2.isAbsolute()) {
            throw new IllegalArgumentException("Base URI is null and given URI is not absolute");
        } else if (uri == null && uri2.isAbsolute()) {
            return uri2;
        } else {
            if (f66621g || uri != null) {
                if (uri.getPath().length() == 0) {
                    try {
                        uri = new URI(uri.getScheme(), uri.getAuthority(), "/", uri.getQuery(), uri.getFragment());
                    } catch (Exception e) {
                        throw new IllegalArgumentException(e);
                    }
                }
                return uri.resolve(uri2);
            }
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public static URL m1214a(URL url, String str) throws IllegalArgumentException {
        return m1213a(url, URI.create(str));
    }

    /* renamed from: a */
    public static URL m1213a(URL url, URI uri) throws IllegalArgumentException {
        if (url == null && !uri.isAbsolute()) {
            throw new IllegalArgumentException("Base URL is null and given URI is not absolute");
        } else if (url != null || !uri.isAbsolute()) {
            try {
                if (!f66621g && url == null) {
                    throw new AssertionError();
                }
                return m1217a(url.toURI(), uri).toURL();
            } catch (Exception e) {
                throw new IllegalArgumentException("Base URL is not an URI, or can't create absolute URI (null?), or absolute URI can not be converted to URL", e);
            }
        } else {
            try {
                return uri.toURL();
            } catch (Exception unused) {
                throw new IllegalArgumentException("Base URL was null and given URI can't be converted to URL");
            }
        }
    }

    /* renamed from: b */
    public static URL m1208b(URI uri, URI uri2) throws IllegalArgumentException {
        try {
            return m1217a(uri, uri2).toURL();
        } catch (Exception e) {
            throw new IllegalArgumentException("Absolute URI can not be converted to URL", e);
        }
    }

    /* renamed from: a */
    public static URL m1220a(InetAddress inetAddress, int i, URI uri) throws IllegalArgumentException {
        try {
            if (inetAddress instanceof Inet6Address) {
                return m1213a(new URL("http://[" + inetAddress.getHostAddress() + "]:" + i), uri);
            } else if (inetAddress instanceof Inet4Address) {
                return m1213a(new URL("http://" + inetAddress.getHostAddress() + C16737c.f52579I + i), uri);
            } else {
                throw new IllegalArgumentException("InetAddress is neither IPv4 nor IPv6: " + inetAddress);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Address, port, and URI can not be converted to URL", e);
        }
    }

    /* renamed from: a */
    public static URI m1219a(URI uri) {
        int indexOf;
        m1221a("Given", uri);
        String uri2 = uri.normalize().toString();
        while (true) {
            if (uri2.indexOf("../") != -1) {
                uri2 = uri2.substring(0, indexOf) + uri2.substring(indexOf + 3);
            }
        }
        while (uri2.startsWith("/")) {
            uri2 = uri2.substring(1);
        }
        return URI.create(uri2);
    }

    /* renamed from: c */
    public static URI m1205c(URI uri, URI uri2) {
        return uri.relativize(uri2);
    }

    /* renamed from: a */
    public static URI m1212a(URL url, URL url2) throws IllegalArgumentException {
        try {
            return m1205c(url.toURI(), url2.toURI());
        } catch (Exception e) {
            throw new IllegalArgumentException("Can't convert base or full URL to URI", e);
        }
    }

    /* renamed from: a */
    public static URI m1216a(URI uri, URL url) throws IllegalArgumentException {
        try {
            return m1205c(uri, url.toURI());
        } catch (Exception e) {
            throw new IllegalArgumentException("Can't convert full URL to URI", e);
        }
    }

    /* renamed from: b */
    public static URI m1207b(URL url, URI uri) throws IllegalArgumentException {
        try {
            return m1205c(url.toURI(), uri);
        } catch (Exception e) {
            throw new IllegalArgumentException("Can't convert base URL to URI", e);
        }
    }

    /* renamed from: a */
    public static boolean m1222a(String str) {
        return URI.create(str).isAbsolute();
    }

    /* renamed from: a */
    public static void m1221a(String str, URI uri) {
        if (uri.isAbsolute()) {
            throw new IllegalArgumentException(str + " URI must be relative, without scheme and authority");
        }
    }

    /* renamed from: b */
    public static URL m1209b(URI uri) {
        if (uri == null) {
            return null;
        }
        try {
            return uri.toURL();
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static URI m1215a(URL url) {
        if (url == null) {
            return null;
        }
        try {
            return url.toURI();
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public static String m1210b(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    public static String m1206c(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: d */
    public static String m1204d(String str) {
        return m1211a(f66616b, str, "UTF-8");
    }

    /* renamed from: e */
    public static String m1203e(String str) {
        return m1211a(f66617c, str, "UTF-8");
    }

    /* renamed from: f */
    public static String m1202f(String str) {
        return m1211a(f66618d, str, "UTF-8");
    }

    /* renamed from: g */
    public static String m1201g(String str) {
        return m1211a(f66619e, str, "UTF-8");
    }

    /* renamed from: h */
    public static String m1200h(String str) {
        return m1211a(f66620f, str, "UTF-8");
    }

    /* renamed from: a */
    public static String m1211a(BitSet bitSet, String str, String str2) {
        char[] charArray;
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str.length() * 3);
        try {
            for (char c : str.toCharArray()) {
                if (bitSet.get(c)) {
                    sb.append(c);
                } else {
                    byte[] bytes = String.valueOf(c).getBytes(str2);
                    int length = bytes.length;
                    for (int i = 0; i < length; i++) {
                        sb.append(String.format("%%%1$02X", Integer.valueOf(bytes[i] & 255)));
                    }
                }
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
