package com.qq.e.ads.cfg;

import com.qq.e.comm.util.GDTLogger;

/* loaded from: classes6.dex */
public class MultiProcessFlag {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f4036a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f4037b;

    public static boolean isMultiProcess() {
        return f4036a;
    }

    public static void setMultiProcess(boolean z) {
        if (f4037b) {
            GDTLogger.w("MultiProcessFlag已经设置过，再次设置无效");
            return;
        }
        f4037b = true;
        f4036a = z;
    }
}
