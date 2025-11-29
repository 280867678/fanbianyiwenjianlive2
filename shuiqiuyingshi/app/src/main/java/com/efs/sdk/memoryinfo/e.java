package com.efs.sdk.memoryinfo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.analytics.pro.am;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class e {
    final List<EfsJSONLog> B = new ArrayList();
    volatile boolean C;

    /* renamed from: a */
    private final EfsReporter f1265a;

    public e(final Context context, EfsReporter efsReporter) {
        this.f1265a = efsReporter;
        String uMId = UMUtils.getUMId(context);
        this.C = !TextUtils.isEmpty(uMId);
        if (!this.C) {
            ImprintHandler.getImprintService(context).registImprintCallback(am.g, new UMImprintChangeCallback() { // from class: com.efs.sdk.memoryinfo.e.1
                {
                    e.this = this;
                }

                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public final void onImprintValueChanged(String str, String str2) {
                    try {
                        if (!am.g.equals(str)) {
                            return;
                        }
                        HashMap hashMap = new HashMap(1);
                        hashMap.put(UMCrash.KEY_HEADER_UMID, str2);
                        e.this.f1265a.addPublicParams(hashMap);
                        synchronized (e.class) {
                            e.this.C = true;
                        }
                        for (EfsJSONLog efsJSONLog : e.this.B) {
                            e.this.a(efsJSONLog);
                        }
                        String str3 = "send cache:" + e.this.B.size();
                        if (a.DEBUG) {
                            Log.d("MemoryCollect", str3);
                        }
                        e.this.B.clear();
                        ImprintHandler.getImprintService(context).unregistImprintCallback(am.g, this);
                    } catch (Throwable th) {
                        f.a("umid ", th);
                    }
                }
            });
            return;
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put(UMCrash.KEY_HEADER_UMID, uMId);
        efsReporter.addPublicParams(hashMap);
    }

    public final void a(EfsJSONLog efsJSONLog) {
        try {
            this.f1265a.send(efsJSONLog);
        } catch (Throwable th) {
            f.a("send", th);
        }
    }
}
