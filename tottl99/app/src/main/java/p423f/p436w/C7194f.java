package p423f.p436w;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6553o;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import p423f.p427s.C7136g;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.w.f */
/* loaded from: classes2.dex */
public class C7194f extends C7193e {
    /* renamed from: a */
    public static byte[] m30591a(File file) {
        C7234l.m30617e(file, "$this$readBytes");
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
                C7234l.m30616d(bArr, "java.util.Arrays.copyOf(this, newSize)");
            } else {
                int read2 = fileInputStream.read();
                if (read2 != -1) {
                    C7191c c7191c = new C7191c(C6553o.C6555a.f24607p);
                    c7191c.write(read2);
                    C7189a.m30587b(fileInputStream, c7191c, 0, 2, th);
                    int size = c7191c.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] mo25008b = c7191c.mo25008b();
                    byte[] copyOf = Arrays.copyOf(bArr, size);
                    C7234l.m30616d(copyOf, "java.util.Arrays.copyOf(this, newSize)");
                    bArr = C7136g.m30433c(mo25008b, copyOf, i, 0, c7191c.size());
                }
            }
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                C7190b.m30588a(fileInputStream, th);
            }
        }
    }
}
