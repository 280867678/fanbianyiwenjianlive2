package com.umeng.analytics;

import android.content.Context;
import com.umeng.analytics.pro.C6580o;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMSenderStateNotify;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CoreProtocol implements UMLogDataProtocol, UMSenderStateNotify {

    /* renamed from: a */
    private static Context f26012a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.CoreProtocol$a */
    /* loaded from: classes.dex */
    public static class C6440a {

        /* renamed from: a */
        private static final CoreProtocol f26013a = new CoreProtocol();

        private C6440a() {
        }
    }

    private CoreProtocol() {
    }

    public static CoreProtocol getInstance(Context context) {
        if (f26012a == null && context != null) {
            f26012a = context.getApplicationContext();
        }
        return C6440a.f26013a;
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onConnectionAvailable() {
        C6580o.m3602a(f26012a).m3605a();
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onSenderIdle() {
        C6580o.m3602a(f26012a).m3593b();
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
        C6580o.m3602a(f26012a).m3601a(obj);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j) {
        return C6580o.m3602a(f26012a).m3604a(j);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i) {
        C6580o.m3602a(f26012a).m3600a(obj, i);
    }
}
