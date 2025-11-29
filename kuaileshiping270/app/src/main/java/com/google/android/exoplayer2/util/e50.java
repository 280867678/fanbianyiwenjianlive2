package com.google.android.exoplayer2.util;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.ByteString;

/* loaded from: classes5.dex */
public final class e50 {
    public static final e50 OooO0OO = new OooO00o().OooO00o();
    public final Set<OooO0O0> OooO00o;
    @Nullable
    public final m80 OooO0O0;

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public final List<OooO0O0> OooO00o = new ArrayList();

        public e50 OooO00o() {
            return new e50(new LinkedHashSet(this.OooO00o), null);
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 {
        public final String OooO00o;
        public final String OooO0O0;
        public final String OooO0OO;
        public final ByteString OooO0Oo;

        public boolean OooO00o(String str) {
            if (!this.OooO00o.startsWith("*.")) {
                return str.equals(this.OooO0O0);
            }
            int indexOf = str.indexOf(46);
            if ((str.length() - indexOf) - 1 == this.OooO0O0.length()) {
                String str2 = this.OooO0O0;
                if (str.regionMatches(false, indexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof OooO0O0) {
                OooO0O0 oooO0O0 = (OooO0O0) obj;
                if (this.OooO00o.equals(oooO0O0.OooO00o) && this.OooO0OO.equals(oooO0O0.OooO0OO) && this.OooO0Oo.equals(oooO0O0.OooO0Oo)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.OooO00o.hashCode()) * 31) + this.OooO0OO.hashCode()) * 31) + this.OooO0Oo.hashCode();
        }

        public String toString() {
            return this.OooO0OO + this.OooO0Oo.base64();
        }
    }

    public e50(Set<OooO0O0> set, @Nullable m80 m80Var) {
        this.OooO00o = set;
        this.OooO0O0 = m80Var;
    }

    public static String OooO0OO(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + OooO0o0((X509Certificate) certificate).base64();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    public static ByteString OooO0Oo(X509Certificate x509Certificate) {
        return ByteString.m12of(x509Certificate.getPublicKey().getEncoded()).sha1();
    }

    public static ByteString OooO0o0(X509Certificate x509Certificate) {
        return ByteString.m12of(x509Certificate.getPublicKey().getEncoded()).sha256();
    }

    public void OooO00o(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<OooO0O0> OooO0O02 = OooO0O0(str);
        if (!OooO0O02.isEmpty()) {
            m80 m80Var = this.OooO0O0;
            if (m80Var != null) {
                list = m80Var.OooO00o(list, str);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i);
                int size2 = OooO0O02.size();
                ByteString byteString = null;
                ByteString byteString2 = null;
                for (int i2 = 0; i2 < size2; i2++) {
                    OooO0O0 oooO0O0 = OooO0O02.get(i2);
                    if (oooO0O0.OooO0OO.equals("sha256/")) {
                        if (byteString == null) {
                            byteString = OooO0o0(x509Certificate);
                        }
                        if (oooO0O0.OooO0Oo.equals(byteString)) {
                            return;
                        }
                    } else if (oooO0O0.OooO0OO.equals("sha1/")) {
                        if (byteString2 == null) {
                            byteString2 = OooO0Oo(x509Certificate);
                        }
                        if (oooO0O0.OooO0Oo.equals(byteString2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + oooO0O0.OooO0OO);
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Certificate pinning failure!");
            sb.append("\n  Peer certificate chain:");
            int size3 = list.size();
            for (int i3 = 0; i3 < size3; i3++) {
                X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
                sb.append("\n    ");
                sb.append(OooO0OO(x509Certificate2));
                sb.append(": ");
                sb.append(x509Certificate2.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            int size4 = OooO0O02.size();
            for (int i4 = 0; i4 < size4; i4++) {
                sb.append("\n    ");
                sb.append(OooO0O02.get(i4));
            }
            throw new SSLPeerUnverifiedException(sb.toString());
        }
    }

    public List<OooO0O0> OooO0O0(String str) {
        List<OooO0O0> emptyList = Collections.emptyList();
        for (OooO0O0 oooO0O0 : this.OooO00o) {
            if (oooO0O0.OooO00o(str)) {
                if (emptyList.isEmpty()) {
                    emptyList = new ArrayList<>();
                }
                emptyList.add(oooO0O0);
            }
        }
        return emptyList;
    }

    public e50 OooO0o(@Nullable m80 m80Var) {
        return Objects.equals(this.OooO0O0, m80Var) ? this : new e50(this.OooO00o, m80Var);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e50) {
            e50 e50Var = (e50) obj;
            if (Objects.equals(this.OooO0O0, e50Var.OooO0O0) && this.OooO00o.equals(e50Var.OooO00o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Objects.hashCode(this.OooO0O0) * 31) + this.OooO00o.hashCode();
    }
}
