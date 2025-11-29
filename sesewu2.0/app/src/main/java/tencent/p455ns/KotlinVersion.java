package tencent.p455ns;

import tencent.p703vs.C5964j;

/* renamed from: tencent.ns.d */
/* loaded from: classes.dex */
public final class KotlinVersion implements Comparable<KotlinVersion> {

    /* renamed from: e */
    public static final KotlinVersion f15022e = new KotlinVersion(1, 6, 10);

    /* renamed from: a */
    public final int f15023a;

    /* renamed from: b */
    public final int f15024b;

    /* renamed from: c */
    public final int f15025c;

    /* renamed from: d */
    public final int f15026d;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0026, code lost:
        if ((r7 >= 0 && r7 < 256) != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public KotlinVersion(int r5, int r6, int r7) {
        /*
            r4 = this;
            r4.<init>()
            r4.f15023a = r5
            r4.f15024b = r6
            r4.f15025c = r7
            r0 = 256(0x100, float:3.59E-43)
            r1 = 1
            r2 = 0
            if (r5 < 0) goto L13
            if (r5 >= r0) goto L13
            r3 = r1
            goto L14
        L13:
            r3 = r2
        L14:
            if (r3 == 0) goto L29
            if (r6 < 0) goto L1c
            if (r6 >= r0) goto L1c
            r3 = r1
            goto L1d
        L1c:
            r3 = r2
        L1d:
            if (r3 == 0) goto L29
            if (r7 < 0) goto L25
            if (r7 >= r0) goto L25
            r0 = r1
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 == 0) goto L29
            goto L2a
        L29:
            r1 = r2
        L2a:
            if (r1 == 0) goto L35
            int r5 = r5 << 16
            int r6 = r6 << 8
            int r5 = r5 + r6
            int r5 = r5 + r7
            r4.f15026d = r5
            return
        L35:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Version components are out of range: "
            r0.append(r1)
            r0.append(r5)
            r5 = 46
            r0.append(r5)
            r0.append(r6)
            r0.append(r5)
            r0.append(r7)
            java.lang.String r5 = r0.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p455ns.KotlinVersion.<init>(int, int, int):void");
    }

    @Override // java.lang.Comparable
    public int compareTo(KotlinVersion dVar) {
        KotlinVersion dVar2 = dVar;
        C5964j.m2153e(dVar2, "other");
        return this.f15026d - dVar2.f15026d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        KotlinVersion dVar = obj instanceof KotlinVersion ? (KotlinVersion) obj : null;
        return dVar != null && this.f15026d == dVar.f15026d;
    }

    public int hashCode() {
        return this.f15026d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15023a);
        sb.append('.');
        sb.append(this.f15024b);
        sb.append('.');
        sb.append(this.f15025c);
        return sb.toString();
    }
}
