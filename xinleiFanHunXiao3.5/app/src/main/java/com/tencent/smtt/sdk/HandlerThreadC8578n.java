package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* renamed from: com.tencent.smtt.sdk.n */
/* loaded from: classes9.dex */
class HandlerThreadC8578n extends HandlerThread {

    /* renamed from: a */
    private static HandlerThreadC8578n f3791a;

    public HandlerThreadC8578n(String str) {
        super(str);
    }

    /* renamed from: a */
    public static synchronized HandlerThreadC8578n m738a() {
        HandlerThreadC8578n nVar;
        synchronized (HandlerThreadC8578n.class) {
            if (f3791a == null) {
                f3791a = new HandlerThreadC8578n("TbsHandlerThread");
                f3791a.start();
            }
            nVar = f3791a;
        }
        return nVar;
    }
}
