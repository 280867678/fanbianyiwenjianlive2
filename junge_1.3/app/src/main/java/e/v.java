package e;

import d.c;
import d.g.h;
import d.j.b.d;
import d.j.b.e;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final d.a f3398a;

    /* renamed from: b  reason: collision with root package name */
    public final i0 f3399b;

    /* renamed from: c  reason: collision with root package name */
    public final j f3400c;

    /* renamed from: d  reason: collision with root package name */
    public final List<Certificate> f3401d;

    /* loaded from: classes.dex */
    public static final class a extends e implements d.j.a.a<List<? extends Certificate>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ d.j.a.a f3402b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d.j.a.a aVar) {
            super(0);
            this.f3402b = aVar;
        }

        @Override // d.j.a.a
        public List<? extends Certificate> b() {
            try {
                return (List) this.f3402b.b();
            } catch (SSLPeerUnverifiedException unused) {
                return h.f2897b;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(i0 i0Var, j jVar, List<? extends Certificate> list, d.j.a.a<? extends List<? extends Certificate>> aVar) {
        d.d(i0Var, "tlsVersion");
        d.d(jVar, "cipherSuite");
        d.d(list, "localCertificates");
        d.d(aVar, "peerCertificatesFn");
        this.f3399b = i0Var;
        this.f3400c = jVar;
        this.f3401d = list;
        a aVar2 = new a(aVar);
        d.d(aVar2, "initializer");
        this.f3398a = new c(aVar2, null, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final e.v a(javax.net.ssl.SSLSession r5) {
        /*
            d.g.h r0 = d.g.h.f2897b
            java.lang.String r1 = "$this$handshake"
            d.j.b.d.d(r5, r1)
            java.lang.String r1 = r5.getCipherSuite()
            if (r1 == 0) goto L_0x0096
            int r2 = r1.hashCode()
            r3 = 1019404634(0x3cc2e15a, float:0.023789097)
            if (r2 == r3) goto L_0x0025
            r3 = 1208658923(0x480aabeb, float:141999.67)
            if (r2 == r3) goto L_0x001c
            goto L_0x002d
        L_0x001c:
            java.lang.String r2 = "SSL_NULL_WITH_NULL_NULL"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x008a
            goto L_0x002d
        L_0x0025:
            java.lang.String r2 = "TLS_NULL_WITH_NULL_NULL"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x008a
        L_0x002d:
            e.j$b r2 = e.j.t
            e.j r1 = r2.b(r1)
            java.lang.String r2 = r5.getProtocol()
            if (r2 == 0) goto L_0x007e
            java.lang.String r3 = "NONE"
            boolean r3 = d.j.b.d.a(r3, r2)
            if (r3 != 0) goto L_0x0076
            e.i0$a r3 = e.i0.i
            e.i0 r2 = r3.a(r2)
            java.security.cert.Certificate[] r3 = r5.getPeerCertificates()     // Catch: SSLPeerUnverifiedException -> 0x0059
            if (r3 == 0) goto L_0x0059
            int r4 = r3.length     // Catch: SSLPeerUnverifiedException -> 0x0059
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)     // Catch: SSLPeerUnverifiedException -> 0x0059
            java.security.cert.Certificate[] r3 = (java.security.cert.Certificate[]) r3     // Catch: SSLPeerUnverifiedException -> 0x0059
            java.util.List r3 = e.j0.c.k(r3)     // Catch: SSLPeerUnverifiedException -> 0x0059
            goto L_0x005a
        L_0x0059:
            r3 = r0
        L_0x005a:
            e.v r4 = new e.v
            java.security.cert.Certificate[] r5 = r5.getLocalCertificates()
            if (r5 == 0) goto L_0x006d
            int r0 = r5.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r0)
            java.security.cert.Certificate[] r5 = (java.security.cert.Certificate[]) r5
            java.util.List r0 = e.j0.c.k(r5)
        L_0x006d:
            e.u r5 = new e.u
            r5.<init>(r3)
            r4.<init>(r2, r1, r0, r5)
            return r4
        L_0x0076:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r0 = "tlsVersion == NONE"
            r5.<init>(r0)
            throw r5
        L_0x007e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "tlsVersion == null"
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L_0x008a:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r0 = "cipherSuite == "
            java.lang.String r0 = b.a.a.a.a.e(r0, r1)
            r5.<init>(r0)
            throw r5
        L_0x0096:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "cipherSuite == null"
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: e.v.a(javax.net.ssl.SSLSession):e.v");
    }

    public final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        d.c(type, "type");
        return type;
    }

    public final List<Certificate> c() {
        return (List) this.f3398a.getValue();
    }

    public boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (vVar.f3399b == this.f3399b && d.a(vVar.f3400c, this.f3400c) && d.a(vVar.c(), c()) && d.a(vVar.f3401d, this.f3401d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f3400c.hashCode();
        int hashCode2 = c().hashCode();
        return this.f3401d.hashCode() + ((hashCode2 + ((hashCode + ((this.f3399b.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public String toString() {
        List<Certificate> c2 = c();
        ArrayList arrayList = new ArrayList(b.b.a.a.a.l(c2, 10));
        for (Certificate certificate : c2) {
            arrayList.add(b(certificate));
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{");
        sb.append("tlsVersion=");
        sb.append(this.f3399b);
        sb.append(' ');
        sb.append("cipherSuite=");
        sb.append(this.f3400c);
        sb.append(' ');
        sb.append("peerCertificates=");
        sb.append(obj);
        sb.append(' ');
        sb.append("localCertificates=");
        List<Certificate> list = this.f3401d;
        ArrayList arrayList2 = new ArrayList(b.b.a.a.a.l(list, 10));
        for (Certificate certificate2 : list) {
            arrayList2.add(b(certificate2));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
