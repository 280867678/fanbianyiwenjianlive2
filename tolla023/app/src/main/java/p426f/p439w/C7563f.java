package p426f.p439w;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6922o;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import p426f.p430s.C7505g;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.w.f */
/* loaded from: classes2.dex */
public class C7563f extends C7562e {
    /* renamed from: a */
    public static byte[] m2001a(File file) {
        C7603l.m1980e(file, "$this$readBytes");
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
                C7603l.m1981d(bArr, "java.util.Arrays.copyOf(this, newSize)");
            } else {
                int read2 = fileInputStream.read();
                if (read2 != -1) {
                    C7560c c7560c = new C7560c(C6922o.C6924a.f27526p);
                    c7560c.write(read2);
                    C7558a.m2005b(fileInputStream, c7560c, 0, 2, th);
                    int size = c7560c.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] m2003b = c7560c.m2003b();
                    byte[] copyOf = Arrays.copyOf(bArr, size);
                    C7603l.m1981d(copyOf, "java.util.Arrays.copyOf(this, newSize)");
                    bArr = C7505g.m2157c(m2003b, copyOf, i, 0, c7560c.size());
                }
            }
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                C7559b.m2004a(fileInputStream, th);
            }
        }
    }
}
