package p446h.p447i0.p459m;

import com.umeng.analytics.pro.C6547d;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p425s.C7170l;
import p421f.p425s.C7178t;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7339a;
import p446h.p447i0.C7340b;

/* renamed from: h.i0.m.d */
/* loaded from: classes2.dex */
public final class C7520d implements HostnameVerifier {

    /* renamed from: a */
    public static final C7520d f30116a = new C7520d();

    private C7520d() {
    }

    /* renamed from: b */
    private final List<String> m869b(X509Certificate x509Certificate, int i) {
        List<String> m1981f;
        List<String> m1981f2;
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                m1981f2 = C7170l.m1981f();
                return m1981f2;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && !(!C7261l.m1867a(list.get(0), Integer.valueOf(i))) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            m1981f = C7170l.m1981f();
            return m1981f;
        }
    }

    /* renamed from: d */
    private final boolean m867d(String str, String str2) {
        boolean m2132z;
        boolean m2146l;
        boolean m2132z2;
        boolean m2146l2;
        boolean m2146l3;
        boolean m2146l4;
        boolean m2127E;
        boolean m2132z3;
        int m2117O;
        boolean m2146l5;
        int m2112T;
        if (!(str == null || str.length() == 0)) {
            m2132z = C7122p.m2132z(str, ".", false, 2, null);
            if (!m2132z) {
                m2146l = C7122p.m2146l(str, "..", false, 2, null);
                if (!m2146l) {
                    if (!(str2 == null || str2.length() == 0)) {
                        m2132z2 = C7122p.m2132z(str2, ".", false, 2, null);
                        if (!m2132z2) {
                            m2146l2 = C7122p.m2146l(str2, "..", false, 2, null);
                            if (!m2146l2) {
                                m2146l3 = C7122p.m2146l(str, ".", false, 2, null);
                                if (!m2146l3) {
                                    str = str + ".";
                                }
                                String str3 = str;
                                m2146l4 = C7122p.m2146l(str2, ".", false, 2, null);
                                if (!m2146l4) {
                                    str2 = str2 + ".";
                                }
                                Locale locale = Locale.US;
                                C7261l.m1864d(locale, "Locale.US");
                                Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
                                String lowerCase = str2.toLowerCase(locale);
                                C7261l.m1864d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                m2127E = C7123q.m2127E(lowerCase, "*", false, 2, null);
                                if (!m2127E) {
                                    return C7261l.m1867a(str3, lowerCase);
                                }
                                m2132z3 = C7122p.m2132z(lowerCase, "*.", false, 2, null);
                                if (m2132z3) {
                                    m2117O = C7123q.m2117O(lowerCase, '*', 1, false, 4, null);
                                    if (m2117O != -1 || str3.length() < lowerCase.length() || C7261l.m1867a("*.", lowerCase)) {
                                        return false;
                                    }
                                    String substring = lowerCase.substring(1);
                                    C7261l.m1864d(substring, "(this as java.lang.String).substring(startIndex)");
                                    m2146l5 = C7122p.m2146l(str3, substring, false, 2, null);
                                    if (!m2146l5) {
                                        return false;
                                    }
                                    int length = str3.length() - substring.length();
                                    if (length > 0) {
                                        m2112T = C7123q.m2112T(str3, '.', length - 1, false, 4, null);
                                        if (m2112T != -1) {
                                            return false;
                                        }
                                    }
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    private final boolean m866e(String str, X509Certificate x509Certificate) {
        Locale locale = Locale.US;
        C7261l.m1864d(locale, "Locale.US");
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = str.toLowerCase(locale);
        C7261l.m1864d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        List<String> m869b = m869b(x509Certificate, 2);
        if (!(m869b instanceof Collection) || !m869b.isEmpty()) {
            for (String str2 : m869b) {
                if (f30116a.m867d(lowerCase, str2)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: f */
    private final boolean m865f(String str, X509Certificate x509Certificate) {
        String m1538e = C7339a.m1538e(str);
        List<String> m869b = m869b(x509Certificate, 7);
        if (!(m869b instanceof Collection) || !m869b.isEmpty()) {
            for (String str2 : m869b) {
                if (C7261l.m1867a(m1538e, C7339a.m1538e(str2))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: a */
    public final List<String> m870a(X509Certificate x509Certificate) {
        List<String> m1964D;
        C7261l.m1863e(x509Certificate, "certificate");
        m1964D = C7178t.m1964D(m869b(x509Certificate, 7), m869b(x509Certificate, 2));
        return m1964D;
    }

    /* renamed from: c */
    public final boolean m868c(String str, X509Certificate x509Certificate) {
        C7261l.m1863e(str, "host");
        C7261l.m1863e(x509Certificate, "certificate");
        return C7340b.m1510f(str) ? m865f(str, x509Certificate) : m866e(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        C7261l.m1863e(str, "host");
        C7261l.m1863e(sSLSession, C6547d.f26501aw);
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
            return m868c(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
