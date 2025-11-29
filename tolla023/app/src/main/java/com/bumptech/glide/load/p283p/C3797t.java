package com.bumptech.glide.load.p283p;

import android.util.Log;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.AbstractC3571d;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.t */
/* loaded from: classes.dex */
public class C3797t implements AbstractC3571d<InputStream> {

    /* renamed from: a */
    private final AbstractC3627b f14663a;

    public C3797t(AbstractC3627b abstractC3627b) {
        this.f14663a = abstractC3627b;
    }

    @Override // com.bumptech.glide.load.AbstractC3571d
    /* renamed from: c */
    public boolean mo14284a(InputStream inputStream, File file, C3615j c3615j) {
        byte[] bArr = (byte[]) this.f14663a.mo14797e(BufferedRandomAccessFile.BuffSz_, byte[].class);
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
                            this.f14663a.put(bArr);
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
                            this.f14663a.put(bArr);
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
            this.f14663a.put(bArr);
            return z;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
