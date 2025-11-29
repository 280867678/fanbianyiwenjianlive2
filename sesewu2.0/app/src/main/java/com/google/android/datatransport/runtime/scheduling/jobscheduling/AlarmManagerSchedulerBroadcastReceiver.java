package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import tencent.p307j4.AutoValue_TransportContext;
import tencent.p307j4.TransportContext;
import tencent.p307j4.TransportRuntime;
import tencent.p524q4.RunnableC4456a;
import tencent.p524q4.RunnableC4459d;
import tencent.p524q4.Uploader;
import tencent.p648u4.PriorityMapping;

/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final /* synthetic */ int f1462a = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        TransportRuntime.m7832b(context);
        TransportContext.AbstractC2588a a = TransportContext.m7840a();
        a.mo7835b(queryParameter);
        a.mo7834c(PriorityMapping.m3128b(intValue));
        if (queryParameter2 != null) {
            ((AutoValue_TransportContext.C2583b) a).f11458b = Base64.decode(queryParameter2, 0);
        }
        Uploader tVar = TransportRuntime.m7833a().f11491d;
        tVar.f17712e.execute(new RunnableC4459d(tVar, a.mo7836a(), i, RunnableC4456a.f17663a));
    }
}
