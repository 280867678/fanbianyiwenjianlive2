package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.util.PriorityMapping;

/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    /* renamed from: a */
    public static /* synthetic */ void m30978a() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        TransportRuntime.m31035a(context);
        TransportContext.Builder a = TransportContext.m31048a().mo31041a(queryParameter).mo31042a(PriorityMapping.m30822a(intValue));
        if (queryParameter2 != null) {
            a.mo31040a(Base64.decode(queryParameter2, 0));
        }
        TransportRuntime.m31036a().m31031b().m30949a(a.mo31043a(), i, AlarmManagerSchedulerBroadcastReceiver$$Lambda$1.m30977a());
    }
}
