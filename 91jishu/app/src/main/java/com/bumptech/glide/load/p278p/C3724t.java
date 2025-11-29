package com.bumptech.glide.load.p278p;

import android.util.Log;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.AbstractC3498d;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.t */
/* loaded from: classes.dex */
public class C3724t implements AbstractC3498d<InputStream> {

    /* renamed from: a */
    private final AbstractC3554b f14490a;

    public C3724t(AbstractC3554b abstractC3554b) {
        this.f14490a = abstractC3554b;
    }

    @Override // com.bumptech.glide.load.AbstractC3498d
    /* renamed from: c */
    public boolean mo13373a(InputStream inputStream, File file, C3542j c3542j) {
        byte[] bArr = (byte[]) this.f14490a.mo13886e(BufferedRandomAccessFile.BuffSz_, byte[].class);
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
                            this.f14490a.put(bArr);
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
                            this.f14490a.put(bArr);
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
            this.f14490a.put(bArr);
            return z;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
