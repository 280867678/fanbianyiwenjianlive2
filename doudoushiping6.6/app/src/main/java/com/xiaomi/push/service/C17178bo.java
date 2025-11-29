package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.xiaomi.push.service.bo */
/* loaded from: classes5.dex */
class C17178bo extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ String f54703a;

    /* renamed from: b */
    final /* synthetic */ List f54704b;

    /* renamed from: c */
    final /* synthetic */ String f54705c;

    /* renamed from: d */
    final /* synthetic */ C17177bn f54706d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17178bo(C17177bn bnVar, int i, String str, List list, String str2) {
        super(i);
        this.f54706d = bnVar;
        this.f54703a = str;
        this.f54704b = list;
        this.f54705c = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        String a;
        XMPushService xMPushService;
        a = this.f54706d.m19311a(this.f54703a);
        ArrayList<C17048ie> a2 = C17138ao.m19419a(this.f54704b, this.f54703a, a, 32768);
        if (a2 != null) {
            Iterator<C17048ie> it2 = a2.iterator();
            while (it2.hasNext()) {
                C17048ie next = it2.next();
                next.m19970a("uploadWay", "longXMPushService");
                C17045ib a3 = C17194cc.m19248a(this.f54703a, a, next, EnumC17022hf.Notification);
                if (!TextUtils.isEmpty(this.f54705c) && !TextUtils.equals(this.f54703a, this.f54705c)) {
                    if (a3.m20015a() == null) {
                        C17035hs hsVar = new C17035hs();
                        hsVar.m20177a("-1");
                        a3.m20009a(hsVar);
                    }
                    a3.m20015a().m20167b("ext_traffic_source_pkg", this.f54705c);
                }
                byte[] a4 = C17001gp.m20341a(a3);
                xMPushService = this.f54706d.f54702a;
                xMPushService.m19562a(this.f54703a, a4, true);
            }
            return;
        }
        AbstractC16662c.m22013d("TinyData LongConnUploader.upload Get a null XmPushActionNotification list when TinyDataHelper.pack() in XMPushService.");
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "Send tiny data.";
    }
}
