package com.efs.sdk.memoryinfo;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;

/* renamed from: com.efs.sdk.memoryinfo.b */
/* loaded from: classes.dex */
final class C4128b {

    /* renamed from: a */
    final EfsReporter f15339a;

    /* renamed from: b */
    boolean f15340b = false;
    final Context mContext;

    public C4128b(Context context, EfsReporter efsReporter) {
        this.mContext = context.getApplicationContext();
        this.f15339a = efsReporter;
    }

    /* renamed from: a */
    static /* synthetic */ void m17946a(C4128b c4128b, C4135e c4135e, String str) {
        C4133c c4133c = new C4133c(c4128b.mContext);
        EfsJSONLog efsJSONLog = new EfsJSONLog("memperf");
        efsJSONLog.put("w_pgid", str);
        efsJSONLog.put("crver", "0.0.2.umeng");
        efsJSONLog.put("k_st", c4133c.f15355bg);
        efsJSONLog.put("w_url", c4133c.activity);
        efsJSONLog.put("wl_tpss", Long.valueOf(c4133c.f15356n));
        efsJSONLog.put("wl_jpss", Long.valueOf(c4133c.f15357o));
        efsJSONLog.put("wl_npss", Long.valueOf(c4133c.f15358p));
        efsJSONLog.put("wl_heap", Long.valueOf(c4133c.f15359q));
        efsJSONLog.put("wf_heap_used_rate", Float.valueOf(c4133c.f15360r));
        efsJSONLog.put("wl_graphics", Long.valueOf(c4133c.f15361s));
        efsJSONLog.put("wl_vmsize", Long.valueOf(c4133c.f15362t));
        synchronized (C4135e.class) {
            if (c4135e.f15371C) {
                c4135e.mo14620a(efsJSONLog);
            } else {
                c4135e.f15370B.add(efsJSONLog);
            }
        }
    }
}
