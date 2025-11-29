package com.efs.sdk.memoryinfo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.efs.sdk.memoryinfo.e */
/* loaded from: classes.dex */
public class C4135e {

    /* renamed from: B */
    final List<EfsJSONLog> f15370B = new ArrayList();

    /* renamed from: C */
    volatile boolean f15371C;

    /* renamed from: a */
    private final EfsReporter f15372a;

    public C4135e(final Context context, EfsReporter efsReporter) {
        this.f15372a = efsReporter;
        String uMId = UMUtils.getUMId(context);
        this.f15371C = !TextUtils.isEmpty(uMId);
        if (!this.f15371C) {
            ImprintHandler.getImprintService(context).registImprintCallback(C6448am.f24044g, new UMImprintChangeCallback() { // from class: com.efs.sdk.memoryinfo.e.1
                {
                    C4135e.this = this;
                }

                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public final void onImprintValueChanged(String str, String str2) {
                    try {
                        if (!C6448am.f24044g.equals(str)) {
                            return;
                        }
                        HashMap hashMap = new HashMap(1);
                        hashMap.put(UMCrash.KEY_HEADER_UMID, str2);
                        C4135e.this.f15372a.addPublicParams(hashMap);
                        synchronized (C4135e.class) {
                            C4135e.this.f15371C = true;
                        }
                        for (EfsJSONLog efsJSONLog : C4135e.this.f15370B) {
                            C4135e.this.mo14620a(efsJSONLog);
                        }
                        String str3 = "send cache:" + C4135e.this.f15370B.size();
                        if (C4127a.DEBUG) {
                            Log.d("MemoryCollect", str3);
                        }
                        C4135e.this.f15370B.clear();
                        ImprintHandler.getImprintService(context).unregistImprintCallback(C6448am.f24044g, this);
                    } catch (Throwable th) {
                        C4137f.m17954a("umid ", th);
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
    public final void mo14620a(EfsJSONLog efsJSONLog) {
        try {
            this.f15372a.send(efsJSONLog);
        } catch (Throwable th) {
            C4137f.m17954a("send", th);
        }
    }
}
