package com.xiaomi.p449b.p451b;

import android.content.Context;
import android.os.Process;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p450a.C6190a;
import com.xiaomi.p449b.p450a.C6192b;
import com.xiaomi.p449b.p450a.C6193c;
import com.xiaomi.p449b.p452c.AbstractC6206a;
import com.xiaomi.p449b.p452c.AbstractC6207b;
import com.xiaomi.push.C6501g;

/* renamed from: com.xiaomi.b.b.a */
/* loaded from: classes2.dex */
public class C6196a {
    /* renamed from: a */
    public static void m3131a(Context context, C6190a aVar) {
        if (aVar != null) {
            C6197b.m3125a(context).m3116a(aVar.m3156c(), aVar.m3155d(), aVar.m3153f(), aVar.m3152g());
        }
    }

    /* renamed from: a */
    public static void m3130a(Context context, C6190a aVar, AbstractC6206a aVar2, AbstractC6207b bVar) {
        AbstractC6188c.m3165c("init in process " + C6501g.m1812a(context) + " pid :" + Process.myPid() + " threadId: " + Thread.currentThread().getId());
        C6197b.m3125a(context).m3124a(aVar, aVar2, bVar);
        if (C6501g.m1811a(context)) {
            AbstractC6188c.m3165c("init in process\u3000start scheduleJob");
            C6197b.m3125a(context).m3115b();
        }
    }

    /* renamed from: a */
    public static void m3129a(Context context, C6192b bVar) {
        if (bVar != null) {
            C6197b.m3125a(context).m3123a(bVar);
        }
    }

    /* renamed from: a */
    public static void m3128a(Context context, C6193c cVar) {
        if (cVar != null) {
            C6197b.m3125a(context).m3122a(cVar);
        }
    }
}
