package p421f.p434w;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6580o;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import p421f.p425s.C7163g;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.w.f */
/* loaded from: classes2.dex */
public class C7221f extends C7220e {
    /* renamed from: a */
    public static byte[] m1884a(File file) {
        C7261l.m1863e(file, "$this$readBytes");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArr = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int read = fileInputStream.read(bArr, i3, i2);
                if (read < 0) {
                    break;
                }
                i2 -= read;
                i3 += read;
            }
            th = null;
            if (i2 > 0) {
                bArr = Arrays.copyOf(bArr, i3);
                C7261l.m1864d(bArr, "java.util.Arrays.copyOf(this, newSize)");
            } else {
                int read2 = fileInputStream.read();
                if (read2 != -1) {
                    C7218c c7218c = new C7218c(C6580o.C6582a.f26768p);
                    c7218c.write(read2);
                    C7216a.m1888b(fileInputStream, c7218c, 0, 2, th);
                    int size = c7218c.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] m1886b = c7218c.m1886b();
                    byte[] copyOf = Arrays.copyOf(bArr, size);
                    C7261l.m1864d(copyOf, "java.util.Arrays.copyOf(this, newSize)");
                    bArr = C7163g.m2033c(m1886b, copyOf, i, 0, c7218c.size());
                }
            }
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                C7217b.m1887a(fileInputStream, th);
            }
        }
    }
}
