package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.lody.virtual.remote.InstalledAppInfo;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Hashing {
    /* renamed from: a */
    public static int m18434a(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    /* renamed from: a */
    public static boolean m18432a(int i, int i2, double d) {
        return ((double) i) > d * ((double) i2) && i2 < 1073741824;
    }

    /* renamed from: a */
    public static int m18431a(Object obj) {
        return m18434a(obj == null ? 0 : obj.hashCode());
    }

    /* renamed from: a */
    public static int m18433a(int i, double d) {
        int max = Math.max(i, 2);
        int highestOneBit = Integer.highestOneBit(max);
        if (max <= ((int) (d * highestOneBit))) {
            return highestOneBit;
        }
        int i2 = highestOneBit << 1;
        return i2 > 0 ? i2 : InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
    }
}
