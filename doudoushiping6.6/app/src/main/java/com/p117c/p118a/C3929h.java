package com.p117c.p118a;

import java.nio.ByteBuffer;

/* renamed from: com.c.a.h */
/* loaded from: classes2.dex */
public final class C3929h {
    /* renamed from: a */
    public static long m57267a(ByteBuffer byteBuffer, int i) {
        int f;
        if (i == 1) {
            f = C3928g.m57276f(byteBuffer);
        } else if (i == 2) {
            f = C3928g.m57278d(byteBuffer);
        } else if (i == 3) {
            f = C3928g.m57279c(byteBuffer);
        } else if (i == 4) {
            return C3928g.m57280b(byteBuffer);
        } else {
            if (i == 8) {
                return C3928g.m57274h(byteBuffer);
            }
            throw new RuntimeException("I don't know how to read " + i + " bytes");
        }
        return f;
    }
}
