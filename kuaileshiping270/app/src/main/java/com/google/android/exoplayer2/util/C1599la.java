package com.google.android.exoplayer2.util;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.exoplayer2.util.la */
/* loaded from: classes6.dex */
public final class C1599la extends C1743pa<C2068ya> {
    public static C1599la OooO0o0;

    public C1599la() {
        super("HttpRequestManager", TimeUnit.MILLISECONDS, new PriorityBlockingQueue(11, new C1670na()));
    }

    public static synchronized C1599la OooO0o() {
        C1599la laVar;
        synchronized (C1599la.class) {
            if (OooO0o0 == null) {
                OooO0o0 = new C1599la();
            }
            laVar = OooO0o0;
        }
        return laVar;
    }
}
