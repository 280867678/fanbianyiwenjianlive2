package p426f.p439w;

import java.io.InputStream;
import java.io.OutputStream;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.w.a */
/* loaded from: classes2.dex */
public final class C7558a {
    /* renamed from: a */
    public static final long m2006a(InputStream inputStream, OutputStream outputStream, int i) {
        C7603l.m1980e(inputStream, "$this$copyTo");
        C7603l.m1980e(outputStream, "out");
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
    public static /* synthetic */ long m2005b(InputStream inputStream, OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return m2006a(inputStream, outputStream, i);
    }
}
