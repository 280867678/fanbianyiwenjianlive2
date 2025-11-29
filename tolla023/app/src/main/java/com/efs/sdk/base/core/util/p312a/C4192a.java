package com.efs.sdk.base.core.util.p312a;

import android.os.HandlerThread;

/* renamed from: com.efs.sdk.base.core.util.a.a */
/* loaded from: classes.dex */
public final class C4192a {

    /* renamed from: a */
    public static HandlerThread f15468a;

    static {
        HandlerThread handlerThread = new HandlerThread("efs-base", 10);
        f15468a = handlerThread;
        handlerThread.start();
    }
}
