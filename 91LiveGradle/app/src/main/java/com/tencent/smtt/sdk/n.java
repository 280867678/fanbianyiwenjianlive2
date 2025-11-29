package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* loaded from: classes3.dex */
public class n extends HandlerThread {

    /* renamed from: a */
    private static n f875a;

    public n(String str) {
        super(str);
    }

    public static synchronized n a() {
        n nVar;
        synchronized (n.class) {
            if (f875a == null) {
                f875a = new n("TbsHandlerThread");
                f875a.start();
            }
            nVar = f875a;
        }
        return nVar;
    }
}
