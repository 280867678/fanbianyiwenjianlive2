package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* loaded from: classes2.dex */
public class n extends HandlerThread {

    /* renamed from: a  reason: collision with root package name */
    public static n f7093a;

    public n(String str) {
        super(str);
    }

    public static synchronized n a() {
        n nVar;
        synchronized (n.class) {
            if (f7093a == null) {
                f7093a = new n("TbsHandlerThread");
                f7093a.start();
            }
            nVar = f7093a;
        }
        return nVar;
    }
}
