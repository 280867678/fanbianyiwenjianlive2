package com.amap.api.p215b.p216a;

import android.content.Context;

/* compiled from: StatisticsHeaderDataStrategy.java */
/* renamed from: com.amap.api.b.a.cb */
/* loaded from: classes.dex */
public class C2310cb extends AbstractC2312cd {

    /* renamed from: a */
    public static int f11210a = 13;

    /* renamed from: b */
    public static int f11211b = 6;

    /* renamed from: e */
    private Context f11212e;

    public C2310cb(Context context, AbstractC2312cd cdVar) {
        super(cdVar);
        this.f11212e = context;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2312cd
    /* renamed from: a */
    protected byte[] mo13339a(byte[] bArr) {
        byte[] a = m13343a(this.f11212e);
        byte[] bArr2 = new byte[a.length + bArr.length];
        System.arraycopy(a, 0, bArr2, 0, a.length);
        System.arraycopy(bArr, 0, bArr2, a.length, bArr.length);
        return bArr2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:7:0x0082
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private byte[] m13343a(android.content.Context r6) {
        /*
            r5 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 0
            byte[] r2 = new byte[r1]
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0084
            r3.<init>()     // Catch: Throwable -> 0x0084
            java.lang.String r4 = "1.2."
            r3.append(r4)     // Catch: Throwable -> 0x0084
            int r4 = com.amap.api.p215b.p216a.C2310cb.f11210a     // Catch: Throwable -> 0x0084
            r3.append(r4)     // Catch: Throwable -> 0x0084
            java.lang.String r4 = "."
            r3.append(r4)     // Catch: Throwable -> 0x0084
            int r4 = com.amap.api.p215b.p216a.C2310cb.f11211b     // Catch: Throwable -> 0x0084
            r3.append(r4)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = r3.toString()     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = "Android"
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p215b.p216a.C2357m.m13165v(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p215b.p216a.C2357m.m13174m(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p215b.p216a.C2357m.m13179h(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = android.os.Build.MANUFACTURER     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = android.os.Build.MODEL     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = android.os.Build.DEVICE     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p215b.p216a.C2357m.m13164w(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p215b.p216a.C2344j.m13232c(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p215b.p216a.C2344j.m13231d(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r6 = com.amap.api.p215b.p216a.C2344j.m13229f(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p215b.p216a.C2369s.m13087a(r0, r6)     // Catch: Throwable -> 0x0084
            r6 = 1
            byte[] r6 = new byte[r6]     // Catch: Throwable -> 0x0084
            r6[r1] = r1     // Catch: Throwable -> 0x0084
            r0.write(r6)     // Catch: Throwable -> 0x0084
            byte[] r2 = r0.toByteArray()     // Catch: Throwable -> 0x0084
            r0.close()     // Catch: Throwable -> 0x007d
            goto L_0x008f
        L_0x007d:
            r6 = move-exception
            r6.printStackTrace()
            goto L_0x008f
        L_0x0082:
            r6 = move-exception
            goto L_0x0090
        L_0x0084:
            r6 = move-exception
            java.lang.String r1 = "sm"
            java.lang.String r3 = "gh"
            com.amap.api.p215b.p216a.C2226ae.m13664c(r6, r1, r3)     // Catch: all -> 0x0082
            r0.close()     // Catch: Throwable -> 0x007d
        L_0x008f:
            return r2
        L_0x0090:
            r0.close()     // Catch: Throwable -> 0x0094
            goto L_0x0098
        L_0x0094:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0098:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.C2310cb.m13343a(android.content.Context):byte[]");
    }
}
