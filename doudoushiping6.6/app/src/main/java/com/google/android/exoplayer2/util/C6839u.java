package com.google.android.exoplayer2.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.util.u */
/* loaded from: classes4.dex */
public final class C6839u {

    /* renamed from: a */
    public static final int f22640a = 0;

    /* renamed from: b */
    public static final int f22641b = 1;

    /* renamed from: c */
    public static final int f22642c = 2;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.util.u$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6840a {
    }

    /* renamed from: b */
    public static boolean m47555b(int i, int i2) {
        if (i != 0) {
            return i != 1 ? i == 2 && (i2 & 2) != 0 : (i2 & 1) != 0;
        }
        return true;
    }

    private C6839u() {
    }

    /* renamed from: a */
    public static int m47556a(int i, int i2) {
        for (int i3 = 1; i3 <= 2; i3++) {
            int i4 = (i + i3) % 3;
            if (m47555b(i4, i2)) {
                return i4;
            }
        }
        return i;
    }
}
