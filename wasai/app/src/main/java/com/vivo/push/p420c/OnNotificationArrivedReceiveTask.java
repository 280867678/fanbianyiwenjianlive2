package com.vivo.push.p420c;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.PushClientManager;
import com.vivo.push.p420c.C4592y;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.ClientReportUtil;
import java.util.HashMap;

/* renamed from: com.vivo.push.c.aa */
/* loaded from: classes2.dex */
final class OnNotificationArrivedReceiveTask implements C4592y.AbstractC4593a {

    /* renamed from: a */
    final /* synthetic */ RunnableC4594z f19090a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OnNotificationArrivedReceiveTask(RunnableC4594z zVar) {
        this.f19090a = zVar;
    }

    @Override // com.vivo.push.p420c.C4592y.AbstractC4593a
    /* renamed from: a */
    public final void mo5329a() {
        Context context;
        Context context2;
        long i = PushClientManager.m5098a().m5078i();
        if (i >= 1400 || i == 1340) {
            HashMap hashMap = new HashMap();
            hashMap.put("srt", "1");
            hashMap.put("message_id", String.valueOf(this.f19090a.f19129b.m5368c()));
            context = this.f19090a.f19130c.f19297b;
            context2 = this.f19090a.f19130c.f19297b;
            String b = C4596ad.m5211b(context, context2.getPackageName());
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("app_id", b);
            }
            hashMap.put("type", "1");
            hashMap.put("dtp", "1");
            ClientReportUtil.m5171a(6L, hashMap);
            return;
        }
        C4598s.m5126b("OnNotificationArrivedTask", "引擎版本太低，不支持正向展示功能，pushEngineSDKVersion：".concat(String.valueOf(i)));
    }

    @Override // com.vivo.push.p420c.C4592y.AbstractC4593a
    /* renamed from: b */
    public final void mo5328b() {
        Context context;
        Context context2;
        HashMap hashMap = new HashMap();
        hashMap.put("messageID", String.valueOf(this.f19090a.f19129b.m5368c()));
        context = this.f19090a.f19130c.f19297b;
        context2 = this.f19090a.f19130c.f19297b;
        String b = C4596ad.m5211b(context, context2.getPackageName());
        if (!TextUtils.isEmpty(b)) {
            hashMap.put("remoteAppId", b);
        }
        ClientReportUtil.m5171a(2122L, hashMap);
    }
}
