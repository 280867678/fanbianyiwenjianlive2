package com.umeng.analytics;

import android.content.Context;
import com.umeng.analytics.pro.C6553o;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMSenderStateNotify;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CoreProtocol implements UMLogDataProtocol, UMSenderStateNotify {

    /* renamed from: a */
    private static Context f23851a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.CoreProtocol$a */
    /* loaded from: classes.dex */
    public static class C6413a {

        /* renamed from: a */
        private static final CoreProtocol f23852a = new CoreProtocol();

        private C6413a() {
        }
    }

    private CoreProtocol() {
    }

    public static CoreProtocol getInstance(Context context) {
        if (f23851a == null && context != null) {
            f23851a = context.getApplicationContext();
        }
        return C6413a.f23852a;
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onConnectionAvailable() {
        C6553o.m28652a(f23851a).mo23807a();
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onSenderIdle() {
        C6553o.m28652a(f23851a).mo23814b();
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
        C6553o.m28652a(f23851a).mo23808a(obj);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j) {
        return C6553o.m28652a(f23851a).mo23806a(j);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i) {
        C6553o.m28652a(f23851a).mo23809a(obj, i);
    }
}
