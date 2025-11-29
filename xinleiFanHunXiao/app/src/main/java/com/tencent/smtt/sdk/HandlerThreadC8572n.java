package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* renamed from: com.tencent.smtt.sdk.n */
/* loaded from: classes12.dex */
class HandlerThreadC8572n extends HandlerThread {

    /* renamed from: a */
    private static HandlerThreadC8572n f3793a;

    public HandlerThreadC8572n(String str) {
        super(str);
    }

    /* renamed from: a */
    public static synchronized HandlerThreadC8572n m865a() {
        HandlerThreadC8572n nVar;
        synchronized (HandlerThreadC8572n.class) {
            if (f3793a == null) {
                f3793a = new HandlerThreadC8572n("TbsHandlerThread");
                f3793a.start();
            }
            nVar = f3793a;
        }
        return nVar;
    }
}
