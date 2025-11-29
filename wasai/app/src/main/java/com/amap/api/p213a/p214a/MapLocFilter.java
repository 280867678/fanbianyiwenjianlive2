package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.ki */
/* loaded from: classes.dex */
public final class MapLocFilter {

    /* renamed from: b */
    private static MapLocFilter f10414b;

    /* renamed from: c */
    private MapLocationModel f10416c = null;

    /* renamed from: d */
    private long f10417d = 0;

    /* renamed from: e */
    private long f10418e = 0;

    /* renamed from: a */
    long f10415a = 0;

    private MapLocFilter() {
    }

    /* renamed from: a */
    public static synchronized MapLocFilter m14293a() {
        MapLocFilter kiVar;
        synchronized (MapLocFilter.class) {
            if (f10414b == null) {
                f10414b = new MapLocFilter();
            }
            kiVar = f10414b;
        }
        return kiVar;
    }

    /* renamed from: b */
    public static MapLocationModel m14291b(MapLocationModel knVar) {
        return knVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e6, code lost:
        if ((r9 - r2) > com.tencent.imsdk.BaseConstants.DEFAULT_MSG_TIMEOUT) goto L_0x00e8;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.amap.api.p213a.p214a.MapLocationModel m14292a(com.amap.api.p213a.p214a.MapLocationModel r20) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.MapLocFilter.m14292a(com.amap.api.a.a.kn):com.amap.api.a.a.kn");
    }
}
