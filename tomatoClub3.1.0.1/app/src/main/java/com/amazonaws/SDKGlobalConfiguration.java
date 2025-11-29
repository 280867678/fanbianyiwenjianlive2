package com.amazonaws;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class SDKGlobalConfiguration {
    private static final AtomicInteger a = new AtomicInteger(0);

    public static void a(int i) {
        a.set(i);
    }

    public static int a() {
        return a.get();
    }
}
