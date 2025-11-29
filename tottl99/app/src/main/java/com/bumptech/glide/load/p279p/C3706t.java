package com.bumptech.glide.load.p279p;

import android.util.Log;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.AbstractC3480d;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.t */
/* loaded from: classes.dex */
public class C3706t implements AbstractC3480d<InputStream> {

    /* renamed from: a */
    private final AbstractC3536b f14484a;

    public C3706t(AbstractC3536b abstractC3536b) {
        this.f14484a = abstractC3536b;
    }

    @Override // com.bumptech.glide.load.AbstractC3480d
    /* renamed from: c */
    public boolean mo12838a(InputStream inputStream, File file, C3524j c3524j) {
        byte[] bArr = (byte[]) this.f14484a.mo13025e(BufferedRandomAccessFile.BuffSz_, byte[].class);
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
                        } catch (IOException e) {
                            e = e;
                            fileOutputStream = fileOutputStream2;
                            if (Log.isLoggable("StreamEncoder", 3)) {
                                Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            this.f14484a.put(bArr);
                            return z;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            this.f14484a.put(bArr);
                            throw th;
                        }
                    }
                    fileOutputStream2.close();
                    z = true;
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            } catch (IOException e2) {
                e = e2;
            }
            this.f14484a.put(bArr);
            return z;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
