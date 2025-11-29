package d.b.a.q.q;

import a.b.a.g0;
import android.util.Log;
import d.b.a.q.d;
import d.b.a.q.k;
import d.b.a.q.p.z.b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: StreamEncoder.java */
/* loaded from: classes.dex */
public class t implements d<InputStream> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6901b = "StreamEncoder";

    /* renamed from: a  reason: collision with root package name */
    private final b f6902a;

    public t(b bVar) {
        this.f6902a = bVar;
    }

    public boolean a(@g0 InputStream inputStream, @g0 File file, @g0 k kVar) {
        Throwable th;
        IOException e2;
        byte[] bArr = (byte[]) this.f6902a.b(b.STANDARD_BUFFER_SIZE_BYTES, byte[].class);
        boolean z = false;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    while (true) {
                        try {
                            int read = inputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, read);
                        } catch (IOException e3) {
                            e2 = e3;
                            fileOutputStream = fileOutputStream2;
                            if (Log.isLoggable(f6901b, 3)) {
                                Log.d(f6901b, "Failed to encode data onto the OutputStream", e2);
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            this.f6902a.put(bArr);
                            return z;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            this.f6902a.put(bArr);
                            throw th;
                        }
                    }
                    fileOutputStream2.close();
                    z = true;
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            } catch (IOException e4) {
                e2 = e4;
            }
            this.f6902a.put(bArr);
            return z;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
