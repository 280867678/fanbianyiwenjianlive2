package com.huawei.p290a.p291a.p292a.p297b.p298a;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.huawei.a.a.a.b.a.e */
/* loaded from: classes.dex */
public abstract class AbstractC3167e {
    /* renamed from: a */
    public static void m9512a(InputStream inputStream) {
        m9513a((Closeable) inputStream);
    }

    /* renamed from: a */
    public static void m9511a(OutputStream outputStream) {
        m9513a((Closeable) outputStream);
    }

    /* renamed from: a */
    public static void m9513a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                C3168f.m9506d("IOUtil", "closeSecure IOException");
            }
        }
    }
}
