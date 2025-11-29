package com.umeng.analytics;

import android.content.Context;
import com.umeng.analytics.pro.CoreProtocolImpl;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMSenderStateNotify;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class CoreProtocol implements UMLogDataProtocol, UMSenderStateNotify {

    /* renamed from: a */
    public static Context f34026a;

    /* renamed from: com.umeng.analytics.CoreProtocol$a */
    /* loaded from: classes2.dex */
    private static class C4941a {

        /* renamed from: a */
        public static final CoreProtocol f34027a = new CoreProtocol();
    }

    /* renamed from: a */
    public static CoreProtocol m7387a(Context context) {
        if (f34026a == null && context != null) {
            f34026a = context.getApplicationContext();
        }
        return C4941a.f34027a;
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    /* renamed from: b */
    public void mo7067b() {
        CoreProtocolImpl.m7294a(f34026a).m7297a();
    }

    public CoreProtocol() {
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo7018a(Object obj, int i) {
        CoreProtocolImpl.m7294a(f34026a).m7292a(obj, i);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo7019a(Object obj) {
        CoreProtocolImpl.m7294a(f34026a).m7293a(obj);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public JSONObject mo7020a(long j) {
        return CoreProtocolImpl.m7294a(f34026a).m7296a(j);
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    /* renamed from: a */
    public void mo7068a() {
        CoreProtocolImpl.m7294a(f34026a).m7287b();
    }
}
