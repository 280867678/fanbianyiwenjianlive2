package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.n */
public class HandlerThreadC4677n extends HandlerThread {

    /* renamed from: a */
    private static HandlerThreadC4677n f2541a;

    public HandlerThreadC4677n(String str) {
        super(str);
    }

    /* renamed from: a */
    public static synchronized HandlerThreadC4677n m2627a() {
        HandlerThreadC4677n nVar;
        synchronized (HandlerThreadC4677n.class) {
            if (f2541a == null) {
                f2541a = new HandlerThreadC4677n("TbsHandlerThread");
                f2541a.start();
            }
            nVar = f2541a;
        }
        return nVar;
    }
}
