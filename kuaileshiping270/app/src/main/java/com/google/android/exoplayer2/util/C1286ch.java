package com.google.android.exoplayer2.util;

import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.StatFs;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.ch */
/* loaded from: classes6.dex */
public final class C1286ch {
    public static void OooO(Map<String, String> map) {
        map.put("orientation", Integer.toString(C1856sg.OooO00o().OooO0OO.OooOOO0));
    }

    public static Map<String, String> OooO00o() {
        HashMap hashMap = new HashMap();
        OooO0O0(hashMap);
        OooO0OO(hashMap);
        OooO0o0(hashMap);
        OooO0oo(hashMap);
        OooO(hashMap);
        OooO0Oo(hashMap);
        OooO0o(hashMap);
        OooO0oO(hashMap);
        return hashMap;
    }

    public static void OooO0O0(Map<String, String> map) {
        try {
            map.put("mem.java.max", Long.toString(Runtime.getRuntime().maxMemory()));
        } catch (RuntimeException e) {
            C1779qa.OooO0Oo(6, "CrashParameterCollector", "Error retrieving max memory", e);
        }
    }

    public static void OooO0OO(Map<String, String> map) {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            map.put("mem.pss", Long.toString(memoryInfo.getTotalPss() * 1024));
        } catch (RuntimeException e) {
            C1779qa.OooO0Oo(6, "CrashParameterCollector", "Error retrieving pss memory", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
        if (r7 == 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
        if (r7 == 2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
        r10.put("mem.virt.max", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009e, code lost:
        r10.put("mem.virt", r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void OooO0Oo(java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1286ch.OooO0Oo(java.util.Map):void");
    }

    public static void OooO0o(Map<String, String> map) {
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

    public static void OooO0o0(Map<String, String> map) {
        map.put("application.state", Integer.toString(C1856sg.OooO00o().OooO.OooOo0o().OooO0Oo));
    }

    public static void OooO0oO(Map<String, String> map) {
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

    public static void OooO0oo(Map<String, String> map) {
        map.put("net.status", Integer.toString(C1856sg.OooO00o().OooO0O0.OoooO0().ordinal()));
    }
}
