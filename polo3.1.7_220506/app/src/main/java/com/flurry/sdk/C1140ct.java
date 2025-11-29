package com.flurry.sdk;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.flurry.sdk.ct */
/* loaded from: classes.dex */
public final class C1140ct extends C1144cx<C1161df> {

    /* renamed from: b */
    public static C1140ct f2602b;

    public C1140ct() {
        super("HttpRequestManager", TimeUnit.MILLISECONDS, new PriorityBlockingQueue(11, new C1142cv()));
    }

    /* renamed from: a */
    public static synchronized C1140ct m19622a() {
        C1140ct ctVar;
        synchronized (C1140ct.class) {
            if (f2602b == null) {
                f2602b = new C1140ct();
            }
            ctVar = f2602b;
        }
        return ctVar;
    }
}
