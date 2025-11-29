package org.apache.http.conn.ssl;

import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.conn.util.InetAddressUtils;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public abstract class AbstractVerifier implements X509HostnameVerifier {

    /* renamed from: a */
    public static final String[] f42872a = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};

    /* renamed from: b */
    public final Log f42873b = LogFactory.m2191c(getClass());

    static {
        Arrays.sort(f42872a);
    }

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    /* renamed from: a */
    public final void mo1778a(String str, SSLSocket sSLSocket) throws IOException {
        Args.m475a(str, "Host");
        SSLSession session = sSLSocket.getSession();
        if (session == null) {
            sSLSocket.getInputStream().available();
            session = sSLSocket.getSession();
            if (session == null) {
                sSLSocket.startHandshake();
                session = sSLSocket.getSession();
            }
        }
        m1812a(str, (X509Certificate) session.getPeerCertificates()[0]);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            m1812a(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
            return true;
        } catch (SSLException e) {
            if (this.f42873b.mo2133c()) {
                this.f42873b.mo2135b(e.getMessage(), e);
            }
            return false;
        }
    }

    /* renamed from: a */
    public final void m1812a(String str, X509Certificate x509Certificate) throws SSLException {
        List<SubjectName> a = DefaultHostnameVerifier.m1802a(x509Certificate);
        ArrayList arrayList = new ArrayList();
        if (InetAddressUtils.m1776a(str) || InetAddressUtils.m1775b(str)) {
            for (SubjectName subjectName : a) {
                if (subjectName.m1780a() == 7) {
                    arrayList.add(subjectName.m1779b());
                }
            }
        } else {
            for (SubjectName subjectName2 : a) {
                if (subjectName2.m1780a() == 2) {
                    arrayList.add(subjectName2.m1779b());
                }
            }
        }
        String b = DefaultHostnameVerifier.m1801b(x509Certificate.getSubjectX500Principal().getName("RFC2253"));
        String[] strArr = null;
        String[] strArr2 = b != null ? new String[]{b} : null;
        if (!arrayList.isEmpty()) {
            strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        mo1777a(str, strArr2, strArr);
    }

    /* renamed from: a */
    public final void m1811a(String str, String[] strArr, String[] strArr2, boolean z) throws SSLException {
        List<String> list = null;
        String str2 = (strArr == null || strArr.length <= 0) ? null : strArr[0];
        if (strArr2 != null && strArr2.length > 0) {
            list = Arrays.asList(strArr2);
        }
        String c = InetAddressUtils.m1775b(str) ? DefaultHostnameVerifier.m1798c(str.toLowerCase(Locale.ROOT)) : str;
        if (list != null) {
            for (String str3 : list) {
                if (InetAddressUtils.m1775b(str3)) {
                    str3 = DefaultHostnameVerifier.m1798c(str3);
                }
                if (m1813a(c, str3, z)) {
                    return;
                }
            }
            throw new SSLException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + list);
        } else if (str2 != null) {
            if (!m1813a(c, InetAddressUtils.m1775b(str2) ? DefaultHostnameVerifier.m1798c(str2) : str2, z)) {
                throw new SSLException("Certificate for <" + str + "> doesn't match common name of the certificate subject: " + str2);
            }
        } else {
            throw new SSLException("Certificate subject for <" + str + "> doesn't contain a common name and does not have alternative names");
        }
    }

    /* renamed from: a */
    public static boolean m1813a(String str, String str2, boolean z) {
        boolean z2;
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        String lowerCase2 = str2.toLowerCase(Locale.ROOT);
        String[] split = lowerCase2.split("\\.");
        if (!(split.length >= 3 && split[0].endsWith("*") && (!z || m1810a(split)))) {
            return lowerCase.equals(lowerCase2);
        }
        String str3 = split[0];
        if (str3.length() > 1) {
            String substring = str3.substring(0, str3.length() - 1);
            z2 = lowerCase.startsWith(substring) && lowerCase.substring(substring.length()).endsWith(lowerCase2.substring(str3.length()));
        } else {
            z2 = lowerCase.endsWith(lowerCase2.substring(1));
        }
        if (z2) {
            return !z || m1814a(lowerCase) == m1814a(lowerCase2);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m1810a(String[] strArr) {
        return (strArr.length == 3 && strArr[2].length() == 2 && Arrays.binarySearch(f42872a, strArr[1]) >= 0) ? false : true;
    }

    /* renamed from: a */
    public static int m1814a(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '.') {
                i++;
            }
        }
        return i;
    }
}
