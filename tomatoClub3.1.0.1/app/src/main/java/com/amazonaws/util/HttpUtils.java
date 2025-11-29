package com.amazonaws.util;

import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Marker;

/* loaded from: classes.dex */
public class HttpUtils {
    private static final Pattern a = Pattern.compile(Pattern.quote(Marker.ANY_NON_NULL_MARKER) + "|" + Pattern.quote(Marker.ANY_MARKER) + "|" + Pattern.quote("%7E") + "|" + Pattern.quote("%2F"));

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(Pattern.quote("%2A"));
        sb.append("|");
        sb.append(Pattern.quote("%2B"));
        sb.append("|");
        Pattern.compile(sb.toString());
    }

    public static String a(String str, boolean z) {
        if (str == null) {
            return "";
        }
        try {
            String encode = URLEncoder.encode(str, "UTF-8");
            Matcher matcher = a.matcher(encode);
            StringBuffer stringBuffer = new StringBuffer(encode.length());
            while (matcher.find()) {
                String group = matcher.group(0);
                if (Marker.ANY_NON_NULL_MARKER.equals(group)) {
                    group = "%20";
                } else if (Marker.ANY_MARKER.equals(group)) {
                    group = "%2A";
                } else if ("%7E".equals(group)) {
                    group = "~";
                } else if (z && "%2F".equals(group)) {
                    group = cn.jiguang.net.HttpUtils.PATHS_SEPARATOR;
                }
                matcher.appendReplacement(stringBuffer, group);
            }
            matcher.appendTail(stringBuffer);
            return stringBuffer.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean b(Request<?> request) {
        return HttpMethodName.POST.equals(request.e()) && (request.f() == null);
    }

    public static boolean a(URI uri) {
        String a2 = StringUtils.a(uri.getScheme());
        int port = uri.getPort();
        if (port <= 0) {
            return false;
        }
        if (!"http".equals(a2) || port != 80) {
            return !"https".equals(a2) || port != 443;
        }
        return false;
    }

    public static String a(Request<?> request) {
        if (request.getParameters().isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        try {
            for (Map.Entry<String, String> entry : request.getParameters().entrySet()) {
                String encode = URLEncoder.encode(entry.getKey(), "UTF-8");
                String value = entry.getValue();
                String encode2 = value == null ? "" : URLEncoder.encode(value, "UTF-8");
                if (!z) {
                    sb.append(cn.jiguang.net.HttpUtils.PARAMETERS_SEPARATOR);
                } else {
                    z = false;
                }
                sb.append(encode);
                sb.append(cn.jiguang.net.HttpUtils.EQUAL_SIGN);
                sb.append(encode2);
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static String a(String str, String str2) {
        return a(str, str2, false);
    }

    public static String a(String str, String str2, boolean z) {
        if (str2 != null && str2.length() > 0) {
            if (str2.startsWith(cn.jiguang.net.HttpUtils.PATHS_SEPARATOR)) {
                if (str.endsWith(cn.jiguang.net.HttpUtils.PATHS_SEPARATOR)) {
                    str = str.substring(0, str.length() - 1);
                }
            } else if (!str.endsWith(cn.jiguang.net.HttpUtils.PATHS_SEPARATOR)) {
                str = str + cn.jiguang.net.HttpUtils.PATHS_SEPARATOR;
            }
            String a2 = a(str2, true);
            if (z) {
                a2 = a2.replace("//", "/%2F");
            }
            return str + a2;
        } else if (str.endsWith(cn.jiguang.net.HttpUtils.PATHS_SEPARATOR)) {
            return str;
        } else {
            return str + cn.jiguang.net.HttpUtils.PATHS_SEPARATOR;
        }
    }
}
