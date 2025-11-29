package com.p265d.p266a.p269c.p270a;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: com.d.a.c.a.e */
/* loaded from: classes.dex */
final class V2Utils {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10240a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
