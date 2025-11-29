package com.efs.sdk.memoryinfo;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;

/* renamed from: com.efs.sdk.memoryinfo.b */
/* loaded from: classes.dex */
final class C4150b {

    /* renamed from: a */
    final EfsReporter f15351a;

    /* renamed from: b */
    boolean f15352b = false;
    final Context mContext;

    public C4150b(Context context, EfsReporter efsReporter) {
        this.mContext = context.getApplicationContext();
        this.f15351a = efsReporter;
    }

    /* renamed from: a */
    static /* synthetic */ void m12489a(C4150b c4150b, C4157e c4157e, String str) {
        C4155c c4155c = new C4155c(c4150b.mContext);
        EfsJSONLog efsJSONLog = new EfsJSONLog("memperf");
        efsJSONLog.put("w_pgid", str);
        efsJSONLog.put("crver", "0.0.2.umeng");
        efsJSONLog.put("k_st", c4155c.f15367bg);
        efsJSONLog.put("w_url", c4155c.activity);
        efsJSONLog.put("wl_tpss", Long.valueOf(c4155c.f15368n));
        efsJSONLog.put("wl_jpss", Long.valueOf(c4155c.f15369o));
        efsJSONLog.put("wl_npss", Long.valueOf(c4155c.f15370p));
        efsJSONLog.put("wl_heap", Long.valueOf(c4155c.f15371q));
        efsJSONLog.put("wf_heap_used_rate", Float.valueOf(c4155c.f15372r));
        efsJSONLog.put("wl_graphics", Long.valueOf(c4155c.f15373s));
        efsJSONLog.put("wl_vmsize", Long.valueOf(c4155c.f15374t));
        synchronized (C4157e.class) {
            if (c4157e.f15383C) {
                c4157e.m12488a(efsJSONLog);
            } else {
                c4157e.f15382B.add(efsJSONLog);
            }
        }
    }
}
