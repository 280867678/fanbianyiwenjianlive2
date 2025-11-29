package com.efs.sdk.memoryinfo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.efs.sdk.memoryinfo.c */
/* loaded from: classes.dex */
public final class C4133c {
    final String activity;

    /* renamed from: bg */
    final String f15355bg;

    /* renamed from: n */
    final long f15356n;

    /* renamed from: o */
    final long f15357o;

    /* renamed from: p */
    final long f15358p;

    /* renamed from: q */
    final long f15359q;

    /* renamed from: r */
    final float f15360r;

    /* renamed from: s */
    final long f15361s;

    /* renamed from: t */
    final long f15362t;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4133c(Context context) {
        Debug.MemoryInfo[] processMemoryInfo;
        Debug.MemoryInfo memoryInfo = null;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()})) != null && processMemoryInfo.length > 0) {
                memoryInfo = processMemoryInfo[0];
            }
        } catch (Throwable unused) {
        }
        if (memoryInfo == null) {
            memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
        }
        this.f15355bg = UMMemoryMonitor.get().isForeground() ? "fg" : "bg";
        this.f15356n = memoryInfo.getTotalPss() * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.f15357o = memoryInfo.dalvikPss * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.f15358p = memoryInfo.nativePss * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.f15361s = C4137f.m17953a(memoryInfo) * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        long freeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        this.f15359q = freeMemory;
        long maxMemory = Runtime.getRuntime().maxMemory();
        if (maxMemory != 0) {
            this.f15360r = (((float) freeMemory) * 1.0f) / ((float) maxMemory);
        } else {
            this.f15360r = 1.0f;
        }
        this.f15362t = C4137f.m17952a() * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.activity = UMMemoryMonitor.get().getCurrentActivity();
    }
}
