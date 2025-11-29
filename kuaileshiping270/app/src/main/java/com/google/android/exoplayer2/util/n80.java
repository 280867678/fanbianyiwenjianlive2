package com.google.android.exoplayer2.util;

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

/* loaded from: classes6.dex */
public final class n80 implements HostnameVerifier {
    public static final n80 OooO00o = new n80();

    public static List<String> OooO00o(X509Certificate x509Certificate) {
        List<String> OooO0O0 = OooO0O0(x509Certificate, 7);
        List<String> OooO0O02 = OooO0O0(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(OooO0O0.size() + OooO0O02.size());
        arrayList.addAll(OooO0O0);
        arrayList.addAll(OooO0O02);
        return arrayList;
    }

    public static List<String> OooO0O0(X509Certificate x509Certificate, int i) {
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

    public boolean OooO0OO(String str, X509Certificate x509Certificate) {
        if (j60.Oooo0o0(str)) {
            return OooO0o(str, x509Certificate);
        }
        return OooO0o0(str, x509Certificate);
    }

    public boolean OooO0Oo(String str, String str2) {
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

    public final boolean OooO0o(String str, X509Certificate x509Certificate) {
        List<String> OooO0O0 = OooO0O0(x509Certificate, 7);
        int size = OooO0O0.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(OooO0O0.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean OooO0o0(String str, X509Certificate x509Certificate) {
        String lowerCase = str.toLowerCase(Locale.US);
        for (String str2 : OooO0O0(x509Certificate, 2)) {
            if (OooO0Oo(lowerCase, str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return OooO0OO(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
