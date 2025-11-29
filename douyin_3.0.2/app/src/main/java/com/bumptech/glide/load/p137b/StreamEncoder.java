package com.bumptech.glide.load.p137b;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.t */
/* loaded from: classes.dex */
public class StreamEncoder implements Encoder<InputStream> {

    /* renamed from: a */
    private static final String f11643a = "StreamEncoder";

    /* renamed from: b */
    private final ArrayPool f11644b;

    public StreamEncoder(ArrayPool bVar) {
        this.f11644b = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24570a(@NonNull InputStream inputStream, @NonNull File file, @NonNull Options fVar) {
        IOException e;
        byte[] bArr = (byte[]) this.f11644b.mo25093a(65536, byte[].class);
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
                            if (Log.isLoggable(f11643a, 3)) {
                                Log.d(f11643a, "Failed to encode data onto the OutputStream", e);
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            this.f11644b.mo25088a((ArrayPool) bArr);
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
                            this.f11644b.mo25088a((ArrayPool) bArr);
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
            this.f11644b.mo25088a((ArrayPool) bArr);
            return z;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
