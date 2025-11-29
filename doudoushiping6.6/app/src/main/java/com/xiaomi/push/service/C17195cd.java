package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.C17135am;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.cd */
/* loaded from: classes5.dex */
public final class C17195cd extends C17135am.AbstractRunnableC17136a {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54748a;

    /* renamed from: b */
    final /* synthetic */ C17179bp f54749b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17195cd(String str, long j, XMPushService xMPushService, C17179bp bpVar) {
        super(str, j);
        this.f54748a = xMPushService;
        this.f54749b = bpVar;
    }

    @Override // com.xiaomi.push.service.C17135am.AbstractRunnableC17136a
    /* renamed from: a */
    void mo19245a(C17135am amVar) {
        String a = amVar.m19428a("GAID", "gaid");
        String a2 = C17000go.m20377a(this.f54748a);
        AbstractC16662c.m22015c("gaid :" + a2);
        if (!TextUtils.isEmpty(a2) && !TextUtils.equals(a, a2)) {
            amVar.m19427a("GAID", "gaid", a2);
            C17048ie ieVar = new C17048ie();
            ieVar.m19962b(this.f54749b.f54710d);
            ieVar.m19958c(EnumC17032hp.ClientInfoUpdate.f53842a);
            ieVar.m19971a(C17223v.m19084a());
            ieVar.m19968a(new HashMap());
            ieVar.m19977a().put("gaid", a2);
            byte[] a3 = C17001gp.m20341a(C17194cc.m19248a(this.f54748a.getPackageName(), this.f54749b.f54710d, ieVar, EnumC17022hf.Notification));
            XMPushService xMPushService = this.f54748a;
            xMPushService.m19562a(xMPushService.getPackageName(), a3, true);
        }
    }
}
