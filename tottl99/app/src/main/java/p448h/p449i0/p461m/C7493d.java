package p448h.p449i0.p461m;

import com.umeng.analytics.pro.C6520d;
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
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p427s.C7143l;
import p423f.p427s.C7151t;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7312a;
import p448h.p449i0.C7313b;

/* renamed from: h.i0.m.d */
/* loaded from: classes2.dex */
public final class C7493d implements HostnameVerifier {

    /* renamed from: a */
    public static final C7493d f27267a = new C7493d();

    private C7493d() {
    }

    /* renamed from: b */
    private final List<String> m31795b(X509Certificate x509Certificate, int i) {
        List<String> m30485f;
        List<String> m30485f2;
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                m30485f2 = C7143l.m30485f();
                return m30485f2;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && !(!C7234l.m30613a(list.get(0), Integer.valueOf(i))) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            m30485f = C7143l.m30485f();
            return m30485f;
        }
    }

    /* renamed from: d */
    private final boolean m31796d(String str, String str2) {
        boolean m30328z;
        boolean m30314l;
        boolean m30328z2;
        boolean m30314l2;
        boolean m30314l3;
        boolean m30314l4;
        boolean m30333E;
        boolean m30328z3;
        int m30343O;
        boolean m30314l5;
        int m30348T;
        if (!(str == null || str.length() == 0)) {
            m30328z = C7095p.m30328z(str, ".", false, 2, null);
            if (!m30328z) {
                m30314l = C7095p.m30314l(str, "..", false, 2, null);
                if (!m30314l) {
                    if (!(str2 == null || str2.length() == 0)) {
                        m30328z2 = C7095p.m30328z(str2, ".", false, 2, null);
                        if (!m30328z2) {
                            m30314l2 = C7095p.m30314l(str2, "..", false, 2, null);
                            if (!m30314l2) {
                                m30314l3 = C7095p.m30314l(str, ".", false, 2, null);
                                if (!m30314l3) {
                                    str = str + ".";
                                }
                                String str3 = str;
                                m30314l4 = C7095p.m30314l(str2, ".", false, 2, null);
                                if (!m30314l4) {
                                    str2 = str2 + ".";
                                }
                                Locale locale = Locale.US;
                                C7234l.m30616d(locale, "Locale.US");
                                Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
                                String lowerCase = str2.toLowerCase(locale);
                                C7234l.m30616d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                m30333E = C7096q.m30333E(lowerCase, "*", false, 2, null);
                                if (!m30333E) {
                                    return C7234l.m30613a(str3, lowerCase);
                                }
                                m30328z3 = C7095p.m30328z(lowerCase, "*.", false, 2, null);
                                if (m30328z3) {
                                    m30343O = C7096q.m30343O(lowerCase, '*', 1, false, 4, null);
                                    if (m30343O != -1 || str3.length() < lowerCase.length() || C7234l.m30613a("*.", lowerCase)) {
                                        return false;
                                    }
                                    String substring = lowerCase.substring(1);
                                    C7234l.m30616d(substring, "(this as java.lang.String).substring(startIndex)");
                                    m30314l5 = C7095p.m30314l(str3, substring, false, 2, null);
                                    if (!m30314l5) {
                                        return false;
                                    }
                                    int length = str3.length() - substring.length();
                                    if (length > 0) {
                                        m30348T = C7096q.m30348T(str3, '.', length - 1, false, 4, null);
                                        if (m30348T != -1) {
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
    private final boolean m31797e(String str, X509Certificate x509Certificate) {
        Locale locale = Locale.US;
        C7234l.m30616d(locale, "Locale.US");
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = str.toLowerCase(locale);
        C7234l.m30616d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        List<String> m31795b = m31795b(x509Certificate, 2);
        if (!(m31795b instanceof Collection) || !m31795b.isEmpty()) {
            for (String str2 : m31795b) {
                if (f27267a.m31796d(lowerCase, str2)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: f */
    private final boolean m31798f(String str, X509Certificate x509Certificate) {
        String m30976e = C7312a.m30976e(str);
        List<String> m31795b = m31795b(x509Certificate, 7);
        if (!(m31795b instanceof Collection) || !m31795b.isEmpty()) {
            for (String str2 : m31795b) {
                if (C7234l.m30613a(m30976e, C7312a.m30976e(str2))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: a */
    public final List<String> mo25800a(X509Certificate x509Certificate) {
        List<String> m30502D;
        C7234l.m30617e(x509Certificate, "certificate");
        m30502D = C7151t.m30502D(m31795b(x509Certificate, 7), m31795b(x509Certificate, 2));
        return m30502D;
    }

    /* renamed from: c */
    public final boolean mo25801c(String str, X509Certificate x509Certificate) {
        C7234l.m30617e(str, "host");
        C7234l.m30617e(x509Certificate, "certificate");
        return C7313b.m31004f(str) ? m31798f(str, x509Certificate) : m31797e(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        C7234l.m30617e(str, "host");
        C7234l.m30617e(sSLSession, C6520d.f24340aw);
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
            return mo25801c(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
