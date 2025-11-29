package org.seamless.http;

import com.xiaomi.mipush.sdk.C16737c;
import java.util.Enumeration;
import java.util.logging.Logger;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

/* renamed from: org.seamless.http.e */
/* loaded from: classes.dex */
public class C21453e {

    /* renamed from: a */
    private static final Logger f66281a = Logger.getLogger(C21453e.class.getName());

    /* renamed from: a */
    public static void m1461a(StringBuilder sb, HttpServletRequest httpServletRequest) {
        sb.append("Request: ");
        sb.append(httpServletRequest.mo3989E());
        sb.append(' ');
        sb.append(httpServletRequest.mo3981N());
        String I = httpServletRequest.mo3986I();
        if (I != null) {
            sb.append('?');
            sb.append(I);
        }
        sb.append(" - ");
        String L = httpServletRequest.mo3983L();
        if (L != null) {
            sb.append("\nSession ID: ");
        }
        if (L == null) {
            sb.append("No Session");
        } else if (httpServletRequest.mo3979Q()) {
            sb.append(L);
            sb.append(" (from ");
            if (httpServletRequest.mo3978R()) {
                sb.append("cookie)\n");
            } else if (httpServletRequest.mo3977S()) {
                sb.append("url)\n");
            } else {
                sb.append("unknown)\n");
            }
        } else {
            sb.append("Invalid Session ID\n");
        }
    }

    /* renamed from: b */
    public static void m1456b(StringBuilder sb, HttpServletRequest httpServletRequest) {
        Enumeration<String> f = httpServletRequest.mo4133f();
        if (f != null && f.hasMoreElements()) {
            sb.append("Parameters:\n");
            while (f.hasMoreElements()) {
                String nextElement = f.nextElement();
                String[] d = httpServletRequest.mo4137d(nextElement);
                if (d != null) {
                    for (String str : d) {
                        sb.append("    ");
                        sb.append(nextElement);
                        sb.append(" = ");
                        sb.append(str);
                        sb.append('\n');
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public static void m1452c(StringBuilder sb, HttpServletRequest httpServletRequest) {
        Enumeration<String> D = httpServletRequest.mo3990D();
        if (D != null && D.hasMoreElements()) {
            sb.append("Headers:\n");
            while (D.hasMoreElements()) {
                String nextElement = D.nextElement();
                String i = httpServletRequest.mo3969i(nextElement);
                sb.append("    ");
                sb.append(nextElement);
                sb.append(": ");
                sb.append(i);
                sb.append('\n');
            }
        }
    }

    /* renamed from: d */
    public static void m1450d(StringBuilder sb, HttpServletRequest httpServletRequest) {
        Cookie[] C = httpServletRequest.mo3991C();
        if (C != null && (r0 = C.length) > 0) {
            sb.append("Cookies:\n");
            for (Cookie cookie : C) {
                sb.append("    ");
                sb.append(cookie.getName());
                sb.append(" = ");
                sb.append(cookie.getValue());
                sb.append('\n');
            }
        }
    }

    /* renamed from: e */
    public static void m1448e(StringBuilder sb, HttpServletRequest httpServletRequest) {
        sb.append("Remote Address: ");
        sb.append(httpServletRequest.mo4124m());
        sb.append("\n");
        if (!httpServletRequest.mo4124m().equals(httpServletRequest.mo4123n())) {
            sb.append("Remote Host: ");
            sb.append(httpServletRequest.mo4123n());
            sb.append("\n");
        }
        sb.append("Remote Port: ");
        sb.append(httpServletRequest.mo4115r());
        sb.append("\n");
        if (httpServletRequest.mo3985J() != null) {
            sb.append("Remote User: ");
            sb.append(httpServletRequest.mo3985J());
            sb.append("\n");
        }
    }

    /* renamed from: a */
    public static boolean m1462a(String str, String str2) {
        return (str != null && str.contains("PLAYSTATION 3")) || (str2 != null && str2.contains("PLAYSTATION 3"));
    }

    /* renamed from: a */
    public static boolean m1463a(String str) {
        return str != null && str.contains("BubbleUPnP");
    }

    /* renamed from: a */
    public static boolean m1460a(HttpServletRequest httpServletRequest) {
        return m1462a(httpServletRequest.mo3969i("User-Agent"), httpServletRequest.mo3969i("X-AV-Client-Info"));
    }

    /* renamed from: b */
    public static boolean m1455b(HttpServletRequest httpServletRequest) {
        return m1458b(httpServletRequest.mo3969i("User-Agent"));
    }

    /* renamed from: b */
    public static boolean m1458b(String str) {
        return str != null && (str.contains("J-River") || str.contains("J. River"));
    }

    /* renamed from: c */
    public static boolean m1453c(String str) {
        return str != null && str.contains("Windows-Media-Player") && !m1458b(str);
    }

    /* renamed from: c */
    public static boolean m1451c(HttpServletRequest httpServletRequest) {
        return m1457b(httpServletRequest.mo3969i("User-Agent"), httpServletRequest.mo3969i("Server"));
    }

    /* renamed from: b */
    public static boolean m1457b(String str, String str2) {
        return (str != null && (str.contains("Xbox") || str.contains("Xenon"))) || (str2 != null && str2.contains("Xbox"));
    }

    /* renamed from: d */
    public static boolean m1449d(HttpServletRequest httpServletRequest) {
        return "true".equals(httpServletRequest.mo4140c("albumArt")) && m1451c(httpServletRequest);
    }

    /* renamed from: a */
    public static void m1464a(long j, HttpServletRequest httpServletRequest) {
        m1465a(j, "REQUEST HEADERS", httpServletRequest);
    }

    /* renamed from: b */
    public static void m1459b(long j, HttpServletRequest httpServletRequest) {
        f66281a.info(m1454c(j, httpServletRequest));
    }

    /* renamed from: a */
    public static void m1465a(long j, String str, HttpServletRequest httpServletRequest) {
        f66281a.info(str);
        m1459b(j, httpServletRequest);
        Enumeration<String> D = httpServletRequest.mo3990D();
        if (D != null) {
            while (D.hasMoreElements()) {
                String nextElement = D.nextElement();
                f66281a.info(String.format("%s: %s", nextElement, httpServletRequest.mo3969i(nextElement)));
            }
        }
        f66281a.info("----------------------------------------");
    }

    /* renamed from: c */
    public static String m1454c(long j, HttpServletRequest httpServletRequest) {
        return String.format("%s %s %s %s %s %d", httpServletRequest.mo3989E(), httpServletRequest.mo3982M(), httpServletRequest.mo4129h(), httpServletRequest.mo4131g(), httpServletRequest.mo4124m(), Long.valueOf(j));
    }

    /* renamed from: e */
    public static String m1447e(HttpServletRequest httpServletRequest) {
        String i = httpServletRequest.mo4128i();
        String j = httpServletRequest.mo4127j();
        int k = httpServletRequest.mo4126k();
        String H = httpServletRequest.mo3987H();
        String O = httpServletRequest.mo3908O();
        String F = httpServletRequest.mo3909F();
        String I = httpServletRequest.mo3986I();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i);
        stringBuffer.append("://");
        stringBuffer.append(j);
        if (!(k == 80 || k == 443)) {
            stringBuffer.append(C16737c.f52579I);
            stringBuffer.append(k);
        }
        stringBuffer.append(H);
        stringBuffer.append(O);
        if (F != null) {
            stringBuffer.append(F);
        }
        if (I != null) {
            stringBuffer.append("?");
            stringBuffer.append(I);
        }
        return stringBuffer.toString();
    }
}
