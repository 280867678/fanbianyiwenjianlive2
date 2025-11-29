package com.tencent.qmsp.sdk.p044e;

import android.content.Context;
import com.tencent.qmsp.sdk.p042c.C3517f;
import com.tencent.qmsp.sdk.p042c.C3524g;
import com.tencent.qmsp.sdk.p042c.C3527h;
import com.tencent.qmsp.sdk.p045f.C3569g;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.e.b */
/* loaded from: classes2.dex */
public class C3559b {

    /* renamed from: com.tencent.qmsp.sdk.e.b$a */
    /* loaded from: classes2.dex */
    public static class RunnableC3560a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Context context;
            Context context2;
            try {
                context = AbstractC6080a.getContext();
                if (context != null) {
                    context2 = AbstractC6080a.getContext();
                    C3524g.m12270a(context2);
                } else {
                    C3569g.m12119d("qmsp.cbid", 2, "Context is null!");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m12136a() {
        C3517f.m12275i().m12285c().postDelayed(new RunnableC3560a(), C3527h.f10510f);
    }
}
