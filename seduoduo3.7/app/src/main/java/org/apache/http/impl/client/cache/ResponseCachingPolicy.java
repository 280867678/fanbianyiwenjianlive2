package org.apache.http.impl.client.cache;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpMessage;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.client.utils.DateUtils;

/* loaded from: classes3.dex */
public class ResponseCachingPolicy {

    /* renamed from: a */
    public static final String[] f43581a = {"s-maxage", "must-revalidate", "public"};

    /* renamed from: b */
    public static final Set<Integer> f43582b = new HashSet(Arrays.asList(200, Integer.valueOf((int) TbsListener.ErrorCode.APK_VERSION_ERROR), 300, 301, Integer.valueOf((int) TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE)));

    /* renamed from: c */
    public final long f43583c;

    /* renamed from: d */
    public final boolean f43584d;

    /* renamed from: e */
    public final boolean f43585e;

    /* renamed from: f */
    public final Log f43586f = LogFactory.m2191c(ResponseCachingPolicy.class);

    /* renamed from: g */
    public final Set<Integer> f43587g;

    public ResponseCachingPolicy(long j, boolean z, boolean z2, boolean z3) {
        this.f43583c = j;
        this.f43584d = z;
        this.f43585e = z2;
        Integer valueOf = Integer.valueOf((int) TbsListener.ErrorCode.UNZIP_IO_ERROR);
        if (z3) {
            this.f43587g = new HashSet(Arrays.asList(valueOf));
        } else {
            this.f43587g = new HashSet(Arrays.asList(valueOf, Integer.valueOf((int) TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER)));
        }
    }

    /* renamed from: a */
    public final boolean m1170a(int i) {
        if (i >= 100 && i <= 101) {
            return false;
        }
        if (i >= 200 && i <= 206) {
            return false;
        }
        if (i >= 300 && i <= 307) {
            return false;
        }
        if (i < 400 || i > 417) {
            return i < 500 || i > 505;
        }
        return false;
    }

    /* renamed from: a */
    public boolean m1169a(String str, HttpResponse httpResponse) {
        boolean z;
        if ("GET".equals(str) || "HEAD".equals(str)) {
            int d = httpResponse.mo696f().mo679d();
            if (f43582b.contains(Integer.valueOf(d))) {
                z = true;
            } else if (this.f43587g.contains(Integer.valueOf(d)) || m1170a(d)) {
                return false;
            } else {
                z = false;
            }
            Header e = httpResponse.mo727e("Content-Length");
            if ((e != null && Long.parseLong(e.getValue()) > this.f43583c) || httpResponse.mo740a("Age").length > 1 || httpResponse.mo740a("Expires").length > 1) {
                return false;
            }
            Header[] a = httpResponse.mo740a("Date");
            if (a.length != 1 || DateUtils.m1955a(a[0].getValue()) == null) {
                return false;
            }
            for (Header header : httpResponse.mo740a("Vary")) {
                for (HeaderElement headerElement : header.mo668c()) {
                    if ("*".equals(headerElement.getName())) {
                        return false;
                    }
                }
            }
            if (m1162d(httpResponse)) {
                return false;
            }
            return z || m1163c(httpResponse);
        }
        this.f43586f.mo2143a("Response was not cacheable.");
        return false;
    }

    /* renamed from: b */
    public final boolean m1164b(HttpResponse httpResponse) {
        Header e = httpResponse.mo727e("Via");
        if (e != null) {
            HeaderElement[] c = e.mo668c();
            if (c.length > 0) {
                String str = c[0].toString().split("\\s")[0];
                if (str.contains("/")) {
                    return str.equals("HTTP/1.0");
                }
                return str.equals("1.0");
            }
        }
        return HttpVersion.f42565e.equals(httpResponse.mo697c());
    }

    /* renamed from: c */
    public boolean m1163c(HttpResponse httpResponse) {
        if (httpResponse.mo727e("Expires") != null) {
            return true;
        }
        return m1168a(httpResponse, new String[]{"max-age", "s-maxage", "must-revalidate", "proxy-revalidate", "public"});
    }

    /* renamed from: d */
    public boolean m1162d(HttpResponse httpResponse) {
        HeaderElement[] c;
        for (Header header : httpResponse.mo740a("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                if ("no-store".equals(headerElement.getName()) || "no-cache".equals(headerElement.getName())) {
                    return true;
                }
                if (this.f43584d && "private".equals(headerElement.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m1168a(HttpMessage httpMessage, String[] strArr) {
        HeaderElement[] c;
        for (Header header : httpMessage.mo740a("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                for (String str : strArr) {
                    if (str.equalsIgnoreCase(headerElement.getName())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m1166a(HttpRequest httpRequest, HttpResponse httpResponse) {
        Header[] a;
        if (m1167a(httpRequest)) {
            this.f43586f.mo2143a("Response was not cacheable.");
            return false;
        } else if (m1168a(httpRequest, new String[]{"no-store"})) {
            return false;
        } else {
            if (httpRequest.mo702h().getUri().contains("?")) {
                if (this.f43585e && m1164b(httpResponse)) {
                    this.f43586f.mo2143a("Response was not cacheable as it had a query string.");
                    return false;
                } else if (!m1163c(httpResponse)) {
                    this.f43586f.mo2143a("Response was not cacheable as it is missing explicit caching headers.");
                    return false;
                }
            }
            if (m1165a(httpResponse)) {
                return false;
            }
            if (!this.f43584d || (a = httpRequest.mo740a("Authorization")) == null || a.length <= 0 || m1168a(httpResponse, f43581a)) {
                return m1169a(httpRequest.mo702h().getMethod(), httpResponse);
            }
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m1165a(HttpResponse httpResponse) {
        if (httpResponse.mo727e("Cache-Control") != null) {
            return false;
        }
        Header e = httpResponse.mo727e("Expires");
        Header e2 = httpResponse.mo727e("Date");
        if (e == null || e2 == null) {
            return false;
        }
        Date a = DateUtils.m1955a(e.getValue());
        Date a2 = DateUtils.m1955a(e2.getValue());
        if (a == null || a2 == null) {
            return false;
        }
        return a.equals(a2) || a.before(a2);
    }

    /* renamed from: a */
    public final boolean m1167a(HttpRequest httpRequest) {
        return httpRequest.mo697c().m2107a(HttpVersion.f42566f) > 0;
    }
}
