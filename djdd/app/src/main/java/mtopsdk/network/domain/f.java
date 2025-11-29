package mtopsdk.network.domain;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: RequestBody.java */
/* loaded from: classes.dex */
public abstract class f {
    public static f a(String str, byte[] bArr) throws Exception {
        if (bArr != null) {
            return new e(str, bArr);
        }
        throw new NullPointerException("content == null");
    }

    public long a() {
        return -1L;
    }

    public abstract void a(OutputStream outputStream) throws IOException;

    public abstract String b();
}
