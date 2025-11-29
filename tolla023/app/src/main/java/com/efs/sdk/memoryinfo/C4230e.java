package com.efs.sdk.memoryinfo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.efs.sdk.memoryinfo.e */
/* loaded from: classes.dex */
public class C4230e {

    /* renamed from: B */
    final List<EfsJSONLog> f15555B = new ArrayList();

    /* renamed from: C */
    volatile boolean f15556C;

    /* renamed from: a */
    private final EfsReporter f15557a;

    public C4230e(final Context context, EfsReporter efsReporter) {
        this.f15557a = efsReporter;
        String uMId = UMUtils.getUMId(context);
        this.f15556C = !TextUtils.isEmpty(uMId);
        if (!this.f15556C) {
            ImprintHandler.getImprintService(context).registImprintCallback(C6817am.f26963g, new UMImprintChangeCallback() { // from class: com.efs.sdk.memoryinfo.e.1
                {
                    C4230e.this = this;
                }

                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public final void onImprintValueChanged(String str, String str2) {
                    try {
                        if (!C6817am.f26963g.equals(str)) {
                            return;
                        }
                        HashMap hashMap = new HashMap(1);
                        hashMap.put(UMCrash.KEY_HEADER_UMID, str2);
                        C4230e.this.f15557a.addPublicParams(hashMap);
                        synchronized (C4230e.class) {
                            C4230e.this.f15556C = true;
                        }
                        for (EfsJSONLog efsJSONLog : C4230e.this.f15555B) {
                            C4230e.this.m13399a(efsJSONLog);
                        }
                        String str3 = "send cache:" + C4230e.this.f15555B.size();
                        if (C4222a.DEBUG) {
                            Log.d("MemoryCollect", str3);
                        }
                        C4230e.this.f15555B.clear();
                        ImprintHandler.getImprintService(context).unregistImprintCallback(C6817am.f26963g, this);
                    } catch (Throwable th) {
                        C4232f.m13392a("umid ", th);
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
    public final void m13399a(EfsJSONLog efsJSONLog) {
        try {
            this.f15557a.send(efsJSONLog);
        } catch (Throwable th) {
            C4232f.m13392a("send", th);
        }
    }
}
