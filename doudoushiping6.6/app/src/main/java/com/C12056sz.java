package com;

import arm.eh;
import java.util.BitSet;

/* compiled from: ۢۖۖۢۖۢۢۖۢۢۢۖۢۢۖۢۖۢۢۢۖۖۖۖۖۖۢۖۖۖ */
/* renamed from: com.sz */
/* loaded from: classes6.dex */
public class C12056sz extends eh<BitSet> {
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
        if (r6.mo43586u() != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
        if (java.lang.Integer.parseInt(r1) != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
        r1 = false;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m31502a(com.C4682fX r6) {
        /*
            r5 = this;
            java.util.BitSet r0 = new java.util.BitSet
            r0.<init>()
            r6.mo43595j()
            com.gF r1 = r6.mo43601A()
            r2 = 0
        Ld:
            com.gF r3 = com.EnumC5175gF.END_ARRAY
            if (r1 == r3) goto L66
            int r3 = r1.ordinal()
            r4 = 5
            if (r3 == r4) goto L41
            r4 = 6
            if (r3 == r4) goto L3a
            r4 = 7
            if (r3 != r4) goto L23
            boolean r1 = r6.mo43588s()
            goto L4e
        L23:
            com.aW r6 = new com.aW
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Invalid bitset value type: "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L3a:
            int r1 = r6.mo43586u()
            if (r1 == 0) goto L4d
            goto L4b
        L41:
            java.lang.String r1 = r6.mo43582y()
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L5a
            if (r1 == 0) goto L4d
        L4b:
            r1 = 1
            goto L4e
        L4d:
            r1 = 0
        L4e:
            if (r1 == 0) goto L53
            r0.set(r2)
        L53:
            int r2 = r2 + 1
            com.gF r1 = r6.mo43601A()
            goto Ld
        L5a:
            com.aW r6 = new com.aW
            java.lang.String r0 = "Error: Expecting: bitset number value (1, 0), Found: "
            java.lang.String r0 = com.C7565hQ.m44560a(r0, r1)
            r6.<init>(r0)
            throw r6
        L66:
            r6.mo43593n()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C12056sz.m31502a(com.fX):java.lang.Object");
    }

    /* renamed from: a */
    public void m31501a(C7606hq hqVar, Object obj) {
        BitSet bitSet = (BitSet) obj;
        hqVar.mo43525k();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            hqVar.mo43526e(bitSet.get(i) ? 1L : 0L);
        }
        hqVar.mo43523m();
    }
}
