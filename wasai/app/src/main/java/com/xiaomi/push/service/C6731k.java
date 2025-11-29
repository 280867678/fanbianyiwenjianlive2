package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.xiaomi.push.service.k */
/* loaded from: classes2.dex */
class C6731k extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6730j f26057a;

    /* renamed from: a */
    final /* synthetic */ String f26058a;

    /* renamed from: a */
    final /* synthetic */ List f26059a;

    /* renamed from: b */
    final /* synthetic */ String f26060b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6731k(C6730j jVar, int i, String str, List list, String str2) {
        super(i);
        this.f26057a = jVar;
        this.f26058a = str;
        this.f26059a = list;
        this.f26060b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "Send tiny data.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        String a;
        XMPushService xMPushService;
        a = this.f26057a.m495a(this.f26058a);
        ArrayList<C6570ie> a2 = C6699bm.m564a(this.f26059a, this.f26058a, a, 32768);
        if (a2 != null) {
            Iterator<C6570ie> it2 = a2.iterator();
            while (it2.hasNext()) {
                C6570ie next = it2.next();
                next.m1266a("uploadWay", "longXMPushService");
                C6567ib a3 = C6747y.m428a(this.f26058a, a, next, EnumC6544hf.Notification);
                if (!TextUtils.isEmpty(this.f26060b) && !TextUtils.equals(this.f26058a, this.f26060b)) {
                    if (a3.m1311a() == null) {
                        C6557hs hsVar = new C6557hs();
                        hsVar.m1511a("-1");
                        a3.m1305a(hsVar);
                    }
                    a3.m1311a().m1501b("ext_traffic_source_pkg", this.f26060b);
                }
                byte[] a4 = C6581ip.m1017a(a3);
                xMPushService = this.f26057a.f26056a;
                xMPushService.m860a(this.f26058a, a4, true);
            }
            return;
        }
        AbstractC6188c.m3163d("TinyData LongConnUploader.upload Get a null XmPushActionNotification list when TinyDataHelper.pack() in XMPushService.");
    }
}
