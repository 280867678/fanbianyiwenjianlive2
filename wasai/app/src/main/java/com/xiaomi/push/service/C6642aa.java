package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.C6324ax;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.C6696bk;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.aa */
/* loaded from: classes2.dex */
public final class C6642aa extends C6696bk.AbstractRunnableC6697a {

    /* renamed from: a */
    final /* synthetic */ XMPushService f25828a;

    /* renamed from: a */
    final /* synthetic */ C6732l f25829a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6642aa(String str, long j, XMPushService xMPushService, C6732l lVar) {
        super(str, j);
        this.f25828a = xMPushService;
        this.f25829a = lVar;
    }

    @Override // com.xiaomi.push.service.C6696bk.AbstractRunnableC6697a
    /* renamed from: a */
    void mo425a(C6696bk bkVar) {
        C6324ax a = C6324ax.m2631a(this.f25828a);
        String a2 = bkVar.m571a("MSAID", "msaid");
        String str = a.mo26295a() + a.mo2584b() + a.mo2583c() + a.mo2582d();
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(a2, str)) {
            bkVar.m570a("MSAID", "msaid", str);
            C6570ie ieVar = new C6570ie();
            ieVar.m1258b(this.f25829a.f26065d);
            ieVar.m1254c(EnumC6554hp.ClientInfoUpdate.f25135a);
            ieVar.m1267a(C6669at.m663a());
            ieVar.m1264a(new HashMap());
            a.m2629a(ieVar.m1273a());
            byte[] a3 = C6581ip.m1017a(C6747y.m428a(this.f25828a.getPackageName(), this.f25829a.f26065d, ieVar, EnumC6544hf.Notification));
            XMPushService xMPushService = this.f25828a;
            xMPushService.m860a(xMPushService.getPackageName(), a3, true);
        }
    }
}
