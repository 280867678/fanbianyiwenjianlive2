package com.efs.sdk.base.core.util.concurrent;

import android.os.HandlerThread;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static HandlerThread f1245a;

    static {
        HandlerThread handlerThread = new HandlerThread("efs-base", 10);
        f1245a = handlerThread;
        handlerThread.start();
    }
}
