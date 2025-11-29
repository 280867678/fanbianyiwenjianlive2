package com;

import arm.pk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: ۖۢۢۢۖۢۖۖۖۖۢۖۖۢۢۖۢۢۢۢۢۖۖۖۖۢۖۖۢۢ */
/* renamed from: com.qi */
/* loaded from: classes6.dex */
public final class C11402qi {

    /* renamed from: e */
    public static final C8597oe[] f39036e = {C8597oe.f27710m, C8597oe.f27712o, C8597oe.f27711n, C8597oe.f27713p, C8597oe.f27715r, C8597oe.f27714q, C8597oe.f27706i, C8597oe.f27708k, C8597oe.f27707j, C8597oe.f27709l, C8597oe.f27704g, C8597oe.f27705h, C8597oe.f27702e, C8597oe.f27703f, C8597oe.f27701d};

    /* renamed from: f */
    public static final C11402qi f39037f;

    /* renamed from: g */
    public static final C11402qi f39038g;

    /* renamed from: a */
    public final boolean f39039a;

    /* renamed from: b */
    public final boolean f39040b;

    /* renamed from: c */
    public final String[] f39041c;

    /* renamed from: d */
    public final String[] f39042d;

    static {
        C11401qh qhVar = new C11401qh(true);
        C8597oe[] oeVarArr = f39036e;
        if (qhVar.f39032a) {
            String[] strArr = new String[oeVarArr.length];
            for (int i = 0; i < oeVarArr.length; i++) {
                strArr[i] = oeVarArr[i].f27716a;
            }
            qhVar.m33675a(strArr);
            qhVar.m33676a(EnumC8050lT.TLS_1_3, EnumC8050lT.TLS_1_2, EnumC8050lT.TLS_1_1, EnumC8050lT.TLS_1_0);
            if (qhVar.f39032a) {
                qhVar.f39035d = true;
                C11402qi qiVar = new C11402qi(qhVar);
                f39037f = qiVar;
                C11401qh qhVar2 = new C11401qh(qiVar);
                qhVar2.m33676a(EnumC8050lT.TLS_1_0);
                if (qhVar2.f39032a) {
                    qhVar2.f39035d = true;
                    new C11402qi(qhVar2);
                    f39038g = new C11402qi(new C11401qh(false));
                    return;
                }
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }

    public C11402qi(C11401qh qhVar) {
        this.f39039a = qhVar.f39032a;
        this.f39041c = qhVar.f39033b;
        this.f39042d = qhVar.f39034c;
        this.f39040b = qhVar.f39035d;
    }

    /* renamed from: a */
    public boolean m33673a(SSLSocket sSLSocket) {
        if (!this.f39039a) {
            return false;
        }
        String[] strArr = this.f39042d;
        if (strArr != null && !C8600oh.m42063b(C8600oh.f27724f, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f39041c;
        return strArr2 == null || C8600oh.m42063b(C8597oe.f27699b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C11402qi)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C11402qi qiVar = (C11402qi) obj;
        boolean z = this.f39039a;
        if (z != qiVar.f39039a) {
            return false;
        }
        return !z || (Arrays.equals(this.f39041c, qiVar.f39041c) && Arrays.equals(this.f39042d, qiVar.f39042d) && this.f39040b == qiVar.f39040b);
    }

    public int hashCode() {
        if (this.f39039a) {
            return ((((527 + Arrays.hashCode(this.f39041c)) * 31) + Arrays.hashCode(this.f39042d)) * 31) + (!this.f39040b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        String str;
        List list;
        if (!this.f39039a) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.f39041c;
        List<pk> list2 = null;
        String str2 = "[all enabled]";
        if (strArr != null) {
            if (strArr != null) {
                ArrayList arrayList = new ArrayList(strArr.length);
                for (String str3 : strArr) {
                    arrayList.add(C8597oe.m42084a(str3));
                }
                list = Collections.unmodifiableList(arrayList);
            } else {
                list = null;
            }
            str = list.toString();
        } else {
            str = str2;
        }
        String[] strArr2 = this.f39042d;
        if (strArr2 != null) {
            if (strArr2 != null) {
                list2 = EnumC8050lT.forJavaNames(strArr2);
            }
            str2 = list2.toString();
        }
        return "ConnectionSpec(cipherSuites=" + str + ", tlsVersions=" + str2 + ", supportsTlsExtensions=" + this.f39040b + ")";
    }
}
