package com.xiaomi.push;

import android.content.Context;
import com.p416ut.device.AidConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6369cg;
import java.lang.ref.WeakReference;

/* renamed from: com.xiaomi.push.bz */
/* loaded from: classes2.dex */
public class RunnableC6360bz implements Runnable {

    /* renamed from: a */
    private String f24132a;

    /* renamed from: a */
    private WeakReference<Context> f24133a;

    public RunnableC6360bz(String str, WeakReference<Context> weakReference) {
        this.f24132a = str;
        this.f24133a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f24133a;
        if (weakReference != null && (context = weakReference.get()) != null) {
            if (C6380cm.m2395a(this.f24132a) > C6359by.f24130a) {
                C6365cc a = C6365cc.m2425a(this.f24132a);
                C6364cb a2 = C6364cb.m2426a(this.f24132a);
                a.m2407a(a2);
                a2.m2407a(C6363ca.m2427a(context, this.f24132a, AidConstants.EVENT_REQUEST_STARTED));
                C6369cg.m2420a(context).m2419a((C6369cg.AbstractRunnableC6370a) a);
                return;
            }
            AbstractC6188c.m3168b("=====> do not need clean db");
        }
    }
}
