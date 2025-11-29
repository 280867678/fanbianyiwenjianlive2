package p451h.p452k0.p464m;

import com.umeng.analytics.pro.C6889d;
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
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p430s.C7512l;
import p426f.p430s.C7520t;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7686a;
import p451h.p452k0.C7687b;

/* renamed from: h.k0.m.d */
/* loaded from: classes2.dex */
public final class C7868d implements HostnameVerifier {

    /* renamed from: a */
    public static final C7868d f30879a = new C7868d();

    private C7868d() {
    }

    /* renamed from: b */
    private final List<String> m969b(X509Certificate x509Certificate, int i) {
        List<String> m2100g;
        List<String> m2100g2;
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                m2100g2 = C7512l.m2100g();
                return m2100g2;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && !(!C7603l.m1984a(list.get(0), Integer.valueOf(i))) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            m2100g = C7512l.m2100g();
            return m2100g;
        }
    }

    /* renamed from: d */
    private final boolean m967d(String str, String str2) {
        boolean m2274A;
        boolean m2272l;
        boolean m2274A2;
        boolean m2272l2;
        boolean m2272l3;
        boolean m2272l4;
        boolean m2253F;
        boolean m2274A3;
        int m2243P;
        boolean m2272l5;
        int m2238U;
        if (!(str == null || str.length() == 0)) {
            m2274A = C7464p.m2274A(str, ".", false, 2, null);
            if (!m2274A) {
                m2272l = C7464p.m2272l(str, "..", false, 2, null);
                if (!m2272l) {
                    if (!(str2 == null || str2.length() == 0)) {
                        m2274A2 = C7464p.m2274A(str2, ".", false, 2, null);
                        if (!m2274A2) {
                            m2272l2 = C7464p.m2272l(str2, "..", false, 2, null);
                            if (!m2272l2) {
                                m2272l3 = C7464p.m2272l(str, ".", false, 2, null);
                                if (!m2272l3) {
                                    str = str + ".";
                                }
                                String str3 = str;
                                m2272l4 = C7464p.m2272l(str2, ".", false, 2, null);
                                if (!m2272l4) {
                                    str2 = str2 + ".";
                                }
                                Locale locale = Locale.US;
                                C7603l.m1981d(locale, "Locale.US");
                                Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
                                String lowerCase = str2.toLowerCase(locale);
                                C7603l.m1981d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                m2253F = C7465q.m2253F(lowerCase, "*", false, 2, null);
                                if (!m2253F) {
                                    return C7603l.m1984a(str3, lowerCase);
                                }
                                m2274A3 = C7464p.m2274A(lowerCase, "*.", false, 2, null);
                                if (m2274A3) {
                                    m2243P = C7465q.m2243P(lowerCase, '*', 1, false, 4, null);
                                    if (m2243P != -1 || str3.length() < lowerCase.length() || C7603l.m1984a("*.", lowerCase)) {
                                        return false;
                                    }
                                    String substring = lowerCase.substring(1);
                                    C7603l.m1981d(substring, "(this as java.lang.String).substring(startIndex)");
                                    m2272l5 = C7464p.m2272l(str3, substring, false, 2, null);
                                    if (!m2272l5) {
                                        return false;
                                    }
                                    int length = str3.length() - substring.length();
                                    if (length > 0) {
                                        m2238U = C7465q.m2238U(str3, '.', length - 1, false, 4, null);
                                        if (m2238U != -1) {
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
    private final boolean m966e(String str, X509Certificate x509Certificate) {
        Locale locale = Locale.US;
        C7603l.m1981d(locale, "Locale.US");
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = str.toLowerCase(locale);
        C7603l.m1981d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        List<String> m969b = m969b(x509Certificate, 2);
        if (!(m969b instanceof Collection) || !m969b.isEmpty()) {
            for (String str2 : m969b) {
                if (f30879a.m967d(lowerCase, str2)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: f */
    private final boolean m965f(String str, X509Certificate x509Certificate) {
        String m1642e = C7686a.m1642e(str);
        List<String> m969b = m969b(x509Certificate, 7);
        if (!(m969b instanceof Collection) || !m969b.isEmpty()) {
            for (String str2 : m969b) {
                if (C7603l.m1984a(m1642e, C7686a.m1642e(str2))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: a */
    public final List<String> m970a(X509Certificate x509Certificate) {
        List<String> m2080F;
        C7603l.m1980e(x509Certificate, "certificate");
        m2080F = C7520t.m2080F(m969b(x509Certificate, 7), m969b(x509Certificate, 2));
        return m2080F;
    }

    /* renamed from: c */
    public final boolean m968c(String str, X509Certificate x509Certificate) {
        C7603l.m1980e(str, "host");
        C7603l.m1980e(x509Certificate, "certificate");
        return C7687b.m1612f(str) ? m965f(str, x509Certificate) : m966e(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        C7603l.m1980e(str, "host");
        C7603l.m1980e(sSLSession, C6889d.f27259aw);
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
            return m968c(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
