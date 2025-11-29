package com.efs.sdk.base.core.util.p307a;

import android.os.HandlerThread;

/* renamed from: com.efs.sdk.base.core.util.a.a */
/* loaded from: classes.dex */
public final class C4119a {

    /* renamed from: a */
    public static HandlerThread f15295a;

    static {
        HandlerThread handlerThread = new HandlerThread("efs-base", 10);
        f15295a = handlerThread;
        handlerThread.start();
    }
}
