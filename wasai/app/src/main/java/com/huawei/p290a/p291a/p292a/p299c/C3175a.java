package com.huawei.p290a.p291a.p292a.p299c;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.huawei.a.a.a.c.a */
/* loaded from: classes.dex */
public class C3175a {
    /* renamed from: a */
    public static void m9486a(InputStream inputStream) {
        m9487a((Closeable) inputStream);
    }

    /* renamed from: a */
    public static void m9485a(OutputStream outputStream) {
        m9487a((Closeable) outputStream);
    }

    /* renamed from: a */
    public static void m9487a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                Log.e("IOUtil", "closeSecure IOException");
            }
        }
    }
}
