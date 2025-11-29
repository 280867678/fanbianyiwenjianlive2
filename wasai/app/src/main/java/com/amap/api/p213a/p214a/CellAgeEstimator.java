package com.amap.api.p213a.p214a;

import java.util.HashMap;

/* renamed from: com.amap.api.a.a.ks */
/* loaded from: classes.dex */
public final class CellAgeEstimator {

    /* renamed from: a */
    private HashMap<Long, Cgi> f10480a = new HashMap<>();

    /* renamed from: b */
    private long f10481b = 0;

    /* renamed from: a */
    private static long m14240a(int i, int i2) {
        return (i2 & 65535) | ((i & 65535) << 32);
    }

    /* renamed from: a */
    public final long m14239a(Cgi ktVar) {
        long j;
        int i;
        int i2;
        if (ktVar == null || !ktVar.f10496o) {
            return 0L;
        }
        HashMap<Long, Cgi> hashMap = this.f10480a;
        switch (ktVar.f10492k) {
            case 1:
            case 3:
            case 4:
                i2 = ktVar.m14237a();
                i = ktVar.m14236b();
                j = m14240a(i2, i);
                break;
            case 2:
                i2 = ktVar.m14235c();
                i = ktVar.m14234d();
                j = m14240a(i2, i);
                break;
            default:
                j = 0;
                break;
        }
        Cgi ktVar2 = hashMap.get(Long.valueOf(j));
        if (ktVar2 == null) {
            ktVar.f10494m = C2187le.m14097b();
            hashMap.put(Long.valueOf(j), ktVar);
            return 0L;
        } else if (ktVar2.m14233e() != ktVar.m14233e()) {
            ktVar.f10494m = C2187le.m14097b();
            hashMap.put(Long.valueOf(j), ktVar);
            return 0L;
        } else {
            ktVar.f10494m = ktVar2.f10494m;
            hashMap.put(Long.valueOf(j), ktVar);
            return (C2187le.m14097b() - ktVar2.f10494m) / 1000;
        }
    }

    /* renamed from: a */
    public final void m14241a() {
        this.f10480a.clear();
        this.f10481b = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005d A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m14238a(java.util.ArrayList<? extends com.amap.api.p213a.p214a.Cgi> r13) {
        /*
            r12 = this;
            if (r13 == 0) goto L_0x009a
            long r0 = com.amap.api.p213a.p214a.C2187le.m14097b()
            long r2 = r12.f10481b
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0018
            long r2 = r0 - r2
            r6 = 60000(0xea60, double:2.9644E-319)
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 >= 0) goto L_0x0018
            return
        L_0x0018:
            java.util.HashMap<java.lang.Long, com.amap.api.a.a.kt> r2 = r12.f10480a
            int r3 = r13.size()
            r6 = 0
            r7 = r4
            r4 = 0
        L_0x0021:
            if (r4 >= r3) goto L_0x0060
            java.lang.Object r5 = r13.get(r4)
            com.amap.api.a.a.kt r5 = (com.amap.api.p213a.p214a.Cgi) r5
            boolean r9 = r5.f10496o
            if (r9 == 0) goto L_0x005d
            int r9 = r5.f10492k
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
            int r7 = r5.f10489h
            int r8 = r5.f10490i
            goto L_0x003c
        L_0x0038:
            int r7 = r5.f10484c
            int r8 = r5.f10485d
        L_0x003c:
            long r7 = m14240a(r7, r8)
        L_0x0040:
            java.lang.Long r9 = java.lang.Long.valueOf(r7)
            java.lang.Object r9 = r2.get(r9)
            com.amap.api.a.a.kt r9 = (com.amap.api.p213a.p214a.Cgi) r9
            if (r9 == 0) goto L_0x005d
            int r10 = r9.m14233e()
            int r11 = r5.m14233e()
            if (r10 != r11) goto L_0x005b
            long r9 = r9.f10494m
            r5.f10494m = r9
            goto L_0x005d
        L_0x005b:
            r5.f10494m = r0
        L_0x005d:
            int r4 = r4 + 1
            goto L_0x0021
        L_0x0060:
            r2.clear()
            int r3 = r13.size()
        L_0x0067:
            if (r6 >= r3) goto L_0x0098
            java.lang.Object r4 = r13.get(r6)
            com.amap.api.a.a.kt r4 = (com.amap.api.p213a.p214a.Cgi) r4
            boolean r5 = r4.f10496o
            if (r5 == 0) goto L_0x0095
            int r5 = r4.f10492k
            switch(r5) {
                case 1: goto L_0x0082;
                case 2: goto L_0x0079;
                case 3: goto L_0x0082;
                case 4: goto L_0x0082;
                default: goto L_0x0078;
            }
        L_0x0078:
            goto L_0x008e
        L_0x0079:
            int r5 = r4.m14235c()
            int r7 = r4.m14234d()
            goto L_0x008a
        L_0x0082:
            int r5 = r4.m14237a()
            int r7 = r4.m14236b()
        L_0x008a:
            long r7 = m14240a(r5, r7)
        L_0x008e:
            java.lang.Long r5 = java.lang.Long.valueOf(r7)
            r2.put(r5, r4)
        L_0x0095:
            int r6 = r6 + 1
            goto L_0x0067
        L_0x0098:
            r12.f10481b = r0
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.CellAgeEstimator.m14238a(java.util.ArrayList):void");
    }
}
