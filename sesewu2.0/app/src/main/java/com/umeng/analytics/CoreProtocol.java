package com.umeng.analytics;

import android.content.Context;
import com.umeng.analytics.pro.CoreProtocolImpl;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMSenderStateNotify;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CoreProtocol implements UMLogDataProtocol, UMSenderStateNotify {

    /* renamed from: a */
    private static Context f3411a;

    /* renamed from: com.umeng.analytics.CoreProtocol$a */
    /* loaded from: classes.dex */
    public static class C0606a {

        /* renamed from: a */
        private static final CoreProtocol f3412a = new CoreProtocol();

        private C0606a() {
        }
    }

    public static CoreProtocol getInstance(Context context) {
        if (f3411a == null && context != null) {
            f3411a = context.getApplicationContext();
        }
        return C0606a.f3412a;
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onConnectionAvailable() {
        CoreProtocolImpl.m11175a(f3411a).m11178a();
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onSenderIdle() {
        CoreProtocolImpl.m11175a(f3411a).m11168b();
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
        CoreProtocolImpl.m11175a(f3411a).m11174a(obj);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j) {
        return CoreProtocolImpl.m11175a(f3411a).m11177a(j);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i) {
        CoreProtocolImpl.m11175a(f3411a).m11173a(obj, i);
    }

    private CoreProtocol() {
    }
}
