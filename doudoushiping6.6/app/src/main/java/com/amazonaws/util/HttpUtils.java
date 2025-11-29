package com.amazonaws.util;

import com.alipay.sdk.p086g.C2773a;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Marker;

/* loaded from: classes2.dex */
public class HttpUtils {

    /* renamed from: a */
    private static final String f9171a = "UTF-8";

    /* renamed from: b */
    private static final int f9172b = 80;

    /* renamed from: c */
    private static final int f9173c = 443;

    /* renamed from: d */
    private static final int f9174d = 200;

    /* renamed from: e */
    private static final Pattern f9175e = Pattern.compile(Pattern.quote(Marker.ANY_NON_NULL_MARKER) + "|" + Pattern.quote("*") + "|" + Pattern.quote("%7E") + "|" + Pattern.quote("%2F"));

    /* renamed from: f */
    private static final Pattern f9176f;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(Pattern.quote("%2A"));
        sb.append("|");
        sb.append(Pattern.quote("%2B"));
        sb.append("|");
        f9176f = Pattern.compile(sb.toString());
    }

    /* renamed from: a */
    public static String m61941a(String str, boolean z) {
        if (str == null) {
            return "";
        }
        try {
            String encode = URLEncoder.encode(str, "UTF-8");
            Matcher matcher = f9175e.matcher(encode);
            StringBuffer stringBuffer = new StringBuffer(encode.length());
            while (matcher.find()) {
                String group = matcher.group(0);
                if (Marker.ANY_NON_NULL_MARKER.equals(group)) {
                    group = "%20";
                } else if ("*".equals(group)) {
                    group = "%2A";
                } else if ("%7E".equals(group)) {
                    group = C16737c.f52580J;
                } else if (z && "%2F".equals(group)) {
                    group = "/";
                }
                matcher.appendReplacement(stringBuffer, group);
            }
            matcher.appendTail(stringBuffer);
            return stringBuffer.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static String m61944a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static boolean m61940a(URI uri) {
        String d = StringUtils.m61888d(uri.getScheme());
        int port = uri.getPort();
        if (port <= 0) {
            return false;
        }
        if (!"http".equals(d) || port != 80) {
            return !"https".equals(d) || port != 443;
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m61945a(Request<?> request) {
        return HttpMethodName.POST.equals(request.mo66319e()) && (request.mo66316h() == null);
    }

    /* renamed from: b */
    public static String m61937b(Request<?> request) {
        if (request.mo66320d().isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        try {
            for (Map.Entry<String, String> entry : request.mo66320d().entrySet()) {
                String encode = URLEncoder.encode(entry.getKey(), "UTF-8");
                String value = entry.getValue();
                String encode2 = value == null ? "" : URLEncoder.encode(value, "UTF-8");
                if (!z) {
                    sb.append(C2773a.f5664b);
                } else {
                    z = false;
                }
                sb.append(encode);
                sb.append("=");
                sb.append(encode2);
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public static String m61943a(String str, String str2) {
        return m61942a(str, str2, false);
    }

    /* renamed from: a */
    public static String m61942a(String str, String str2, boolean z) {
        if (str2 != null && str2.length() > 0) {
            if (str2.startsWith("/")) {
                if (str.endsWith("/")) {
                    str = str.substring(0, str.length() - 1);
                }
            } else if (!str.endsWith("/")) {
                str = str + "/";
            }
            String a = m61941a(str2, true);
            if (z) {
                a = a.replace("//", "/%2F");
            }
            return str + a;
        } else if (str.endsWith("/")) {
            return str;
        } else {
            return str + "/";
        }
    }

    /* renamed from: a */
    public static InputStream m61939a(URI uri, ClientConfiguration clientConfiguration) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) uri.toURL().openConnection();
        httpURLConnection.setConnectTimeout(m61938b(clientConfiguration));
        httpURLConnection.setReadTimeout(m61936c(clientConfiguration));
        httpURLConnection.addRequestProperty("User-Agent", m61946a(clientConfiguration));
        if (httpURLConnection.getResponseCode() == 200) {
            return httpURLConnection.getInputStream();
        }
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream != null) {
            errorStream.close();
        }
        httpURLConnection.disconnect();
        throw new IOException("Error fetching file from " + uri + ": " + httpURLConnection.getResponseMessage());
    }

    /* renamed from: a */
    static String m61946a(ClientConfiguration clientConfiguration) {
        String c = clientConfiguration != null ? clientConfiguration.m66380c() : null;
        if (c == null) {
            return ClientConfiguration.f5886d;
        }
        if (ClientConfiguration.f5886d.equals(c)) {
            return c;
        }
        return c + ", " + ClientConfiguration.f5886d;
    }

    /* renamed from: b */
    static int m61938b(ClientConfiguration clientConfiguration) {
        if (clientConfiguration != null) {
            return clientConfiguration.m66345n();
        }
        return 15000;
    }

    /* renamed from: c */
    static int m61936c(ClientConfiguration clientConfiguration) {
        if (clientConfiguration != null) {
            return clientConfiguration.m66347m();
        }
        return 15000;
    }
}
