package tencent.p429n2;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import tencent.p212g2.AbstractC2086d;
import tencent.p212g2.Options;
import tencent.p336k2.ArrayPool;

/* renamed from: tencent.n2.t */
/* loaded from: classes.dex */
public class StreamEncoder implements AbstractC2086d<InputStream> {

    /* renamed from: a */
    public final ArrayPool f14253a;

    public StreamEncoder(ArrayPool bVar) {
        this.f14253a = bVar;
    }

    @Override // tencent.p212g2.AbstractC2086d
    /* renamed from: a */
    public boolean mo3147a(InputStream inputStream, File file, Options oVar) {
        Throwable th;
        FileOutputStream fileOutputStream;
        IOException e;
        InputStream inputStream2 = inputStream;
        byte[] bArr = (byte[]) this.f14253a.mo7537e(65536, byte[].class);
        boolean z = false;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                    while (true) {
                        try {
                            int read = inputStream2.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStream2 = fileOutputStream;
                            if (Log.isLoggable("StreamEncoder", 3)) {
                                Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                            }
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            this.f14253a.mo7538d(bArr);
                            return z;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            this.f14253a.mo7538d(bArr);
                            throw th;
                        }
                    }
                    fileOutputStream.close();
                    z = true;
                    fileOutputStream.close();
                } catch (IOException unused2) {
                }
            } catch (IOException e3) {
                e = e3;
            }
            this.f14253a.mo7538d(bArr);
            return z;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = fileOutputStream2;
        }
    }
}
