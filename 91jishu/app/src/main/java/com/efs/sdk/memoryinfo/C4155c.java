package com.efs.sdk.memoryinfo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.efs.sdk.memoryinfo.c */
/* loaded from: classes.dex */
public final class C4155c {
    final String activity;

    /* renamed from: bg */
    final String f15367bg;

    /* renamed from: n */
    final long f15368n;

    /* renamed from: o */
    final long f15369o;

    /* renamed from: p */
    final long f15370p;

    /* renamed from: q */
    final long f15371q;

    /* renamed from: r */
    final float f15372r;

    /* renamed from: s */
    final long f15373s;

    /* renamed from: t */
    final long f15374t;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4155c(Context context) {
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
        this.f15367bg = UMMemoryMonitor.get().isForeground() ? "fg" : "bg";
        this.f15368n = memoryInfo.getTotalPss() * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.f15369o = memoryInfo.dalvikPss * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.f15370p = memoryInfo.nativePss * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.f15373s = C4159f.m12482a(memoryInfo) * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        long freeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        this.f15371q = freeMemory;
        long maxMemory = Runtime.getRuntime().maxMemory();
        if (maxMemory != 0) {
            this.f15372r = (((float) freeMemory) * 1.0f) / ((float) maxMemory);
        } else {
            this.f15372r = 1.0f;
        }
        this.f15374t = C4159f.m12483a() * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.activity = UMMemoryMonitor.get().getCurrentActivity();
    }
}
