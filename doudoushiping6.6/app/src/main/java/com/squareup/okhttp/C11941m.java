package com.squareup.okhttp;

import com.squareup.okhttp.internal.C11892i;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* renamed from: com.squareup.okhttp.m */
/* loaded from: classes5.dex */
public final class C11941m {

    /* renamed from: a */
    private final String f40633a;

    /* renamed from: b */
    private final List<Certificate> f40634b;

    /* renamed from: c */
    private final List<Certificate> f40635c;

    private C11941m(String str, List<Certificate> list, List<Certificate> list2) {
        this.f40633a = str;
        this.f40634b = list;
        this.f40635c = list2;
    }

    /* renamed from: a */
    public static C11941m m32085a(SSLSession sSLSession) {
        Certificate[] certificateArr;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite != null) {
            try {
                certificateArr = sSLSession.getPeerCertificates();
            } catch (SSLPeerUnverifiedException unused) {
                certificateArr = null;
            }
            List a = certificateArr != null ? C11892i.m32353a(certificateArr) : Collections.emptyList();
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            return new C11941m(cipherSuite, a, localCertificates != null ? C11892i.m32353a(localCertificates) : Collections.emptyList());
        }
        throw new IllegalStateException("cipherSuite == null");
    }

    /* renamed from: a */
    public static C11941m m32086a(String str, List<Certificate> list, List<Certificate> list2) {
        if (str != null) {
            return new C11941m(str, C11892i.m32355a(list), C11892i.m32355a(list2));
        }
        throw new IllegalArgumentException("cipherSuite == null");
    }

    /* renamed from: a */
    public String m32087a() {
        return this.f40633a;
    }

    /* renamed from: b */
    public List<Certificate> m32084b() {
        return this.f40634b;
    }

    /* renamed from: c */
    public Principal m32083c() {
        if (!this.f40634b.isEmpty()) {
            return ((X509Certificate) this.f40634b.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    /* renamed from: d */
    public List<Certificate> m32082d() {
        return this.f40635c;
    }

    /* renamed from: e */
    public Principal m32081e() {
        if (!this.f40635c.isEmpty()) {
            return ((X509Certificate) this.f40635c.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C11941m)) {
            return false;
        }
        C11941m mVar = (C11941m) obj;
        return this.f40633a.equals(mVar.f40633a) && this.f40634b.equals(mVar.f40634b) && this.f40635c.equals(mVar.f40635c);
    }

    public int hashCode() {
        return ((((527 + this.f40633a.hashCode()) * 31) + this.f40634b.hashCode()) * 31) + this.f40635c.hashCode();
    }
}
