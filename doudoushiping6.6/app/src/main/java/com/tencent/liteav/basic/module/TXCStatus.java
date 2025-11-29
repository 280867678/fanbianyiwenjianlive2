package com.tencent.liteav.basic.module;

/* loaded from: classes5.dex */
public class TXCStatus {
    private static native double nativeStatusGetDoubleValue(String str, int i);

    private static native long nativeStatusGetIntValue(String str, int i);

    private static native String nativeStatusGetStrValue(String str, int i);

    private static native boolean nativeStatusSetDoubleValue(String str, int i, double d);

    private static native boolean nativeStatusSetIntValue(String str, int i, long j);

    private static native boolean nativeStatusSetStrValue(String str, int i, String str2);

    private static native void nativeStatusStartRecord(String str);

    private static native void nativeStatusStopRecord(String str);

    /* renamed from: a */
    public static void m29912a(String str) {
        nativeStatusStartRecord(str);
    }

    /* renamed from: b */
    public static void m29909b(String str) {
        nativeStatusStopRecord(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m29910a(java.lang.String r2, int r3, java.lang.Object r4) {
        /*
            r0 = 0
            if (r2 == 0) goto L67
            int r1 = r2.length()
            if (r1 != 0) goto La
            goto L67
        La:
            if (r4 != 0) goto Ld
            return r0
        Ld:
            r1 = 1001(0x3e9, float:1.403E-42)
            if (r3 == r1) goto L58
            r1 = 5001(0x1389, float:7.008E-42)
            if (r3 == r1) goto L58
            r1 = 5002(0x138a, float:7.009E-42)
            if (r3 == r1) goto L49
            switch(r3) {
                case 2001: goto L49;
                case 2002: goto L49;
                case 2003: goto L49;
                case 2004: goto L49;
                case 2005: goto L49;
                case 2006: goto L49;
                case 2007: goto L49;
                case 2008: goto L49;
                default: goto L1c;
            }
        L1c:
            switch(r3) {
                case 2010: goto L49;
                case 2011: goto L49;
                case 2012: goto L49;
                case 2013: goto L49;
                case 2014: goto L49;
                case 2015: goto L49;
                default: goto L1f;
            }
        L1f:
            switch(r3) {
                case 3001: goto L3e;
                case 3002: goto L49;
                case 3003: goto L58;
                default: goto L22;
            }
        L22:
            switch(r3) {
                case 4001: goto L58;
                case 4002: goto L49;
                case 4003: goto L49;
                case 4004: goto L49;
                default: goto L25;
            }
        L25:
            switch(r3) {
                case 6001: goto L49;
                case 6002: goto L58;
                case 6003: goto L49;
                case 6004: goto L49;
                case 6005: goto L49;
                case 6006: goto L49;
                case 6007: goto L49;
                case 6008: goto L49;
                case 6009: goto L49;
                default: goto L28;
            }
        L28:
            switch(r3) {
                case 7001: goto L2f;
                case 7002: goto L2f;
                case 7003: goto L2f;
                case 7004: goto L2f;
                case 7005: goto L2f;
                case 7006: goto L2f;
                case 7007: goto L2f;
                case 7008: goto L2f;
                case 7009: goto L2f;
                case 7010: goto L2f;
                case 7011: goto L2f;
                case 7012: goto L3e;
                case 7013: goto L2f;
                case 7014: goto L3e;
                case 7015: goto L3e;
                case 7016: goto L2f;
                case 7017: goto L2f;
                case 7018: goto L2f;
                case 7019: goto L3e;
                case 7020: goto L2f;
                default: goto L2b;
            }
        L2b:
            switch(r3) {
                case 7101: goto L2f;
                case 7102: goto L2f;
                case 7103: goto L2f;
                case 7104: goto L2f;
                case 7105: goto L2f;
                case 7106: goto L3e;
                case 7107: goto L2f;
                case 7108: goto L2f;
                case 7109: goto L2f;
                case 7110: goto L3e;
                case 7111: goto L2f;
                case 7112: goto L49;
                case 7113: goto L3e;
                case 7114: goto L3e;
                case 7115: goto L3e;
                case 7116: goto L2f;
                case 7117: goto L2f;
                case 7118: goto L2f;
                case 7119: goto L3e;
                default: goto L2e;
            }
        L2e:
            goto L67
        L2f:
            boolean r1 = r4 instanceof java.lang.Long
            if (r1 == 0) goto L67
            java.lang.Long r4 = (java.lang.Long) r4
            long r0 = r4.longValue()
            boolean r2 = nativeStatusSetIntValue(r2, r3, r0)
            return r2
        L3e:
            boolean r1 = r4 instanceof java.lang.String
            if (r1 == 0) goto L67
            java.lang.String r4 = (java.lang.String) r4
            boolean r2 = nativeStatusSetStrValue(r2, r3, r4)
            return r2
        L49:
            boolean r1 = r4 instanceof java.lang.Long
            if (r1 == 0) goto L67
            java.lang.Long r4 = (java.lang.Long) r4
            long r0 = r4.longValue()
            boolean r2 = nativeStatusSetIntValue(r2, r3, r0)
            return r2
        L58:
            boolean r1 = r4 instanceof java.lang.Double
            if (r1 == 0) goto L67
            java.lang.Double r4 = (java.lang.Double) r4
            double r0 = r4.doubleValue()
            boolean r2 = nativeStatusSetDoubleValue(r2, r3, r0)
            return r2
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.basic.module.TXCStatus.m29910a(java.lang.String, int, java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object m29911a(java.lang.String r2, int r3) {
        /*
            r0 = 0
            if (r2 == 0) goto L4c
            int r1 = r2.length()
            if (r1 != 0) goto La
            goto L4c
        La:
            r1 = 1001(0x3e9, float:1.403E-42)
            if (r3 == r1) goto L43
            r1 = 5001(0x1389, float:7.008E-42)
            if (r3 == r1) goto L43
            r1 = 5002(0x138a, float:7.009E-42)
            if (r3 == r1) goto L3a
            switch(r3) {
                case 2001: goto L3a;
                case 2002: goto L3a;
                case 2003: goto L3a;
                case 2004: goto L3a;
                case 2005: goto L3a;
                case 2006: goto L3a;
                case 2007: goto L3a;
                case 2008: goto L3a;
                default: goto L19;
            }
        L19:
            switch(r3) {
                case 2010: goto L3a;
                case 2011: goto L3a;
                case 2012: goto L3a;
                case 2013: goto L3a;
                case 2014: goto L3a;
                case 2015: goto L3a;
                default: goto L1c;
            }
        L1c:
            switch(r3) {
                case 3001: goto L35;
                case 3002: goto L3a;
                case 3003: goto L43;
                default: goto L1f;
            }
        L1f:
            switch(r3) {
                case 4001: goto L43;
                case 4002: goto L3a;
                case 4003: goto L3a;
                case 4004: goto L3a;
                default: goto L22;
            }
        L22:
            switch(r3) {
                case 6001: goto L3a;
                case 6002: goto L43;
                case 6003: goto L3a;
                case 6004: goto L3a;
                case 6005: goto L3a;
                case 6006: goto L3a;
                case 6007: goto L3a;
                case 6008: goto L3a;
                case 6009: goto L3a;
                default: goto L25;
            }
        L25:
            switch(r3) {
                case 7001: goto L2c;
                case 7002: goto L2c;
                case 7003: goto L2c;
                case 7004: goto L2c;
                case 7005: goto L2c;
                case 7006: goto L2c;
                case 7007: goto L2c;
                case 7008: goto L2c;
                case 7009: goto L2c;
                case 7010: goto L2c;
                case 7011: goto L2c;
                case 7012: goto L35;
                case 7013: goto L2c;
                case 7014: goto L35;
                case 7015: goto L35;
                case 7016: goto L2c;
                case 7017: goto L2c;
                case 7018: goto L2c;
                case 7019: goto L35;
                case 7020: goto L2c;
                default: goto L28;
            }
        L28:
            switch(r3) {
                case 7101: goto L2c;
                case 7102: goto L2c;
                case 7103: goto L2c;
                case 7104: goto L2c;
                case 7105: goto L2c;
                case 7106: goto L35;
                case 7107: goto L2c;
                case 7108: goto L2c;
                case 7109: goto L2c;
                case 7110: goto L35;
                case 7111: goto L2c;
                case 7112: goto L3a;
                case 7113: goto L35;
                case 7114: goto L35;
                case 7115: goto L35;
                case 7116: goto L2c;
                case 7117: goto L2c;
                case 7118: goto L2c;
                case 7119: goto L35;
                default: goto L2b;
            }
        L2b:
            return r0
        L2c:
            long r2 = nativeStatusGetIntValue(r2, r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            return r2
        L35:
            java.lang.String r2 = nativeStatusGetStrValue(r2, r3)
            return r2
        L3a:
            long r2 = nativeStatusGetIntValue(r2, r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            return r2
        L43:
            double r2 = nativeStatusGetDoubleValue(r2, r3)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            return r2
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.basic.module.TXCStatus.m29911a(java.lang.String, int):java.lang.Object");
    }

    /* renamed from: b */
    public static long m29908b(String str, int i) {
        Object a = m29911a(str, i);
        if (a == null || !(a instanceof Long)) {
            return 0L;
        }
        return ((Long) a).longValue();
    }

    /* renamed from: c */
    public static String m29907c(String str, int i) {
        Object a = m29911a(str, i);
        return (a == null || !(a instanceof String)) ? "" : (String) a;
    }

    /* renamed from: d */
    public static int m29906d(String str, int i) {
        Object a = m29911a(str, i);
        if (a == null || !(a instanceof Long)) {
            return 0;
        }
        return ((Long) a).intValue();
    }

    /* renamed from: e */
    public static double m29905e(String str, int i) {
        Object a = m29911a(str, i);
        if (a == null || !(a instanceof Double)) {
            return 0.0d;
        }
        return ((Double) a).doubleValue();
    }
}
