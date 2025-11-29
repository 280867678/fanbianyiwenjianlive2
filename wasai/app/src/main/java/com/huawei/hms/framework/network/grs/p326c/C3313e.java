package com.huawei.hms.framework.network.grs.p326c;

import com.huawei.hms.framework.common.Logger;

/* renamed from: com.huawei.hms.framework.network.grs.c.e */
/* loaded from: classes.dex */
public class C3313e {

    /* renamed from: a */
    private static final String f15771a = "e";

    /* renamed from: a */
    public static boolean m8802a(Long l) {
        if (l == null) {
            Logger.m8954v(f15771a, "Method isTimeExpire input param expireTime is null.");
            return true;
        }
        try {
        } catch (NumberFormatException unused) {
            Logger.m8954v(f15771a, "isSpExpire spValue NumberFormatException.");
        }
        if (l.longValue() - System.currentTimeMillis() >= 0) {
            Logger.m8954v(f15771a, "isSpExpire false.");
            return false;
        }
        Logger.m8954v(f15771a, "isSpExpire true.");
        return true;
    }

    /* renamed from: a */
    public static boolean m8801a(Long l, long j) {
        if (l == null) {
            Logger.m8954v(f15771a, "Method isTimeWillExpire input param expireTime is null.");
            return true;
        }
        try {
            if (l.longValue() - (System.currentTimeMillis() + j) >= 0) {
                Logger.m8954v(f15771a, "isSpExpire false.");
                return false;
            }
        } catch (NumberFormatException unused) {
            Logger.m8954v(f15771a, "isSpExpire spValue NumberFormatException.");
        }
        return true;
    }
}
