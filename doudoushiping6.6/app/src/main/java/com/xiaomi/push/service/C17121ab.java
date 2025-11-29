package com.xiaomi.push.service;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.EnumC17022hf;
import java.lang.ref.WeakReference;

/* renamed from: com.xiaomi.push.service.ab */
/* loaded from: classes5.dex */
public class C17121ab extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    private C17048ie f54562a;

    /* renamed from: b */
    private WeakReference<XMPushService> f54563b;

    /* renamed from: c */
    private boolean f54564c;

    public C17121ab(C17048ie ieVar, WeakReference<XMPushService> weakReference, boolean z) {
        this.f54564c = false;
        this.f54562a = ieVar;
        this.f54563b = weakReference;
        this.f54564c = z;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "22";
    }

    @Override // java.lang.Runnable
    public void run() {
        XMPushService xMPushService;
        WeakReference<XMPushService> weakReference = this.f54563b;
        if (weakReference != null && this.f54562a != null && (xMPushService = weakReference.get()) != null) {
            this.f54562a.m19971a(C17223v.m19084a());
            this.f54562a.m19967a(false);
            AbstractC16662c.m22015c("MoleInfo aw_ping : send aw_Ping msg " + this.f54562a.m19978a());
            try {
                String c = this.f54562a.m19960c();
                xMPushService.m19562a(c, C17001gp.m20341a(C17194cc.m19248a(c, this.f54562a.m19964b(), this.f54562a, EnumC17022hf.Notification)), this.f54564c);
            } catch (Exception e) {
                AbstractC16662c.m22013d("MoleInfo aw_ping : send help app ping error" + e.toString());
            }
        }
    }
}
