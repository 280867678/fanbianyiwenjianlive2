package com.tencent.qmsp.sdk.p044e;

import android.content.Context;
import com.tencent.qmsp.sdk.p042c.C3517f;
import com.tencent.qmsp.sdk.p042c.C3527h;
import com.tencent.qmsp.sdk.p043d.C3547c;
import com.tencent.qmsp.sdk.p045f.C3569g;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.e.c */
/* loaded from: classes2.dex */
public class C3561c {

    /* renamed from: com.tencent.qmsp.sdk.e.c$a */
    /* loaded from: classes2.dex */
    public static class RunnableC3562a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Context context;
            Context context2;
            try {
                context = AbstractC6080a.getContext();
                if (context != null) {
                    context2 = AbstractC6080a.getContext();
                    C3547c cVar = new C3547c(context2);
                    C3517f.m12275i().m12290a(cVar);
                    cVar.m12184a();
                } else {
                    C3569g.m12119d("qp.updTask", 2, "Context is null!");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m12135a() {
        C3517f.m12275i().m12285c().postDelayed(new RunnableC3562a(), C3527h.f10509e);
    }
}
