package com.google.android.ads.z__;

/* renamed from: com.google.android.ads.z__.v */
/* loaded from: classes8.dex */
public class C1075v {
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m981a(android.content.Context r7, boolean r8) {
        /*
            r1 = 0
            com.google.android.ads.z__.d r2 = new com.google.android.ads.z__.d
            r2.<init>()
            java.lang.String r3 = r7.getPackageName()
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            java.util.List r0 = r0.getRunningAppProcesses()
            java.util.Iterator r4 = r0.iterator()
        L1a:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r4.next()
            android.app.ActivityManager$RunningAppProcessInfo r0 = (android.app.ActivityManager.RunningAppProcessInfo) r0
            if (r8 == 0) goto L30
            int r5 = android.os.Process.myPid()
            int r6 = r0.pid
            if (r5 == r6) goto L3a
        L30:
            if (r8 != 0) goto L1a
            java.lang.String r5 = r0.processName
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L1a
        L3a:
            int r3 = r0.importance
            r4 = 100
            if (r3 == r4) goto L46
            int r3 = r0.importance
            r4 = 200(0xc8, float:2.8E-43)
            if (r3 != r4) goto L47
        L46:
            r1 = 1
        L47:
            int r0 = r0.importance
            long r4 = (long) r0
            r2.f1150b = r4
        L4c:
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            r3 = 64
            int r0 = r0.nextInt(r3)
            int r0 = r0 + 1
            long r4 = (long) r0
            if (r1 == 0) goto L66
            r0 = 16
            long r0 = r0 | r4
        L5f:
            r2.f1149a = r0
            java.lang.String r0 = r2.toString()
            return r0
        L66:
            r0 = -17
            long r0 = r0 & r4
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.ads.z__.C1075v.m981a(android.content.Context, boolean):java.lang.String");
    }
}
