package com.amap.api.p213a.p214a;

import android.content.Context;

/* renamed from: com.amap.api.a.a.js */
/* loaded from: classes.dex */
public class StatisticsHeaderDataStrategy extends UpdateDataStrategy {

    /* renamed from: a */
    public static int f10374a = 13;

    /* renamed from: b */
    public static int f10375b = 6;

    /* renamed from: e */
    private Context f10376e;

    public StatisticsHeaderDataStrategy(Context context, UpdateDataStrategy juVar) {
        super(juVar);
        this.f10376e = context;
    }

    @Override // com.amap.api.p213a.p214a.UpdateDataStrategy
    /* renamed from: a */
    protected byte[] mo14329a(byte[] bArr) {
        byte[] a = m14333a(this.f10376e);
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
    private byte[] m14333a(android.content.Context r6) {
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
            int r4 = com.amap.api.p213a.p214a.StatisticsHeaderDataStrategy.f10374a     // Catch: Throwable -> 0x0084
            r3.append(r4)     // Catch: Throwable -> 0x0084
            java.lang.String r4 = "."
            r3.append(r4)     // Catch: Throwable -> 0x0084
            int r4 = com.amap.api.p213a.p214a.StatisticsHeaderDataStrategy.f10375b     // Catch: Throwable -> 0x0084
            r3.append(r4)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = r3.toString()     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = "Android"
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p213a.p214a.DeviceInfo.m14981v(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p213a.p214a.DeviceInfo.m14990m(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p213a.p214a.DeviceInfo.m14995h(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = android.os.Build.MANUFACTURER     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = android.os.Build.MODEL     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = android.os.Build.DEVICE     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p213a.p214a.DeviceInfo.m14980w(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p213a.p214a.AppInfo.m15056c(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r3 = com.amap.api.p213a.p214a.AppInfo.m15055d(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r3)     // Catch: Throwable -> 0x0084
            java.lang.String r6 = com.amap.api.p213a.p214a.AppInfo.m15053f(r6)     // Catch: Throwable -> 0x0084
            com.amap.api.p213a.p214a.C2109gm.m14884a(r0, r6)     // Catch: Throwable -> 0x0084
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
            com.amap.api.p213a.p214a.SDKLogHandler.m14807c(r6, r1, r3)     // Catch: all -> 0x0082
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
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.StatisticsHeaderDataStrategy.m14333a(android.content.Context):byte[]");
    }
}
