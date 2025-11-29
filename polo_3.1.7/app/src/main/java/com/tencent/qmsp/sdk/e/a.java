package com.tencent.qmsp.sdk.e;

import com.tencent.qmsp.sdk.c.f;

/* loaded from: classes2.dex */
public class a {

    /* renamed from: com.tencent.qmsp.sdk.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class RunnableC0049a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                f.i().b().a(false);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a() {
        f.i().c().post(new RunnableC0049a());
    }
}
