package com.efs.sdk.memoryinfo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.efs.sdk.memoryinfo.e */
/* loaded from: classes.dex */
public class C4157e {

    /* renamed from: B */
    final List<EfsJSONLog> f15382B = new ArrayList();

    /* renamed from: C */
    volatile boolean f15383C;

    /* renamed from: a */
    private final EfsReporter f15384a;

    public C4157e(final Context context, EfsReporter efsReporter) {
        this.f15384a = efsReporter;
        String uMId = UMUtils.getUMId(context);
        this.f15383C = !TextUtils.isEmpty(uMId);
        if (!this.f15383C) {
            ImprintHandler.getImprintService(context).registImprintCallback(C6475am.f26205g, new UMImprintChangeCallback() { // from class: com.efs.sdk.memoryinfo.e.1
                {
                    C4157e.this = this;
                }

                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public final void onImprintValueChanged(String str, String str2) {
                    try {
                        if (!C6475am.f26205g.equals(str)) {
                            return;
                        }
                        HashMap hashMap = new HashMap(1);
                        hashMap.put(UMCrash.KEY_HEADER_UMID, str2);
                        C4157e.this.f15384a.addPublicParams(hashMap);
                        synchronized (C4157e.class) {
                            C4157e.this.f15383C = true;
                        }
                        for (EfsJSONLog efsJSONLog : C4157e.this.f15382B) {
                            C4157e.this.m12488a(efsJSONLog);
                        }
                        String str3 = "send cache:" + C4157e.this.f15382B.size();
                        if (C4149a.DEBUG) {
                            Log.d("MemoryCollect", str3);
                        }
                        C4157e.this.f15382B.clear();
                        ImprintHandler.getImprintService(context).unregistImprintCallback(C6475am.f26205g, this);
                    } catch (Throwable th) {
                        C4159f.m12481a("umid ", th);
                    }
                }
            });
            return;
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put(UMCrash.KEY_HEADER_UMID, uMId);
        efsReporter.addPublicParams(hashMap);
    }

    /* renamed from: a */
    public final void m12488a(EfsJSONLog efsJSONLog) {
        try {
            this.f15384a.send(efsJSONLog);
        } catch (Throwable th) {
            C4159f.m12481a("send", th);
        }
    }
}
