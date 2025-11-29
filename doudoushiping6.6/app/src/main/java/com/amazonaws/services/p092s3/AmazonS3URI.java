package com.amazonaws.services.p092s3;

import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Marker;

/* renamed from: com.amazonaws.services.s3.AmazonS3URI */
/* loaded from: classes2.dex */
public class AmazonS3URI {

    /* renamed from: a */
    private static final Pattern f8227a = Pattern.compile("^(.+\\.)?s3[.-]([a-z0-9-]+)\\.");

    /* renamed from: b */
    private static final Pattern f8228b = Pattern.compile("[&;]");

    /* renamed from: c */
    private final URI f8229c;

    /* renamed from: d */
    private final boolean f8230d;

    /* renamed from: e */
    private final String f8231e;

    /* renamed from: f */
    private final String f8232f;

    /* renamed from: g */
    private final String f8233g;

    /* renamed from: h */
    private final String f8234h;

    public AmazonS3URI(String str) {
        this(str, true);
    }

    public AmazonS3URI(String str, boolean z) {
        this(URI.create(m63383a(str, z)), z);
    }

    public AmazonS3URI(URI uri) {
        this(uri, false);
    }

    private AmazonS3URI(URI uri, boolean z) {
        if (uri != null) {
            this.f8229c = uri;
            if ("s3".equalsIgnoreCase(uri.getScheme())) {
                this.f8234h = null;
                this.f8233g = null;
                this.f8230d = false;
                this.f8231e = uri.getAuthority();
                if (this.f8231e == null) {
                    throw new IllegalArgumentException("Invalid S3 URI: no bucket: " + uri);
                } else if (uri.getPath().length() <= 1) {
                    this.f8232f = null;
                } else {
                    this.f8232f = uri.getPath().substring(1);
                }
            } else {
                String host = uri.getHost();
                if (host != null) {
                    Matcher matcher = f8227a.matcher(host);
                    if (matcher.find()) {
                        String group = matcher.group(1);
                        if (group == null || group.isEmpty()) {
                            this.f8230d = true;
                            String path = z ? uri.getPath() : uri.getRawPath();
                            if ("/".equals(path)) {
                                this.f8231e = null;
                                this.f8232f = null;
                            } else {
                                int indexOf = path.indexOf(47, 1);
                                if (indexOf == -1) {
                                    this.f8231e = m63380b(path.substring(1));
                                    this.f8232f = null;
                                } else if (indexOf == path.length() - 1) {
                                    this.f8231e = m63380b(path.substring(1, indexOf));
                                    this.f8232f = null;
                                } else {
                                    this.f8231e = m63380b(path.substring(1, indexOf));
                                    this.f8232f = m63380b(path.substring(indexOf + 1));
                                }
                            }
                        } else {
                            this.f8230d = false;
                            this.f8231e = group.substring(0, group.length() - 1);
                            String path2 = uri.getPath();
                            if (path2 == null || path2.isEmpty() || "/".equals(uri.getPath())) {
                                this.f8232f = null;
                            } else {
                                this.f8232f = uri.getPath().substring(1);
                            }
                        }
                        this.f8233g = m63385a(uri.getRawQuery());
                        if ("amazonaws".equals(matcher.group(2))) {
                            this.f8234h = null;
                        } else {
                            this.f8234h = matcher.group(2);
                        }
                    } else {
                        throw new IllegalArgumentException("Invalid S3 URI: hostname does not appear to be a valid S3 endpoint: " + uri);
                    }
                } else {
                    throw new IllegalArgumentException("Invalid S3 URI: no hostname: " + uri);
                }
            }
        } else {
            throw new IllegalArgumentException("uri cannot be null");
        }
    }

    /* renamed from: a */
    private static String m63385a(String str) {
        String[] split;
        if (str == null) {
            return null;
        }
        for (String str2 : f8228b.split(str)) {
            if (str2.startsWith("versionId=")) {
                return m63380b(str2.substring(10));
            }
        }
        return null;
    }

    /* renamed from: a */
    public URI m63387a() {
        return this.f8229c;
    }

    /* renamed from: b */
    public boolean m63381b() {
        return this.f8230d;
    }

    /* renamed from: c */
    public String m63379c() {
        return this.f8231e;
    }

    /* renamed from: d */
    public String m63378d() {
        return this.f8232f;
    }

    /* renamed from: e */
    public String m63377e() {
        return this.f8233g;
    }

    /* renamed from: f */
    public String m63376f() {
        return this.f8234h;
    }

    public String toString() {
        return this.f8229c.toString();
    }

    /* renamed from: a */
    private static String m63383a(String str, boolean z) {
        if (!z) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8").replace("%3A", C16737c.f52579I).replace("%2F", "/").replace(Marker.ANY_NON_NULL_MARKER, ConstantUtils.PLACEHOLDER_STR_ONE);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    private static String m63380b(String str) {
        if (str == null) {
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '%') {
                return m63384a(str, i);
            }
        }
        return str;
    }

    /* renamed from: a */
    private static String m63384a(String str, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, i));
        m63382a(sb, str, i);
        int i2 = i + 3;
        while (i2 < str.length()) {
            if (str.charAt(i2) == '%') {
                m63382a(sb, str, i2);
                i2 += 2;
            } else {
                sb.append(str.charAt(i2));
            }
            i2++;
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static void m63382a(StringBuilder sb, String str, int i) {
        if (i <= str.length() - 3) {
            char charAt = str.charAt(i + 1);
            sb.append((char) (m63386a(str.charAt(i + 2)) | (m63386a(charAt) << 4)));
            return;
        }
        throw new IllegalStateException("Invalid percent-encoded string:\"" + str + "\".");
    }

    /* renamed from: a */
    private static int m63386a(char c) {
        if (c < '0') {
            throw new IllegalStateException("Invalid percent-encoded string: bad character '" + c + "' in escape sequence.");
        } else if (c <= '9') {
            return c - '0';
        } else {
            char c2 = 'A';
            if (c >= 'A') {
                if (c > 'F') {
                    c2 = 'a';
                    if (c < 'a') {
                        throw new IllegalStateException("Invalid percent-encoded string: bad character '" + c + "' in escape sequence.");
                    } else if (c > 'f') {
                        throw new IllegalStateException("Invalid percent-encoded string: bad character '" + c + "' in escape sequence.");
                    }
                }
                return (c - c2) + 10;
            }
            throw new IllegalStateException("Invalid percent-encoded string: bad character '" + c + "' in escape sequence.");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AmazonS3URI amazonS3URI = (AmazonS3URI) obj;
        if (this.f8230d != amazonS3URI.f8230d || !this.f8229c.equals(amazonS3URI.f8229c)) {
            return false;
        }
        String str = this.f8231e;
        if (str == null ? amazonS3URI.f8231e != null : !str.equals(amazonS3URI.f8231e)) {
            return false;
        }
        String str2 = this.f8232f;
        if (str2 == null ? amazonS3URI.f8232f != null : !str2.equals(amazonS3URI.f8232f)) {
            return false;
        }
        String str3 = this.f8233g;
        if (str3 == null ? amazonS3URI.f8233g != null : !str3.equals(amazonS3URI.f8233g)) {
            return false;
        }
        String str4 = this.f8234h;
        return str4 != null ? str4.equals(amazonS3URI.f8234h) : amazonS3URI.f8234h == null;
    }

    public int hashCode() {
        int hashCode = ((this.f8229c.hashCode() * 31) + (this.f8230d ? 1 : 0)) * 31;
        String str = this.f8231e;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f8232f;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f8233g;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f8234h;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode4 + i;
    }
}
