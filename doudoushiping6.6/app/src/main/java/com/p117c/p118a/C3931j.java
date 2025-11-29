package com.p117c.p118a;

import java.nio.ByteBuffer;

/* renamed from: com.c.a.j */
/* loaded from: classes2.dex */
public final class C3931j {
    /* renamed from: a */
    public static void m57251a(long j, ByteBuffer byteBuffer, int i) {
        if (i == 1) {
            C3930i.m57254d(byteBuffer, (int) (j & 255));
        } else if (i == 2) {
            C3930i.m57261b(byteBuffer, (int) (j & 65535));
        } else if (i == 3) {
            C3930i.m57265a(byteBuffer, (int) (j & 16777215));
        } else if (i == 4) {
            C3930i.m57260b(byteBuffer, j);
        } else if (i == 8) {
            C3930i.m57264a(byteBuffer, j);
        } else {
            throw new RuntimeException("I don't know how to read " + i + " bytes");
        }
    }
}
