package com.xiaomi.push.service;

import com.tencent.connect.common.Constants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.EnumC6544hf;
import java.lang.ref.WeakReference;

/* renamed from: com.xiaomi.push.service.b */
/* loaded from: classes2.dex */
public class C6682b extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    private C6570ie f25963a;

    /* renamed from: a */
    private WeakReference<XMPushService> f25964a;

    /* renamed from: a */
    private boolean f25965a;

    public C6682b(C6570ie ieVar, WeakReference<XMPushService> weakReference, boolean z) {
        this.f25965a = false;
        this.f25963a = ieVar;
        this.f25964a = weakReference;
        this.f25965a = z;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return Constants.VIA_REPORT_TYPE_DATALINE;
    }

    @Override // java.lang.Runnable
    public void run() {
        XMPushService xMPushService;
        WeakReference<XMPushService> weakReference = this.f25964a;
        if (weakReference != null && this.f25963a != null && (xMPushService = weakReference.get()) != null) {
            this.f25963a.m1267a(C6669at.m663a());
            this.f25963a.m1263a(false);
            AbstractC6188c.m3165c("MoleInfo aw_ping : send aw_Ping msg " + this.f25963a.m1274a());
            try {
                String c = this.f25963a.m1256c();
                xMPushService.m860a(c, C6581ip.m1017a(C6747y.m428a(c, this.f25963a.m1260b(), this.f25963a, EnumC6544hf.Notification)), this.f25965a);
            } catch (Exception e) {
                AbstractC6188c.m3163d("MoleInfo aw_ping : send help app ping error" + e.toString());
            }
        }
    }
}
