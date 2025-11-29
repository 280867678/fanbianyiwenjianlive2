package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* renamed from: com.tencent.smtt.sdk.n */
/* loaded from: classes3.dex */
class HandlerThreadC13216n extends HandlerThread {

    /* renamed from: a */
    private static HandlerThreadC13216n f46248a;

    public HandlerThreadC13216n(String str) {
        super(str);
    }

    /* renamed from: a */
    public static synchronized HandlerThreadC13216n m26939a() {
        HandlerThreadC13216n nVar;
        synchronized (HandlerThreadC13216n.class) {
            if (f46248a == null) {
                f46248a = new HandlerThreadC13216n("TbsHandlerThread");
                f46248a.start();
            }
            nVar = f46248a;
        }
        return nVar;
    }
}
