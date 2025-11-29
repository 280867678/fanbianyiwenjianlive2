package com.android.dex.util;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;

/* loaded from: classes.dex */
public final class Unsigned {
    /* renamed from: a */
    public static int m35146a(int i, int i2) {
        if (i == i2) {
            return 0;
        }
        return (((long) i) & 4294967295L) < (((long) i2) & 4294967295L) ? -1 : 1;
    }

    /* renamed from: a */
    public static int m35145a(short s, short s2) {
        if (s == s2) {
            return 0;
        }
        return (s & ISelectionInterface.HELD_NOTHING) < (s2 & ISelectionInterface.HELD_NOTHING) ? -1 : 1;
    }
}
