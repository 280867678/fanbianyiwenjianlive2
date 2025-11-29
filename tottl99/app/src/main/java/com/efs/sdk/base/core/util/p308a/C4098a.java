package com.efs.sdk.base.core.util.p308a;

import android.os.HandlerThread;

/* renamed from: com.efs.sdk.base.core.util.a.a */
/* loaded from: classes.dex */
public final class C4098a {

    /* renamed from: a */
    public static HandlerThread f15284a;

    static {
        HandlerThread handlerThread = new HandlerThread("efs-base", 10);
        f15284a = handlerThread;
        handlerThread.start();
    }
}
