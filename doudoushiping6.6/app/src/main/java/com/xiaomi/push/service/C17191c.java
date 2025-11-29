package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.C16777ac;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.C17135am;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.c */
/* loaded from: classes5.dex */
public final class C17191c extends C17135am.AbstractRunnableC17136a {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54739a;

    /* renamed from: b */
    final /* synthetic */ C17179bp f54740b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17191c(String str, long j, XMPushService xMPushService, C17179bp bpVar) {
        super(str, j);
        this.f54739a = xMPushService;
        this.f54740b = bpVar;
    }

    @Override // com.xiaomi.push.service.C17135am.AbstractRunnableC17136a
    /* renamed from: a */
    void mo19245a(C17135am amVar) {
        C16777ac a = C16777ac.m21460a(this.f54739a);
        String a2 = amVar.m19428a("MSAID", "msaid");
        String str = a.mo19054b() + a.mo19051c() + a.mo19050d() + a.mo19049e();
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(a2, str)) {
            amVar.m19427a("MSAID", "msaid", str);
            C17048ie ieVar = new C17048ie();
            ieVar.m19962b(this.f54740b.f54710d);
            ieVar.m19958c(EnumC17032hp.ClientInfoUpdate.f53842a);
            ieVar.m19971a(C17223v.m19084a());
            ieVar.m19968a(new HashMap());
            a.m21458a(ieVar.m19977a());
            byte[] a3 = C17001gp.m20341a(C17194cc.m19248a(this.f54739a.getPackageName(), this.f54740b.f54710d, ieVar, EnumC17022hf.Notification));
            XMPushService xMPushService = this.f54739a;
            xMPushService.m19562a(xMPushService.getPackageName(), a3, true);
        }
    }
}
