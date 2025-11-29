package com;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* compiled from: ۖۖۢۢۢۢۢۢۖۖۢۢۖۢۖۢۖۢۖۖۢۢۢۢۖۢۖۖۖۖ */
/* renamed from: com.ol */
/* loaded from: classes6.dex */
public final class C8604ol implements HostnameVerifier {

    /* renamed from: a */
    public static final C8604ol f27745a = new C8604ol();

    /* renamed from: a */
    public static List<String> m42045a(X509Certificate x509Certificate) {
        List<String> a = m42044a(x509Certificate, 7);
        List<String> a2 = m42044a(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(a2.size() + a.size());
        arrayList.addAll(a);
        arrayList.addAll(a2);
        return arrayList;
    }

    /* renamed from: a */
    public static List<String> m42044a(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (!(list == null || list.size() < 2 || (num = (Integer) list.get(0)) == null || num.intValue() != i || (str = (String) list.get(1)) == null)) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    /* renamed from: a */
    public boolean m42047a(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str + '.';
            }
            if (!str2.endsWith(".")) {
                str2 = str2 + '.';
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String substring = lowerCase.substring(1);
            if (!str.endsWith(substring)) {
                return false;
            }
            int length = str.length() - substring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ec, code lost:
        if (r0 >= r2.f27632b) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f2, code lost:
        if (r2.f27637g[r0] != ' ') goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f5, code lost:
        r1 = r2.f27637g;
        r3 = r2.f27634d;
        r0 = new java.lang.String(r1, r3, r2.f27635e - r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ac, code lost:
        r14 = com.C7565hQ.m44562a("Unexpected end of DN: ");
        r14.append(r2.f27631a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01be, code lost:
        throw new java.lang.IllegalStateException(r14.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e6, code lost:
        r0 = r0 + 1;
        r2.f27633c = r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m42046a(java.lang.String r13, java.security.cert.X509Certificate r14) {
        /*
            Method dump skipped, instructions count: 656
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8604ol.m42046a(java.lang.String, java.security.cert.X509Certificate):boolean");
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return m42046a(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
