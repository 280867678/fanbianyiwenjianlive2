package com;

import arm.uj;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: ۢۢۖۖۖۢۢۖۖۖۢۢۖۖۢۖۖۢۢۢۢۢۖۢۢۖۖۢۖۖ */
/* renamed from: com.tM */
/* loaded from: classes6.dex */
public final class C12070tM {

    /* renamed from: a */
    public final List<uj> f40984a;

    /* renamed from: b */
    public int f40985b = 0;

    /* renamed from: c */
    public boolean f40986c;

    /* renamed from: d */
    public boolean f40987d;

    public C12070tM(List<uj> list) {
        this.f40984a = list;
    }

    /* renamed from: a */
    public C11402qi m31478a(SSLSocket sSLSocket) {
        C11402qi qiVar;
        boolean z;
        int i = this.f40985b;
        int size = this.f40984a.size();
        while (true) {
            if (i >= size) {
                qiVar = null;
                break;
            }
            qiVar = (C11402qi) this.f40984a.get(i);
            if (qiVar.m33673a(sSLSocket)) {
                this.f40985b = i + 1;
                break;
            }
            i++;
        }
        if (qiVar != null) {
            int i2 = this.f40985b;
            while (true) {
                if (i2 >= this.f40984a.size()) {
                    z = false;
                    break;
                } else if (this.f40984a.get(i2).m33673a(sSLSocket)) {
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            this.f40986c = z;
            AbstractC4656ey eyVar = AbstractC4656ey.f13552a;
            boolean z2 = this.f40987d;
            if (((C4657ez) eyVar) != null) {
                String[] a = qiVar.f39041c != null ? C8600oh.m42069a(C8597oe.f27699b, sSLSocket.getEnabledCipherSuites(), qiVar.f39041c) : sSLSocket.getEnabledCipherSuites();
                String[] a2 = qiVar.f39042d != null ? C8600oh.m42069a(C8600oh.f27724f, sSLSocket.getEnabledProtocols(), qiVar.f39042d) : sSLSocket.getEnabledProtocols();
                String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
                int a3 = C8600oh.m42070a(C8597oe.f27699b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
                if (z2 && a3 != -1) {
                    String str = supportedCipherSuites[a3];
                    int length = a.length + 1;
                    String[] strArr = new String[length];
                    System.arraycopy(a, 0, strArr, 0, a.length);
                    strArr[length - 1] = str;
                    a = strArr;
                }
                C11401qh qhVar = new C11401qh(qiVar);
                qhVar.m33675a(a);
                qhVar.m33674b(a2);
                C11402qi qiVar2 = new C11402qi(qhVar);
                String[] strArr2 = qiVar2.f39042d;
                if (strArr2 != null) {
                    sSLSocket.setEnabledProtocols(strArr2);
                }
                String[] strArr3 = qiVar2.f39041c;
                if (strArr3 != null) {
                    sSLSocket.setEnabledCipherSuites(strArr3);
                }
                return qiVar;
            }
            throw null;
        }
        StringBuilder a4 = C7565hQ.m44562a("Unable to find acceptable protocols. isFallback=");
        a4.append(this.f40987d);
        a4.append(", modes=");
        a4.append(this.f40984a);
        a4.append(", supported protocols=");
        a4.append(Arrays.toString(sSLSocket.getEnabledProtocols()));
        throw new UnknownServiceException(a4.toString());
    }
}
