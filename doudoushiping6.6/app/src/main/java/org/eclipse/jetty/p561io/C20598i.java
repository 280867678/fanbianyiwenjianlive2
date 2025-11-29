package org.eclipse.jetty.p561io;

import org.eclipse.jetty.p561io.Buffers;

/* renamed from: org.eclipse.jetty.io.i */
/* loaded from: classes.dex */
public class C20598i {
    /* renamed from: a */
    public static Buffers m5408a(Buffers.Type type, int i, Buffers.Type type2, int i2, Buffers.Type type3, int i3) {
        if (i3 >= 0) {
            return new C20607p(type, i, type2, i2, type3, i3);
        }
        return new C20609r(type, i, type2, i2, type3);
    }
}
