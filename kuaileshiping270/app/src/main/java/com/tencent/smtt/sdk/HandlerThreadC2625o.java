package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* renamed from: com.tencent.smtt.sdk.o */
/* loaded from: classes4.dex */
public class HandlerThreadC2625o extends HandlerThread {

    /* renamed from: a */
    public static HandlerThreadC2625o f1767a;

    public HandlerThreadC2625o(String str) {
        super(str);
    }

    /* renamed from: a */
    public static synchronized HandlerThreadC2625o m570a() {
        HandlerThreadC2625o oVar;
        synchronized (HandlerThreadC2625o.class) {
            if (f1767a == null) {
                HandlerThreadC2625o oVar2 = new HandlerThreadC2625o("TbsHandlerThread");
                f1767a = oVar2;
                oVar2.start();
            }
            oVar = f1767a;
        }
        return oVar;
    }
}
