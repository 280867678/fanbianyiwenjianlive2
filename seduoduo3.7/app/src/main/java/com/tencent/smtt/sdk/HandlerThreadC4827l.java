package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* renamed from: com.tencent.smtt.sdk.l */
/* loaded from: classes2.dex */
public class HandlerThreadC4827l extends HandlerThread {

    /* renamed from: a */
    public static HandlerThreadC4827l f33558a;

    public HandlerThreadC4827l(String str) {
        super(str);
    }

    /* renamed from: a */
    public static synchronized HandlerThreadC4827l m7955a() {
        HandlerThreadC4827l lVar;
        synchronized (HandlerThreadC4827l.class) {
            if (f33558a == null) {
                f33558a = new HandlerThreadC4827l("TbsHandlerThread");
                f33558a.start();
            }
            lVar = f33558a;
        }
        return lVar;
    }
}
