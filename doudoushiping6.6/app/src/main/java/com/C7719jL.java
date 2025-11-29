package com;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: ۢۖۖۢۢۖۖۖۢۢۖۢۖۖۖۢۢۖۖۖۢۖۢۖۖۢۢۖۖۢ */
/* renamed from: com.jL */
/* loaded from: classes6.dex */
public final class C7719jL implements AbstractC4375dO {

    /* renamed from: a */
    public final C4547eA f25662a;

    /* renamed from: b */
    public final boolean f25663b;

    /* renamed from: c */
    public C4377dQ f25664c;

    /* renamed from: d */
    public Object f25665d;

    public C7719jL(C4547eA eAVar, boolean z) {
        this.f25662a = eAVar;
        this.f25663b = z;
    }

    /* renamed from: a */
    public final C7660iZ m44016a(C4490dd ddVar) {
        C8563nx nxVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory = null;
        if (ddVar.f13103a.equals("https")) {
            C4547eA eAVar = this.f25662a;
            SSLSocketFactory sSLSocketFactory2 = eAVar.f13234m;
            HostnameVerifier hostnameVerifier2 = eAVar.f13236o;
            nxVar = eAVar.f13237p;
            sSLSocketFactory = sSLSocketFactory2;
            hostnameVerifier = hostnameVerifier2;
        } else {
            hostnameVerifier = null;
            nxVar = null;
        }
        String str = ddVar.f13106d;
        int i = ddVar.f13107e;
        C4547eA eAVar2 = this.f25662a;
        return new C7660iZ(str, i, eAVar2.f13241t, eAVar2.f13233l, sSLSocketFactory, hostnameVerifier, nxVar, eAVar2.f13238q, eAVar2.f13223b, eAVar2.f13224c, eAVar2.f13225d, eAVar2.f13229h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bb, code lost:
        if (r8.equals("HEAD") == false) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    @Override // com.AbstractC4375dO
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.C7952jb mo31155a(com.AbstractC4374dN r12) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C7719jL.mo31155a(com.dN):com.jb");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063 A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m44014a(java.io.IOException r3, boolean r4, com.C5177gH r5) {
        /*
            r2 = this;
            com.dQ r0 = r2.f25664c
            r0.m55979a(r3)
            com.eA r0 = r2.f25662a
            boolean r0 = r0.f13244w
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            if (r4 == 0) goto L11
            com.hr r5 = r5.f15412d
        L11:
            boolean r5 = r3 instanceof java.net.ProtocolException
            r0 = 1
            if (r5 == 0) goto L17
            goto L33
        L17:
            boolean r5 = r3 instanceof java.io.InterruptedIOException
            if (r5 == 0) goto L22
            boolean r3 = r3 instanceof java.net.SocketTimeoutException
            if (r3 == 0) goto L33
            if (r4 != 0) goto L33
            goto L35
        L22:
            boolean r4 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r4 == 0) goto L2f
            java.lang.Throwable r4 = r3.getCause()
            boolean r4 = r4 instanceof java.security.cert.CertificateException
            if (r4 == 0) goto L2f
            goto L33
        L2f:
            boolean r3 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r3 == 0) goto L35
        L33:
            r3 = 0
            goto L36
        L35:
            r3 = 1
        L36:
            if (r3 != 0) goto L39
            return r1
        L39:
            com.dQ r3 = r2.f25664c
            com.lf r4 = r3.f12826b
            if (r4 != 0) goto L5f
            com.de r3 = r3.f12829e
            boolean r4 = r3.m55559a()
            if (r4 != 0) goto L59
            boolean r4 = r3.m55558b()
            if (r4 != 0) goto L59
            java.util.List<arm.ok> r3 = r3.f13119i
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ r0
            if (r3 == 0) goto L57
            goto L59
        L57:
            r3 = 0
            goto L5a
        L59:
            r3 = 1
        L5a:
            if (r3 == 0) goto L5d
            goto L5f
        L5d:
            r3 = 0
            goto L60
        L5f:
            r3 = 1
        L60:
            if (r3 != 0) goto L63
            return r1
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C7719jL.m44014a(java.io.IOException, boolean, com.gH):boolean");
    }

    /* renamed from: a */
    public final boolean m44015a(C7952jb jbVar, C4490dd ddVar) {
        C4490dd ddVar2 = jbVar.f25983a.f15409a;
        return ddVar2.f13106d.equals(ddVar.f13106d) && ddVar2.f13107e == ddVar.f13107e && ddVar2.f13103a.equals(ddVar.f13103a);
    }
}
