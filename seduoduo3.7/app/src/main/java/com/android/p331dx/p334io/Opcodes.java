package com.android.p331dx.p334io;

/* renamed from: com.android.dx.io.Opcodes */
/* loaded from: classes.dex */
public final class Opcodes {
    /* renamed from: a */
    public static boolean m34081a(int i) {
        int i2;
        if (i < -1) {
            return false;
        }
        return i == -1 || (i2 = i & 255) == 0 || i2 == 255 || (i & 65280) == 0;
    }
}
