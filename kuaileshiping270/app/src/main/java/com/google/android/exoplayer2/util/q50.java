package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* loaded from: classes5.dex */
public final class q50 {
    public final e60 OooO00o;
    public final f50 OooO0O0;
    public final List<Certificate> OooO0OO;
    public final List<Certificate> OooO0Oo;

    public q50(e60 e60Var, f50 f50Var, List<Certificate> list, List<Certificate> list2) {
        this.OooO00o = e60Var;
        this.OooO0O0 = f50Var;
        this.OooO0OO = list;
        this.OooO0Oo = list2;
    }

    public static q50 OooO0O0(SSLSession sSLSession) throws IOException {
        Certificate[] certificateArr;
        List list;
        List list2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        } else if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            f50 OooO00o = f50.OooO00o(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            } else if (!HlsPlaylistParser.METHOD_NONE.equals(protocol)) {
                e60 OooO00o2 = e60.OooO00o(protocol);
                try {
                    certificateArr = sSLSession.getPeerCertificates();
                } catch (SSLPeerUnverifiedException unused) {
                    certificateArr = null;
                }
                if (certificateArr != null) {
                    list = j60.OooOo00(certificateArr);
                } else {
                    list = Collections.emptyList();
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    list2 = j60.OooOo00(localCertificates);
                } else {
                    list2 = Collections.emptyList();
                }
                return new q50(OooO00o2, OooO00o, list, list2);
            } else {
                throw new IOException("tlsVersion == NONE");
            }
        } else {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
    }

    public static q50 OooO0OO(e60 e60Var, f50 f50Var, List<Certificate> list, List<Certificate> list2) {
        if (e60Var == null) {
            throw new NullPointerException("tlsVersion == null");
        } else if (f50Var != null) {
            return new q50(e60Var, f50Var, j60.OooOOoo(list), j60.OooOOoo(list2));
        } else {
            throw new NullPointerException("cipherSuite == null");
        }
    }

    public f50 OooO00o() {
        return this.OooO0O0;
    }

    public List<Certificate> OooO0Oo() {
        return this.OooO0Oo;
    }

    public List<Certificate> OooO0o() {
        return this.OooO0OO;
    }

    public final List<String> OooO0o0(List<Certificate> list) {
        ArrayList arrayList = new ArrayList();
        for (Certificate certificate : list) {
            if (certificate instanceof X509Certificate) {
                arrayList.add(String.valueOf(((X509Certificate) certificate).getSubjectDN()));
            } else {
                arrayList.add(certificate.getType());
            }
        }
        return arrayList;
    }

    public e60 OooO0oO() {
        return this.OooO00o;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof q50)) {
            return false;
        }
        q50 q50Var = (q50) obj;
        return this.OooO00o.equals(q50Var.OooO00o) && this.OooO0O0.equals(q50Var.OooO0O0) && this.OooO0OO.equals(q50Var.OooO0OO) && this.OooO0Oo.equals(q50Var.OooO0Oo);
    }

    public int hashCode() {
        return ((((((527 + this.OooO00o.hashCode()) * 31) + this.OooO0O0.hashCode()) * 31) + this.OooO0OO.hashCode()) * 31) + this.OooO0Oo.hashCode();
    }

    public String toString() {
        return "Handshake{tlsVersion=" + this.OooO00o + " cipherSuite=" + this.OooO0O0 + " peerCertificates=" + OooO0o0(this.OooO0OO) + " localCertificates=" + OooO0o0(this.OooO0Oo) + '}';
    }
}
