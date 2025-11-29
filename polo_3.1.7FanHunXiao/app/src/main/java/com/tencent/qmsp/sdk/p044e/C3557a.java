package com.tencent.qmsp.sdk.p044e;

import com.tencent.qmsp.sdk.p042c.C3517f;

/* renamed from: com.tencent.qmsp.sdk.e.a */
/* loaded from: classes2.dex */
public class C3557a {

    /* renamed from: com.tencent.qmsp.sdk.e.a$a */
    /* loaded from: classes2.dex */
    public static class RunnableC3558a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                C3517f.m12275i().m12288b().m12310a(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m12137a() {
        C3517f.m12275i().m12285c().post(new RunnableC3558a());
    }
}
