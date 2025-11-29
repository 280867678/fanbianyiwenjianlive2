package com.efs.sdk.net.p315a.p316a;

import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.efs.sdk.net.a.a.i */
/* loaded from: classes.dex */
public final class C4252i {
    /* renamed from: a */
    public static void m13360a(InputStream inputStream, OutputStream outputStream, byte[] bArr) {
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }
}
