package org.apache.http.conn.ssl;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import javax.naming.InvalidNameException;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.ldap.LdapName;
import javax.naming.ldap.Rdn;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.conn.util.DomainType;
import org.apache.http.conn.util.InetAddressUtils;
import org.apache.http.conn.util.PublicSuffixMatcher;

/* loaded from: classes3.dex */
public final class DefaultHostnameVerifier implements HostnameVerifier {

    /* renamed from: a */
    public final Log f42876a;

    /* renamed from: b */
    public final PublicSuffixMatcher f42877b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.apache.http.conn.ssl.DefaultHostnameVerifier$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C53091 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f42878a = new int[HostNameType.values().length];

        static {
            try {
                f42878a[HostNameType.IPv4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42878a[HostNameType.IPv6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum HostNameType {
        IPv4(7),
        IPv6(7),
        DNS(2);
        

        /* renamed from: e */
        public final int f42883e;

        HostNameType(int i) {
            this.f42883e = i;
        }
    }

    public DefaultHostnameVerifier(PublicSuffixMatcher publicSuffixMatcher) {
        this.f42876a = LogFactory.m2191c(DefaultHostnameVerifier.class);
        this.f42877b = publicSuffixMatcher;
    }

    /* renamed from: b */
    public static void m1799b(String str, List<SubjectName> list) throws SSLException {
        String c = m1798c(str);
        for (int i = 0; i < list.size(); i++) {
            SubjectName subjectName = list.get(i);
            if (subjectName.m1780a() == 7 && c.equals(m1798c(subjectName.m1779b()))) {
                return;
            }
        }
        throw new SSLPeerUnverifiedException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + list);
    }

    /* renamed from: c */
    public static String m1798c(String str) {
        if (str == null) {
            return str;
        }
        try {
            return InetAddress.getByName(str).getHostAddress();
        } catch (UnknownHostException unused) {
            return str;
        }
    }

    /* renamed from: a */
    public void m1805a(String str, X509Certificate x509Certificate) throws SSLException {
        HostNameType a = m1809a(str);
        List<SubjectName> a2 = m1802a(x509Certificate);
        if (a2 == null || a2.isEmpty()) {
            String b = m1801b(x509Certificate.getSubjectX500Principal().getName("RFC2253"));
            if (b != null) {
                m1807a(str, b, this.f42877b);
                return;
            }
            throw new SSLException("Certificate subject for <" + str + "> doesn't contain a common name and does not have alternative names");
        }
        int i = C53091.f42878a[a.ordinal()];
        if (i == 1) {
            m1804a(str, a2);
        } else if (i != 2) {
            m1803a(str, a2, this.f42877b);
        } else {
            m1799b(str, a2);
        }
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            m1805a(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
            return true;
        } catch (SSLException e) {
            if (this.f42876a.mo2133c()) {
                this.f42876a.mo2135b(e.getMessage(), e);
            }
            return false;
        }
    }

    public DefaultHostnameVerifier() {
        this(null);
    }

    /* renamed from: b */
    public static boolean m1800b(String str, String str2, PublicSuffixMatcher publicSuffixMatcher) {
        return m1806a(str, str2, publicSuffixMatcher, true);
    }

    /* renamed from: b */
    public static String m1801b(String str) throws SSLException {
        if (str == null) {
            return null;
        }
        try {
            List rdns = new LdapName(str).getRdns();
            for (int size = rdns.size() - 1; size >= 0; size--) {
                Attribute attribute = ((Rdn) rdns.get(size)).toAttributes().get("cn");
                if (attribute != null) {
                    try {
                        Object obj = attribute.get();
                        if (obj != null) {
                            return obj.toString();
                        }
                        continue;
                    } catch (NoSuchElementException | NamingException unused) {
                        continue;
                    }
                }
            }
            return null;
        } catch (InvalidNameException unused2) {
            throw new SSLException(str + " is not a valid X500 distinguished name");
        }
    }

    /* renamed from: a */
    public static void m1804a(String str, List<SubjectName> list) throws SSLException {
        for (int i = 0; i < list.size(); i++) {
            SubjectName subjectName = list.get(i);
            if (subjectName.m1780a() == 7 && str.equals(subjectName.m1779b())) {
                return;
            }
        }
        throw new SSLPeerUnverifiedException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + list);
    }

    /* renamed from: a */
    public static void m1803a(String str, List<SubjectName> list, PublicSuffixMatcher publicSuffixMatcher) throws SSLException {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        for (int i = 0; i < list.size(); i++) {
            SubjectName subjectName = list.get(i);
            if (subjectName.m1780a() == 2 && m1800b(lowerCase, subjectName.m1779b().toLowerCase(Locale.ROOT), publicSuffixMatcher)) {
                return;
            }
        }
        throw new SSLPeerUnverifiedException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + list);
    }

    /* renamed from: a */
    public static void m1807a(String str, String str2, PublicSuffixMatcher publicSuffixMatcher) throws SSLException {
        if (!m1800b(str.toLowerCase(Locale.ROOT), str2.toLowerCase(Locale.ROOT), publicSuffixMatcher)) {
            throw new SSLPeerUnverifiedException("Certificate for <" + str + "> doesn't match common name of the certificate subject: " + str2);
        }
    }

    /* renamed from: a */
    public static boolean m1808a(String str, String str2) {
        if (str2 != null && str.endsWith(str2)) {
            return str.length() == str2.length() || str.charAt((str.length() - str2.length()) - 1) == '.';
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m1806a(String str, String str2, PublicSuffixMatcher publicSuffixMatcher, boolean z) {
        if (publicSuffixMatcher != null && str.contains(".") && !m1808a(str, publicSuffixMatcher.m1767a(str2, DomainType.ICANN))) {
            return false;
        }
        int indexOf = str2.indexOf(42);
        if (indexOf == -1) {
            return str.equalsIgnoreCase(str2);
        }
        String substring = str2.substring(0, indexOf);
        String substring2 = str2.substring(indexOf + 1);
        if (!substring.isEmpty() && !str.startsWith(substring)) {
            return false;
        }
        if (substring2.isEmpty() || str.endsWith(substring2)) {
            return !z || !str.substring(substring.length(), str.length() - substring2.length()).contains(".");
        }
        return false;
    }

    /* renamed from: a */
    public static HostNameType m1809a(String str) {
        if (InetAddressUtils.m1776a(str)) {
            return HostNameType.IPv4;
        }
        if (str.startsWith("[") && str.endsWith("]")) {
            str = str.substring(1, str.length() - 1);
        }
        if (InetAddressUtils.m1775b(str)) {
            return HostNameType.IPv6;
        }
        return HostNameType.DNS;
    }

    /* renamed from: a */
    public static List<SubjectName> m1802a(X509Certificate x509Certificate) {
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                Integer num = list.size() >= 2 ? (Integer) list.get(0) : null;
                if (num != null && (num.intValue() == 2 || num.intValue() == 7)) {
                    Object obj = list.get(1);
                    if (obj instanceof String) {
                        arrayList.add(new SubjectName((String) obj, num.intValue()));
                    } else {
                        boolean z = obj instanceof byte[];
                    }
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }
}
