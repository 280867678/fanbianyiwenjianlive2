package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6565i;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.C6696bk;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.z */
/* loaded from: classes2.dex */
public final class C6748z extends C6696bk.AbstractRunnableC6697a {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26109a;

    /* renamed from: a */
    final /* synthetic */ C6732l f26110a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6748z(String str, long j, XMPushService xMPushService, C6732l lVar) {
        super(str, j);
        this.f26109a = xMPushService;
        this.f26110a = lVar;
    }

    @Override // com.xiaomi.push.service.C6696bk.AbstractRunnableC6697a
    /* renamed from: a */
    void mo425a(C6696bk bkVar) {
        String a = bkVar.m571a("GAID", "gaid");
        String a2 = C6565i.m1364a((Context) this.f26109a);
        AbstractC6188c.m3165c("gaid :" + a2);
        if (!TextUtils.isEmpty(a2) && !TextUtils.equals(a, a2)) {
            bkVar.m570a("GAID", "gaid", a2);
            C6570ie ieVar = new C6570ie();
            ieVar.m1258b(this.f26110a.f26065d);
            ieVar.m1254c(EnumC6554hp.ClientInfoUpdate.f25135a);
            ieVar.m1267a(C6669at.m663a());
            ieVar.m1264a(new HashMap());
            ieVar.m1273a().put("gaid", a2);
            byte[] a3 = C6581ip.m1017a(C6747y.m428a(this.f26109a.getPackageName(), this.f26110a.f26065d, ieVar, EnumC6544hf.Notification));
            XMPushService xMPushService = this.f26109a;
            xMPushService.m860a(xMPushService.getPackageName(), a3, true);
        }
    }
}
