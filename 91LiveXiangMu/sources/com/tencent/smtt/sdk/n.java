package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class n extends HandlerThread {

    /* renamed from: a  reason: collision with root package name */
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
