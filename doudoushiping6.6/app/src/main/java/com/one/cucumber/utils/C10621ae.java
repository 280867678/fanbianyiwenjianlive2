package com.one.cucumber.utils;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.one.cucumber.utils.ae */
/* loaded from: classes4.dex */
public class C10621ae {

    /* renamed from: a */
    private static final AtomicInteger f36098a = new AtomicInteger(1);

    /* renamed from: a */
    public static int m36669a() {
        int i;
        int i2;
        do {
            i = f36098a.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!f36098a.compareAndSet(i, i2));
        return i;
    }
}
