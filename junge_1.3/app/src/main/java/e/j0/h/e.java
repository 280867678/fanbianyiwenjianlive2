package e.j0.h;

import d.j.b.d;
import e.e0;
import e.j0.c;
import f.h;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final h f3140a;

    /* renamed from: b  reason: collision with root package name */
    public static final h f3141b;

    static {
        h.a aVar = h.f3438f;
        f3140a = aVar.b("\"\\");
        f3141b = aVar.b("\t ,=");
    }

    public static final boolean a(e0 e0Var) {
        d.d(e0Var, "$this$promisesBody");
        if (d.a(e0Var.f2993b.f2977c, "HEAD")) {
            return false;
        }
        int i = e0Var.f2996e;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && c.j(e0Var) == -1 && !d.m.e.d("chunked", e0.y(e0Var, "Transfer-Encoding", null, 2), true)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x00f8, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00f8, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(f.e r18, java.util.List<e.i> r19) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.h.e.b(f.e, java.util.List):void");
    }

    public static final String c(f.e eVar) {
        long B = eVar.B(f3141b);
        if (B == -1) {
            B = eVar.f3436c;
        }
        if (B != 0) {
            return eVar.G(B);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ee, code lost:
        if (e.j0.c.f3043f.a(r2) == false) goto L_0x01f0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01f3, code lost:
        if (r9 != false) goto L_0x01f6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0208, code lost:
        if (okhttp3.internal.publicsuffix.PublicSuffixDatabase.f3548g.a(r7) == null) goto L_0x0240;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x024d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void d(e.p r29, e.x r30, e.w r31) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.h.e.d(e.p, e.x, e.w):void");
    }

    public static final boolean e(f.e eVar) {
        boolean z = false;
        while (!eVar.r()) {
            byte z2 = eVar.z(0L);
            if (z2 == 9 || z2 == 32) {
                eVar.w();
            } else if (z2 != 44) {
                break;
            } else {
                eVar.w();
                z = true;
            }
        }
        return z;
    }
}
