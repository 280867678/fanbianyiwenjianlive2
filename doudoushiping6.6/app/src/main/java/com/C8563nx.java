package com;

import arm.qm;
import arm.rj;
import com.xiaomi.mipush.sdk.C16737c;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: ۖۖۖۖۢۢۖۢۖۖۢۢۢۖۢۖۢۢۢۢۖۖۖۢۢۢۢۢۖۢ */
/* renamed from: com.nx */
/* loaded from: classes6.dex */
public final class C8563nx {

    /* renamed from: c */
    public static final C8563nx f27619c = new C8563nx(new LinkedHashSet(new ArrayList()), null);

    /* renamed from: a */
    public final Set<rj.a> f27620a;

    /* renamed from: b */
    public final AbstractC7610hu f27621b;

    public C8563nx(Set<rj.a> set, qm qmVar) {
        this.f27620a = set;
        this.f27621b = qmVar;
    }

    /* renamed from: a */
    public void m42140a(String str, List<Certificate> list) {
        List emptyList = Collections.emptyList();
        Iterator<rj.a> it2 = this.f27620a.iterator();
        if (it2.hasNext()) {
            it2.next();
            throw null;
        } else if (!emptyList.isEmpty()) {
            AbstractC7610hu huVar = this.f27621b;
            if (huVar != null) {
                list = huVar.mo43544a(list, str);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i);
                int size2 = emptyList.size();
                C3492bg bgVar = null;
                C3492bg bgVar2 = null;
                for (int i2 = 0; i2 < size2; i2++) {
                    C8562nw nwVar = (C8562nw) emptyList.get(i2);
                    if (nwVar.f27617b.equals("sha256/")) {
                        if (bgVar == null) {
                            bgVar = C3492bg.m60315of(x509Certificate.getPublicKey().getEncoded()).sha256();
                        }
                        if (nwVar.f27618c.equals(bgVar)) {
                            return;
                        }
                    } else if (nwVar.f27617b.equals("sha1/")) {
                        if (bgVar2 == null) {
                            bgVar2 = C3492bg.m60315of(x509Certificate.getPublicKey().getEncoded()).sha1();
                        }
                        if (nwVar.f27618c.equals(bgVar2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError();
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
                sb.append(m42139a(x509Certificate2));
                sb.append(": ");
                sb.append(x509Certificate2.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(C16737c.f52579I);
            int size4 = emptyList.size();
            for (int i4 = 0; i4 < size4; i4++) {
                sb.append("\n    ");
                sb.append((C8562nw) emptyList.get(i4));
            }
            throw new SSLPeerUnverifiedException(sb.toString());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8563nx) {
            C8563nx nxVar = (C8563nx) obj;
            if (C8600oh.m42078a(this.f27621b, nxVar.f27621b) && this.f27620a.equals(nxVar.f27620a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC7610hu huVar = this.f27621b;
        return this.f27620a.hashCode() + ((huVar != null ? huVar.hashCode() : 0) * 31);
    }

    /* renamed from: a */
    public static String m42139a(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            StringBuilder a = C7565hQ.m44562a("sha256/");
            a.append(C3492bg.m60315of(((X509Certificate) certificate).getPublicKey().getEncoded()).sha256().base64());
            return a.toString();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }
}
