package com.tencent.qmsp.sdk.e;

import android.content.Context;
import com.tencent.qmsp.sdk.c.f;
import com.tencent.qmsp.sdk.c.g;
import com.tencent.qmsp.sdk.c.h;

/* loaded from: classes2.dex */
public class b {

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
                    g.a(context2);
                } else {
                    com.tencent.qmsp.sdk.f.g.d("qmsp.cbid", 2, "Context is null!");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a() {
        f.i().c().postDelayed(new a(), h.f6510f);
    }
}
