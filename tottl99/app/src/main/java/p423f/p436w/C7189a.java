package p423f.p436w;

import java.io.InputStream;
import java.io.OutputStream;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.w.a */
/* loaded from: classes2.dex */
public final class C7189a {
    /* renamed from: a */
    public static final long m30586a(InputStream inputStream, OutputStream outputStream, int i) {
        C7234l.m30617e(inputStream, "$this$copyTo");
        C7234l.m30617e(outputStream, "out");
        byte[] bArr = new byte[i];
        int read = inputStream.read(bArr);
        long j = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j += read;
            read = inputStream.read(bArr);
        }
        return j;
    }

    /* renamed from: b */
    public static /* synthetic */ long m30587b(InputStream inputStream, OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return m30586a(inputStream, outputStream, i);
    }
}
