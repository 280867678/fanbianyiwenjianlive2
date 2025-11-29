package com.tencent.liteav.basic.util;

/* loaded from: classes5.dex */
public class TXCTimeUtil {
    private static native long nativeGetTimeTick();

    private static native long nativeGetUtcTimeTick();

    public static long getTimeTick() {
        return nativeGetTimeTick();
    }

    public static long getUtcTimeTick() {
        return nativeGetUtcTimeTick();
    }

    static {
        C12462b.m29875e();
    }
}
