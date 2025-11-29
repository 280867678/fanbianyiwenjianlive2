package com.p232b;

import java.util.HashMap;

/* compiled from: CellAgeEstimator.java */
/* renamed from: com.b.bv */
/* loaded from: classes.dex */
public final class C2584bv {

    /* renamed from: a */
    private HashMap<Long, C2585bw> f12677a = new HashMap<>();

    /* renamed from: b */
    private long f12678b = 0;

    /* renamed from: a */
    private static long m12351a(int i, int i2) {
        return (i2 & 65535) | ((i & 65535) << 32);
    }

    /* renamed from: a */
    public final long m12350a(C2585bw bwVar) {
        long j;
        int i;
        int i2;
        if (bwVar == null || !bwVar.f12693o) {
            return 0L;
        }
        HashMap<Long, C2585bw> hashMap = this.f12677a;
        switch (bwVar.f12689k) {
            case 1:
            case 3:
            case 4:
                i2 = bwVar.f12681c;
                i = bwVar.f12682d;
                j = m12351a(i2, i);
                break;
            case 2:
                i2 = bwVar.f12686h;
                i = bwVar.f12687i;
                j = m12351a(i2, i);
                break;
            default:
                j = 0;
                break;
        }
        C2585bw bwVar2 = hashMap.get(Long.valueOf(j));
        if (bwVar2 == null) {
            bwVar.f12691m = C2613cu.m11989b();
            hashMap.put(Long.valueOf(j), bwVar);
            return 0L;
        } else if (bwVar2.f12688j != bwVar.f12688j) {
            bwVar.f12691m = C2613cu.m11989b();
            hashMap.put(Long.valueOf(j), bwVar);
            return 0L;
        } else {
            bwVar.f12691m = bwVar2.f12691m;
            hashMap.put(Long.valueOf(j), bwVar);
            return (C2613cu.m11989b() - bwVar2.f12691m) / 1000;
        }
    }

    /* renamed from: a */
    public final void m12352a() {
        this.f12677a.clear();
        this.f12678b = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0059 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12349a(java.util.ArrayList<? extends com.p232b.C2585bw> r13) {
        /*
            r12 = this;
            if (r13 == 0) goto L_0x008e
            long r0 = com.p232b.C2613cu.m11989b()
            long r2 = r12.f12678b
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0018
            long r2 = r0 - r2
            r6 = 60000(0xea60, double:2.9644E-319)
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 >= 0) goto L_0x0018
            return
        L_0x0018:
            java.util.HashMap<java.lang.Long, com.b.bw> r2 = r12.f12677a
            int r3 = r13.size()
            r6 = 0
            r7 = r4
            r4 = 0
        L_0x0021:
            if (r4 >= r3) goto L_0x005c
            java.lang.Object r5 = r13.get(r4)
            com.b.bw r5 = (com.p232b.C2585bw) r5
            boolean r9 = r5.f12693o
            if (r9 == 0) goto L_0x0059
            int r9 = r5.f12689k
            switch(r9) {
                case 1: goto L_0x0038;
                case 2: goto L_0x0033;
                case 3: goto L_0x0038;
                case 4: goto L_0x0038;
                default: goto L_0x0032;
            }
        L_0x0032:
            goto L_0x0040
        L_0x0033:
            int r7 = r5.f12686h
            int r8 = r5.f12687i
            goto L_0x003c
        L_0x0038:
            int r7 = r5.f12681c
            int r8 = r5.f12682d
        L_0x003c:
            long r7 = m12351a(r7, r8)
        L_0x0040:
            java.lang.Long r9 = java.lang.Long.valueOf(r7)
            java.lang.Object r9 = r2.get(r9)
            com.b.bw r9 = (com.p232b.C2585bw) r9
            if (r9 == 0) goto L_0x0059
            int r10 = r9.f12688j
            int r11 = r5.f12688j
            if (r10 != r11) goto L_0x0057
            long r9 = r9.f12691m
            r5.f12691m = r9
            goto L_0x0059
        L_0x0057:
            r5.f12691m = r0
        L_0x0059:
            int r4 = r4 + 1
            goto L_0x0021
        L_0x005c:
            r2.clear()
            int r3 = r13.size()
        L_0x0063:
            if (r6 >= r3) goto L_0x008c
            java.lang.Object r4 = r13.get(r6)
            com.b.bw r4 = (com.p232b.C2585bw) r4
            boolean r5 = r4.f12693o
            if (r5 == 0) goto L_0x0089
            int r5 = r4.f12689k
            switch(r5) {
                case 1: goto L_0x007a;
                case 2: goto L_0x0075;
                case 3: goto L_0x007a;
                case 4: goto L_0x007a;
                default: goto L_0x0074;
            }
        L_0x0074:
            goto L_0x0082
        L_0x0075:
            int r5 = r4.f12686h
            int r7 = r4.f12687i
            goto L_0x007e
        L_0x007a:
            int r5 = r4.f12681c
            int r7 = r4.f12682d
        L_0x007e:
            long r7 = m12351a(r5, r7)
        L_0x0082:
            java.lang.Long r5 = java.lang.Long.valueOf(r7)
            r2.put(r5, r4)
        L_0x0089:
            int r6 = r6 + 1
            goto L_0x0063
        L_0x008c:
            r12.f12678b = r0
        L_0x008e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2584bv.m12349a(java.util.ArrayList):void");
    }
}
