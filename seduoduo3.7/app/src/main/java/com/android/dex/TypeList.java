package com.android.dex;

/* loaded from: classes.dex */
public final class TypeList implements Comparable<TypeList> {

    /* renamed from: a */
    public static final TypeList f9171a = new TypeList(null, Dex.f9100a);

    /* renamed from: b */
    public final Dex f9172b;

    /* renamed from: c */
    public final short[] f9173c;

    public TypeList(Dex dex, short[] sArr) {
        this.f9172b = dex;
        this.f9173c = sArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        return com.android.dex.util.Unsigned.m35146a(r5.f9173c.length, r6.f9173c.length);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(com.android.dex.TypeList r6) {
        /*
            r5 = this;
            r0 = 0
        L1:
            short[] r1 = r5.f9173c
            int r2 = r1.length
            if (r0 >= r2) goto L1d
            short[] r2 = r6.f9173c
            int r3 = r2.length
            if (r0 >= r3) goto L1d
            short r3 = r1[r0]
            short r4 = r2[r0]
            if (r3 == r4) goto L1a
            short r6 = r1[r0]
            short r0 = r2[r0]
            int r6 = com.android.dex.util.Unsigned.m35145a(r6, r0)
            return r6
        L1a:
            int r0 = r0 + 1
            goto L1
        L1d:
            short[] r0 = r5.f9173c
            int r0 = r0.length
            short[] r6 = r6.f9173c
            int r6 = r6.length
            int r6 = com.android.dex.util.Unsigned.m35146a(r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.dex.TypeList.compareTo(com.android.dex.TypeList):int");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        int length = this.f9173c.length;
        for (int i = 0; i < length; i++) {
            Dex dex = this.f9172b;
            sb.append(dex != null ? dex.m35187e().get(this.f9173c[i]) : Short.valueOf(this.f9173c[i]));
        }
        sb.append(")");
        return sb.toString();
    }
}
