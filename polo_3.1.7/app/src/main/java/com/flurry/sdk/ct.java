package com.flurry.sdk;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class ct extends cx<df> {

    /* renamed from: b  reason: collision with root package name */
    public static ct f1820b;

    public ct() {
        super("HttpRequestManager", TimeUnit.MILLISECONDS, new PriorityBlockingQueue(11, new cv()));
    }

    public static synchronized ct a() {
        ct ctVar;
        synchronized (ct.class) {
            if (f1820b == null) {
                f1820b = new ct();
            }
            ctVar = f1820b;
        }
        return ctVar;
    }
}
