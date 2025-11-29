package com.google.android.exoplayer2.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class RepeatModeUtil {

    /* renamed from: a */
    public static final int f18326a = 0;

    /* renamed from: b */
    public static final int f18327b = 1;

    /* renamed from: c */
    public static final int f18328c = 2;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface RepeatToggleModes {
    }

    /* renamed from: b */
    public static boolean m20409b(int i, int i2) {
        switch (i) {
            case 0:
                return true;
            case 1:
                return (i2 & 1) != 0;
            case 2:
                return (i2 & 2) != 0;
            default:
                return false;
        }
    }

    private RepeatModeUtil() {
    }

    /* renamed from: a */
    public static int m20410a(int i, int i2) {
        for (int i3 = 1; i3 <= 2; i3++) {
            int i4 = (i + i3) % 3;
            if (m20409b(i4, i2)) {
                return i4;
            }
        }
        return i;
    }
}
