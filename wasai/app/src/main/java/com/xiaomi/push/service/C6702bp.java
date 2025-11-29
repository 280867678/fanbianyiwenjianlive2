package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.AbstractC6582iq;
import com.xiaomi.push.C6560hv;
import com.xiaomi.push.C6561hw;
import com.xiaomi.push.C6566ia;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6572ig;
import com.xiaomi.push.C6573ih;
import com.xiaomi.push.C6574ii;
import com.xiaomi.push.C6576ik;
import com.xiaomi.push.C6578im;
import com.xiaomi.push.C6580io;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.EnumC6544hf;

/* renamed from: com.xiaomi.push.service.bp */
/* loaded from: classes2.dex */
public class C6702bp {
    /* renamed from: a */
    public static AbstractC6582iq m558a(Context context, C6567ib ibVar) {
        if (ibVar.m1296b()) {
            return null;
        }
        byte[] a = ibVar.m1307a();
        AbstractC6582iq a2 = m557a(ibVar.m1312a(), ibVar.f25380b);
        if (a2 != null) {
            C6581ip.m1016a(a2, a);
        }
        return a2;
    }

    /* renamed from: a */
    private static AbstractC6582iq m557a(EnumC6544hf hfVar, boolean z) {
        switch (hfVar) {
            case Registration:
                return new C6572ig();
            case UnRegistration:
                return new C6578im();
            case Subscription:
                return new C6576ik();
            case UnSubscription:
                return new C6580io();
            case SendMessage:
                return new C6574ii();
            case AckMessage:
                return new C6560hv();
            case SetConfig:
                return new C6566ia();
            case ReportFeedback:
                return new C6573ih();
            case Notification:
                if (z) {
                    return new C6570ie();
                }
                C6561hw hwVar = new C6561hw();
                hwVar.m1422a(true);
                return hwVar;
            case Command:
                return new C6566ia();
            default:
                return null;
        }
    }
}
