package com.flurry.sdk;

import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.StatFs;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.flurry.sdk.x */
/* loaded from: classes.dex */
public final class C1429x {
    /* renamed from: a */
    public static Map<String, String> m19286a() {
        HashMap hashMap = new HashMap();
        m19285a(hashMap);
        m19284b(hashMap);
        m19282d(hashMap);
        m19279g(hashMap);
        m19278h(hashMap);
        m19283c(hashMap);
        m19281e(hashMap);
        m19280f(hashMap);
        return hashMap;
    }

    /* renamed from: b */
    public static void m19284b(Map<String, String> map) {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            map.put("mem.pss", Long.toString(memoryInfo.getTotalPss() * 1024));
        } catch (RuntimeException e) {
            C1150cy.m19608a(6, "CrashParameterCollector", "Error retrieving pss memory", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6 A[Catch: all -> 0x00b7, IOException -> 0x00b9, FileNotFoundException -> 0x00bb, TryCatch #6 {FileNotFoundException -> 0x00bb, IOException -> 0x00b9, all -> 0x00b7, blocks: (B:5:0x0038, B:7:0x003e, B:9:0x0048, B:11:0x0058, B:14:0x005f, B:21:0x0074, B:24:0x007e, B:27:0x0088, B:35:0x009a, B:36:0x00a0, B:37:0x00a6, B:38:0x00ab), top: B:70:0x0038 }] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m19283c(java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.C1429x.m19283c(java.util.Map):void");
    }

    /* renamed from: d */
    public static void m19282d(Map<String, String> map) {
        map.put("application.state", Integer.toString(C1415n.m19299a().f3192i.m19297a().f3204d));
    }

    /* renamed from: e */
    public static void m19281e(Map<String, String> map) {
        long j;
        long j2;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        if (Build.VERSION.SDK_INT >= 18) {
            j = statFs.getBlockSizeLong();
        } else {
            j = statFs.getBlockSize();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            j2 = statFs.getAvailableBlocksLong();
        } else {
            j2 = statFs.getAvailableBlocks();
        }
        map.put("disk.size.free", Long.toString(j2 * j));
    }

    /* renamed from: f */
    public static void m19280f(Map<String, String> map) {
        long j;
        long j2;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        if (Build.VERSION.SDK_INT >= 18) {
            j = statFs.getBlockSizeLong();
        } else {
            j = statFs.getBlockSize();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            j2 = statFs.getBlockCountLong();
        } else {
            j2 = statFs.getBlockCount();
        }
        map.put("disk.size.total", Long.toString(j2 * j));
    }

    /* renamed from: g */
    public static void m19279g(Map<String, String> map) {
        map.put("net.status", Integer.toString(C1415n.m19299a().f3185b.getNetworkType().ordinal()));
    }

    /* renamed from: h */
    public static void m19278h(Map<String, String> map) {
        map.put("orientation", Integer.toString(C1415n.m19299a().f3186c.f2267a));
    }

    /* renamed from: a */
    public static void m19285a(Map<String, String> map) {
        try {
            map.put("mem.java.max", Long.toString(Runtime.getRuntime().maxMemory()));
        } catch (RuntimeException e) {
            C1150cy.m19608a(6, "CrashParameterCollector", "Error retrieving max memory", e);
        }
    }
}
