package e;

import d.j.b.c;
import f.g;
import java.io.Closeable;

/* loaded from: classes.dex */
public abstract class g0 implements Closeable {

    /* renamed from: b  reason: collision with root package name */
    public static final a f3013b = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }
    }

    public abstract z A();

    public abstract g B();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        e.j0.c.c(B());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.nio.charset.Charset y() {
        /*
            r8 = this;
            e.z r0 = r8.A()
            if (r0 == 0) goto L_0x0055
            java.nio.charset.Charset r1 = d.m.a.f2928a
            java.lang.String r2 = "charset"
            java.lang.String r3 = "name"
            d.j.b.d.d(r2, r3)
            java.lang.String[] r3 = r0.f3424b
            java.lang.String r4 = "$this$indices"
            d.j.b.d.d(r3, r4)
            d.k.c r4 = new d.k.c
            java.lang.String r5 = "$this$lastIndex"
            d.j.b.d.d(r3, r5)
            int r3 = r3.length
            int r3 = r3 + (-1)
            r5 = 0
            r4.<init>(r5, r3)
            r3 = 2
            d.k.a r3 = d.k.d.b(r4, r3)
            int r4 = r3.f2910b
            int r5 = r3.f2911c
            int r3 = r3.f2912d
            if (r3 < 0) goto L_0x0034
            if (r4 > r5) goto L_0x004b
            goto L_0x0036
        L_0x0034:
            if (r4 < r5) goto L_0x004b
        L_0x0036:
            java.lang.String[] r6 = r0.f3424b
            r6 = r6[r4]
            r7 = 1
            boolean r6 = d.m.e.d(r6, r2, r7)
            if (r6 == 0) goto L_0x0047
            java.lang.String[] r0 = r0.f3424b
            int r4 = r4 + r7
            r0 = r0[r4]
            goto L_0x004c
        L_0x0047:
            if (r4 == r5) goto L_0x004b
            int r4 = r4 + r3
            goto L_0x0036
        L_0x004b:
            r0 = 0
        L_0x004c:
            if (r0 == 0) goto L_0x0052
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r0)     // Catch: IllegalArgumentException -> 0x0052
        L_0x0052:
            if (r1 == 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            java.nio.charset.Charset r1 = d.m.a.f2928a
        L_0x0057:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.g0.y():java.nio.charset.Charset");
    }

    public abstract long z();
}
