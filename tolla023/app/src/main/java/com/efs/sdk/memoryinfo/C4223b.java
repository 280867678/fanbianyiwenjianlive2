package com.efs.sdk.memoryinfo;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;

/* renamed from: com.efs.sdk.memoryinfo.b */
/* loaded from: classes.dex */
final class C4223b {

    /* renamed from: a */
    final EfsReporter f15524a;

    /* renamed from: b */
    boolean f15525b = false;
    final Context mContext;

    public C4223b(Context context, EfsReporter efsReporter) {
        this.mContext = context.getApplicationContext();
        this.f15524a = efsReporter;
    }

    /* renamed from: a */
    static /* synthetic */ void m13400a(C4223b c4223b, C4230e c4230e, String str) {
        C4228c c4228c = new C4228c(c4223b.mContext);
        EfsJSONLog efsJSONLog = new EfsJSONLog("memperf");
        efsJSONLog.put("w_pgid", str);
        efsJSONLog.put("crver", "0.0.2.umeng");
        efsJSONLog.put("k_st", c4228c.f15540bg);
        efsJSONLog.put("w_url", c4228c.activity);
        efsJSONLog.put("wl_tpss", Long.valueOf(c4228c.f15541n));
        efsJSONLog.put("wl_jpss", Long.valueOf(c4228c.f15542o));
        efsJSONLog.put("wl_npss", Long.valueOf(c4228c.f15543p));
        efsJSONLog.put("wl_heap", Long.valueOf(c4228c.f15544q));
        efsJSONLog.put("wf_heap_used_rate", Float.valueOf(c4228c.f15545r));
        efsJSONLog.put("wl_graphics", Long.valueOf(c4228c.f15546s));
        efsJSONLog.put("wl_vmsize", Long.valueOf(c4228c.f15547t));
        synchronized (C4230e.class) {
            if (c4230e.f15556C) {
                c4230e.m13399a(efsJSONLog);
            } else {
                c4230e.f15555B.add(efsJSONLog);
            }
        }
    }
}
