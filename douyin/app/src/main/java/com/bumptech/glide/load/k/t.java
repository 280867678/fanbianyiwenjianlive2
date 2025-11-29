package com.bumptech.glide.load.k;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.a;
import com.bumptech.glide.load.engine.z.b;
import com.bumptech.glide.load.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: StreamEncoder.java */
/* loaded from: classes.dex */
public class t implements a<InputStream> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f3988b = "StreamEncoder";

    /* renamed from: a  reason: collision with root package name */
    private final b f3989a;

    public t(b bVar) {
        this.f3989a = bVar;
    }

    public boolean a(@NonNull InputStream inputStream, @NonNull File file, @NonNull f fVar) {
        Throwable th;
        IOException e;
        byte[] bArr = (byte[]) this.f3989a.b(65536, byte[].class);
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
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStream = fileOutputStream2;
                            if (Log.isLoggable(f3988b, 3)) {
                                Log.d(f3988b, "Failed to encode data onto the OutputStream", e);
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            this.f3989a.put(bArr);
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
                            this.f3989a.put(bArr);
                            throw th;
                        }
                    }
                    fileOutputStream2.close();
                    z = true;
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            } catch (IOException e3) {
                e = e3;
            }
            this.f3989a.put(bArr);
            return z;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
