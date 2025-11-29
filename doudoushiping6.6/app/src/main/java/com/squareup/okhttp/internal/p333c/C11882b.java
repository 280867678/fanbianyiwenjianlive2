package com.squareup.okhttp.internal.p333c;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* renamed from: com.squareup.okhttp.internal.c.b */
/* loaded from: classes5.dex */
public final class C11882b implements HostnameVerifier {

    /* renamed from: a */
    public static final C11882b f40377a = new C11882b();

    /* renamed from: b */
    private static final Pattern f40378b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* renamed from: c */
    private static final int f40379c = 2;

    /* renamed from: d */
    private static final int f40380d = 7;

    private C11882b() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return m32396a(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m32396a(String str, X509Certificate x509Certificate) {
        return m32398a(str) ? m32394b(str, x509Certificate) : m32393c(str, x509Certificate);
    }

    /* renamed from: a */
    static boolean m32398a(String str) {
        return f40378b.matcher(str).matches();
    }

    /* renamed from: b */
    private boolean m32394b(String str, X509Certificate x509Certificate) {
        for (String str2 : m32395a(x509Certificate, 7)) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private boolean m32393c(String str, X509Certificate x509Certificate) {
        String a;
        String lowerCase = str.toLowerCase(Locale.US);
        boolean z = false;
        for (String str2 : m32395a(x509Certificate, 2)) {
            if (m32397a(lowerCase, str2)) {
                return true;
            }
            z = true;
        }
        if (z || (a = new C11881a(x509Certificate.getSubjectX500Principal()).m32404a("cn")) == null) {
            return false;
        }
        return m32397a(lowerCase, a);
    }

    /* renamed from: a */
    private List<String> m32395a(X509Certificate x509Certificate, int i) {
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
    public boolean m32397a(String str, String str2) {
        int i;
        int length;
        int length2;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        String lowerCase = str2.toLowerCase(Locale.US);
        if (!lowerCase.contains("*")) {
            return str.equals(lowerCase);
        }
        if (lowerCase.startsWith("*.") && str.regionMatches(0, lowerCase, 2, lowerCase.length() - 2)) {
            return true;
        }
        int indexOf = lowerCase.indexOf(42);
        return indexOf <= lowerCase.indexOf(46) && str.regionMatches(0, lowerCase, 0, indexOf) && str.indexOf(46, indexOf) >= (length2 = str.length() - (length = lowerCase.length() - (i = indexOf + 1))) && str.regionMatches(length2, lowerCase, i, length);
    }
}
