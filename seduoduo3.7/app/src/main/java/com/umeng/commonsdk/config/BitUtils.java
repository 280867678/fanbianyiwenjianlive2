package com.umeng.commonsdk.config;

/* renamed from: com.umeng.commonsdk.config.a */
/* loaded from: classes2.dex */
public class BitUtils {
    /* renamed from: a */
    public static boolean m7126a(long j, int i) {
        return i >= 0 && i <= 63 && (j & (1 << i)) != 0;
    }
}
