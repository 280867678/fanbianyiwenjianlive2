package e;

import d.g.e;
import d.j.b.d;
import e.j;
import e.j0.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: e  reason: collision with root package name */
    public static final j[] f3372e;

    /* renamed from: f  reason: collision with root package name */
    public static final j[] f3373f;

    /* renamed from: g  reason: collision with root package name */
    public static final m f3374g;
    public static final m h = new m(false, false, null, null);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3375a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3376b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f3377c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f3378d;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f3379a;

        /* renamed from: b  reason: collision with root package name */
        public String[] f3380b;

        /* renamed from: c  reason: collision with root package name */
        public String[] f3381c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3382d;

        public a(m mVar) {
            d.d(mVar, "connectionSpec");
            this.f3379a = mVar.f3375a;
            this.f3380b = mVar.f3377c;
            this.f3381c = mVar.f3378d;
            this.f3382d = mVar.f3376b;
        }

        public a(boolean z) {
            this.f3379a = z;
        }

        public final m a() {
            return new m(this.f3379a, this.f3382d, this.f3380b, this.f3381c);
        }

        public final a b(String... strArr) {
            d.d(strArr, "cipherSuites");
            if (this.f3379a) {
                if (!(strArr.length == 0)) {
                    Object clone = strArr.clone();
                    if (clone != null) {
                        this.f3380b = (String[]) clone;
                        return this;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                }
                throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        public final a c(j... jVarArr) {
            d.d(jVarArr, "cipherSuites");
            if (this.f3379a) {
                ArrayList arrayList = new ArrayList(jVarArr.length);
                for (j jVar : jVarArr) {
                    arrayList.add(jVar.f3034a);
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    b((String[]) Arrays.copyOf(strArr, strArr.length));
                    return this;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        public final a d(boolean z) {
            if (this.f3379a) {
                this.f3382d = z;
                return this;
            }
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
        }

        public final a e(String... strArr) {
            d.d(strArr, "tlsVersions");
            if (this.f3379a) {
                if (!(strArr.length == 0)) {
                    Object clone = strArr.clone();
                    if (clone != null) {
                        this.f3381c = (String[]) clone;
                        return this;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                }
                throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }

        public final a f(i0... i0VarArr) {
            d.d(i0VarArr, "tlsVersions");
            if (this.f3379a) {
                ArrayList arrayList = new ArrayList(i0VarArr.length);
                for (i0 i0Var : i0VarArr) {
                    arrayList.add(i0Var.f3027b);
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    e((String[]) Arrays.copyOf(strArr, strArr.length));
                    return this;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }
    }

    static {
        j jVar = j.q;
        j jVar2 = j.r;
        j jVar3 = j.s;
        j jVar4 = j.k;
        j jVar5 = j.m;
        j jVar6 = j.l;
        j jVar7 = j.n;
        j jVar8 = j.p;
        j jVar9 = j.o;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9};
        f3372e = jVarArr;
        j[] jVarArr2 = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, j.i, j.j, j.f3033g, j.h, j.f3031e, j.f3032f, j.f3030d};
        f3373f = jVarArr2;
        a aVar = new a(true);
        aVar.c((j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        i0 i0Var = i0.TLS_1_3;
        i0 i0Var2 = i0.TLS_1_2;
        aVar.f(i0Var, i0Var2);
        aVar.d(true);
        aVar.a();
        a aVar2 = new a(true);
        aVar2.c((j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
        aVar2.f(i0Var, i0Var2);
        aVar2.d(true);
        f3374g = aVar2.a();
        a aVar3 = new a(true);
        aVar3.c((j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
        aVar3.f(i0Var, i0Var2, i0.TLS_1_1, i0.TLS_1_0);
        aVar3.d(true);
        aVar3.a();
    }

    public m(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.f3375a = z;
        this.f3376b = z2;
        this.f3377c = strArr;
        this.f3378d = strArr2;
    }

    public final List<j> a() {
        String[] strArr = this.f3377c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(j.t.b(str));
        }
        return e.k(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        d.d(sSLSocket, "socket");
        if (!this.f3375a) {
            return false;
        }
        String[] strArr = this.f3378d;
        if (strArr != null && !c.i(strArr, sSLSocket.getEnabledProtocols(), d.h.a.f2900b)) {
            return false;
        }
        String[] strArr2 = this.f3377c;
        if (strArr2 == null) {
            return true;
        }
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        j.b bVar = j.t;
        Comparator<String> comparator = j.f3028b;
        return c.i(strArr2, enabledCipherSuites, j.f3028b);
    }

    public final List<i0> c() {
        String[] strArr = this.f3378d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(i0.i.a(str));
        }
        return e.k(arrayList);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z = this.f3375a;
        m mVar = (m) obj;
        if (z != mVar.f3375a) {
            return false;
        }
        return !z || (Arrays.equals(this.f3377c, mVar.f3377c) && Arrays.equals(this.f3378d, mVar.f3378d) && this.f3376b == mVar.f3376b);
    }

    public int hashCode() {
        if (!this.f3375a) {
            return 17;
        }
        String[] strArr = this.f3377c;
        int i = 0;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f3378d;
        if (strArr2 != null) {
            i = Arrays.hashCode(strArr2);
        }
        return ((hashCode + i) * 31) + (!this.f3376b ? 1 : 0);
    }

    public String toString() {
        if (!this.f3375a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f3376b + ')';
    }
}
