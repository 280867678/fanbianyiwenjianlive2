package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* loaded from: classes3.dex */
class n extends HandlerThread {

    /* renamed from: a  reason: collision with root package name */
    private static n f1840a;

    public n(String str) {
        super(str);
    }

    public static synchronized n a() {
        n nVar;
        synchronized (n.class) {
            if (f1840a == null) {
                f1840a = new n("TbsHandlerThread");
                f1840a.start();
            }
            nVar = f1840a;
        }
        return nVar;
    }
}
