package b.b.b;

import b.b.b.w.r;

/* loaded from: classes.dex */
public final class o extends l {

    /* renamed from: a  reason: collision with root package name */
    public final r<String, l> f2428a = new r<>();

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r4 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r3, b.b.b.l r4) {
        /*
            r2 = this;
            if (r4 != 0) goto L_0x0004
            b.b.b.n r4 = b.b.b.n.f2427a
        L_0x0004:
            b.b.b.w.r<java.lang.String, b.b.b.l> r0 = r2.f2428a
            if (r3 == 0) goto L_0x0012
            r1 = 1
            b.b.b.w.r$e r3 = r0.a(r3, r1)
            V r0 = r3.h
            r3.h = r4
            return
        L_0x0012:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "key == null"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.o.a(java.lang.String, b.b.b.l):void");
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof o) && ((o) obj).f2428a.equals(this.f2428a));
    }

    public int hashCode() {
        return this.f2428a.hashCode();
    }
}
