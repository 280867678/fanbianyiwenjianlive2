package f.a;

import f.a.b0.b.b;
import f.a.b0.e.a.c;
import f.a.b0.e.a.d;

/* compiled from: Completable.java */
/* loaded from: classes2.dex */
public abstract class a implements c {
    public static a a(c... cVarArr) {
        b.a(cVarArr, "sources is null");
        if (cVarArr.length == 0) {
            return a();
        }
        if (cVarArr.length == 1) {
            return a(cVarArr[0]);
        }
        return f.a.e0.a.a(new f.a.b0.e.a.a(cVarArr, null));
    }

    public static a a() {
        return f.a.e0.a.a(f.a.b0.e.a.b.f14284a);
    }

    public static a a(Throwable th) {
        b.a(th, "error is null");
        return f.a.e0.a.a(new c(th));
    }

    public static a a(c cVar) {
        b.a(cVar, "source is null");
        if (cVar instanceof a) {
            return f.a.e0.a.a((a) cVar);
        }
        return f.a.e0.a.a(new d(cVar));
    }
}
