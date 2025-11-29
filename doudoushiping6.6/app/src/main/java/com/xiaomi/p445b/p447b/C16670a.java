package com.xiaomi.p445b.p447b;

import android.content.Context;
import android.os.Process;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p446a.C16664a;
import com.xiaomi.p445b.p446a.C16666b;
import com.xiaomi.p445b.p446a.C16667c;
import com.xiaomi.p445b.p448c.AbstractC16680a;
import com.xiaomi.p445b.p448c.AbstractC16681b;
import com.xiaomi.p445b.p448c.C16682c;
import com.xiaomi.p445b.p448c.C16683d;
import com.xiaomi.push.C16978g;

/* renamed from: com.xiaomi.b.b.a */
/* loaded from: classes3.dex */
public class C16670a {
    /* renamed from: a */
    public static void m21979a(Context context) {
        m21977a(context, C16664a.m22008a(context), new C16682c(context), new C16683d(context));
    }

    /* renamed from: a */
    public static void m21978a(Context context, C16664a aVar) {
        m21977a(context, aVar, new C16682c(context), new C16683d(context));
    }

    /* renamed from: a */
    public static void m21977a(Context context, C16664a aVar, AbstractC16680a aVar2, AbstractC16681b bVar) {
        AbstractC16662c.m22015c("init in process " + C16978g.m20459a(context) + " pid :" + Process.myPid() + " threadId: " + Thread.currentThread().getId());
        C16671b.m21971a(context).m21970a(aVar, aVar2, bVar);
        if (C16978g.m20452c(context)) {
            AbstractC16662c.m22015c("init in process\u3000start scheduleJob");
            C16671b.m21971a(context).m21961b();
        }
    }

    /* renamed from: a */
    public static void m21976a(Context context, C16666b bVar) {
        if (bVar != null) {
            C16671b.m21971a(context).m21969a(bVar);
        }
    }

    /* renamed from: a */
    public static void m21975a(Context context, C16667c cVar) {
        if (cVar != null) {
            C16671b.m21971a(context).m21968a(cVar);
        }
    }

    /* renamed from: b */
    public static void m21974b(Context context, C16664a aVar) {
        if (aVar != null) {
            C16671b.m21971a(context).m21962a(aVar.m22006c(), aVar.m22005d(), aVar.m22003f(), aVar.m22002g());
        }
    }
}
