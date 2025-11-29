package p421f.p434w;

import java.io.InputStream;
import java.io.OutputStream;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.w.a */
/* loaded from: classes2.dex */
public final class C7216a {
    /* renamed from: a */
    public static final long m1889a(InputStream inputStream, OutputStream outputStream, int i) {
        C7261l.m1863e(inputStream, "$this$copyTo");
        C7261l.m1863e(outputStream, "out");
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
    public static /* synthetic */ long m1888b(InputStream inputStream, OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return m1889a(inputStream, outputStream, i);
    }
}
