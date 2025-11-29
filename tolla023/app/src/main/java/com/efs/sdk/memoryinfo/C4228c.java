package com.efs.sdk.memoryinfo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.efs.sdk.memoryinfo.c */
/* loaded from: classes.dex */
public final class C4228c {
    final String activity;

    /* renamed from: bg */
    final String f15540bg;

    /* renamed from: n */
    final long f15541n;

    /* renamed from: o */
    final long f15542o;

    /* renamed from: p */
    final long f15543p;

    /* renamed from: q */
    final long f15544q;

    /* renamed from: r */
    final float f15545r;

    /* renamed from: s */
    final long f15546s;

    /* renamed from: t */
    final long f15547t;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4228c(Context context) {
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
        this.f15540bg = UMMemoryMonitor.get().isForeground() ? "fg" : "bg";
        this.f15541n = memoryInfo.getTotalPss() * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.f15542o = memoryInfo.dalvikPss * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.f15543p = memoryInfo.nativePss * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.f15546s = C4232f.m13393a(memoryInfo) * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        long freeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        this.f15544q = freeMemory;
        long maxMemory = Runtime.getRuntime().maxMemory();
        if (maxMemory != 0) {
            this.f15545r = (((float) freeMemory) * 1.0f) / ((float) maxMemory);
        } else {
            this.f15545r = 1.0f;
        }
        this.f15547t = C4232f.m13394a() * IjkMediaMeta.AV_CH_SIDE_RIGHT;
        this.activity = UMMemoryMonitor.get().getCurrentActivity();
    }
}
