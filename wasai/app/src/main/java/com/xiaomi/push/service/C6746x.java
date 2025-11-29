package com.xiaomi.push.service;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.C6561hw;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.x */
/* loaded from: classes2.dex */
final class C6746x extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6567ib f26106a;

    /* renamed from: a */
    final /* synthetic */ C6570ie f26107a;

    /* renamed from: a */
    final /* synthetic */ XMPushService f26108a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6746x(int i, C6570ie ieVar, C6567ib ibVar, XMPushService xMPushService) {
        super(i);
        this.f26107a = ieVar;
        this.f26106a = ibVar;
        this.f26108a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "send ack message for clear push message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        try {
            C6561hw hwVar = new C6561hw();
            hwVar.m1417c(EnumC6554hp.CancelPushMessageACK.f25135a);
            hwVar.m1423a(this.f26107a.m1274a());
            hwVar.m1426a(this.f26107a.m1275a());
            hwVar.m1419b(this.f26107a.m1260b());
            hwVar.m1413e(this.f26107a.m1256c());
            hwVar.m1427a(0L);
            hwVar.m1415d("success clear push message.");
            C6747y.m436a(this.f26108a, C6747y.m426b(this.f26106a.m1297b(), this.f26106a.m1310a(), hwVar, EnumC6544hf.Notification));
        } catch (C6497fw e) {
            AbstractC6188c.m3163d("clear push message. " + e);
            this.f26108a.m888a(10, e);
        }
    }
}
