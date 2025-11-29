package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* renamed from: com.tencent.smtt.sdk.n */
/* loaded from: classes2.dex */
public class HandlerThreadC3740n extends HandlerThread {

    /* renamed from: a */
    public static HandlerThreadC3740n f11196a;

    public HandlerThreadC3740n(String str) {
        super(str);
    }

    /* renamed from: a */
    public static synchronized HandlerThreadC3740n m11678a() {
        HandlerThreadC3740n nVar;
        synchronized (HandlerThreadC3740n.class) {
            if (f11196a == null) {
                f11196a = new HandlerThreadC3740n("TbsHandlerThread");
                f11196a.start();
            }
            nVar = f11196a;
        }
        return nVar;
    }
}
