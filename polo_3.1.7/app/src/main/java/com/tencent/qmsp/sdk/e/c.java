package com.tencent.qmsp.sdk.e;

import android.content.Context;
import com.tencent.qmsp.sdk.c.f;
import com.tencent.qmsp.sdk.c.h;
import com.tencent.qmsp.sdk.f.g;

/* loaded from: classes2.dex */
public class c {

    /* loaded from: classes2.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Context context;
            Context context2;
            try {
                context = e.u.d.a.a.a.getContext();
                if (context != null) {
                    context2 = e.u.d.a.a.a.getContext();
                    com.tencent.qmsp.sdk.d.c cVar = new com.tencent.qmsp.sdk.d.c(context2);
                    f.i().a(cVar);
                    cVar.a();
                } else {
                    g.d("qp.updTask", 2, "Context is null!");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a() {
        f.i().c().postDelayed(new a(), h.f6509e);
    }
}
