package p054c.p055a.p058c;

import com.tencent.qcloud.core.http.HttpConstants;
import com.zhihu.matisse.filter.Filter;
import java.util.List;
import java.util.regex.Pattern;
import p054c.Cookie;
import p054c.CookieJar;
import p054c.Headers;
import p054c.HttpUrl;
import p054c.Response;

/* renamed from: c.a.c.e */
/* loaded from: classes.dex */
public final class HttpHeaders {

    /* renamed from: a */
    private static final Pattern f4540a = Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");

    /* renamed from: a */
    public static long m21452a(Response acVar) {
        return m21450a(acVar.m21168f());
    }

    /* renamed from: a */
    public static long m21450a(Headers sVar) {
        return m21449a(sVar.m21046a(HttpConstants.Header.CONTENT_LENGTH));
    }

    /* renamed from: a */
    private static long m21449a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* renamed from: a */
    public static void m21451a(CookieJar mVar, HttpUrl tVar, Headers sVar) {
        if (mVar != CookieJar.f5045a) {
            List<Cookie> a = Cookie.m21080a(tVar, sVar);
            if (!a.isEmpty()) {
                mVar.mo21070a(tVar, a);
            }
        }
    }

    /* renamed from: b */
    public static boolean m21446b(Response acVar) {
        if (acVar.m21175a().m21194b().equals("HEAD")) {
            return false;
        }
        int b = acVar.m21172b();
        return (((b >= 100 && b < 200) || b == 204 || b == 304) && m21452a(acVar) == -1 && !"chunked".equalsIgnoreCase(acVar.m21174a(HttpConstants.Header.TRANSFER_ENCODING))) ? false : true;
    }

    /* renamed from: a */
    public static int m21447a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    /* renamed from: a */
    public static int m21448a(String str, int i) {
        char charAt;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\t')) {
            i++;
        }
        return i;
    }

    /* renamed from: b */
    public static int m21445b(String str, int i) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Filter.MAX;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
