package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.AbstractC17060iq;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17038hv;
import com.xiaomi.push.C17039hw;
import com.xiaomi.push.C17044ia;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17050ig;
import com.xiaomi.push.C17051ih;
import com.xiaomi.push.C17052ii;
import com.xiaomi.push.C17054ik;
import com.xiaomi.push.C17056im;
import com.xiaomi.push.C17058io;
import com.xiaomi.push.EnumC17022hf;

/* renamed from: com.xiaomi.push.service.ar */
/* loaded from: classes5.dex */
public class C17141ar {
    /* renamed from: a */
    public static AbstractC17060iq m19413a(Context context, C17045ib ibVar) {
        if (ibVar.m20000b()) {
            return null;
        }
        byte[] a = ibVar.m20011a();
        AbstractC17060iq a2 = m19412a(ibVar.m20016a(), ibVar.f54080b);
        if (a2 != null) {
            C17001gp.m20340a(a2, a);
        }
        return a2;
    }

    /* renamed from: a */
    private static AbstractC17060iq m19412a(EnumC17022hf hfVar, boolean z) {
        switch (hfVar) {
            case Registration:
                return new C17050ig();
            case UnRegistration:
                return new C17056im();
            case Subscription:
                return new C17054ik();
            case UnSubscription:
                return new C17058io();
            case SendMessage:
                return new C17052ii();
            case AckMessage:
                return new C17038hv();
            case SetConfig:
                return new C17044ia();
            case ReportFeedback:
                return new C17051ih();
            case Notification:
                if (z) {
                    return new C17048ie();
                }
                C17039hw hwVar = new C17039hw();
                hwVar.m20088a(true);
                return hwVar;
            case Command:
                return new C17044ia();
            default:
                return null;
        }
    }
}
