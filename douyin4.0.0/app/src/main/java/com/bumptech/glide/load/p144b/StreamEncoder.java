package com.bumptech.glide.load.p144b;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.t */
/* loaded from: classes.dex */
public class StreamEncoder implements Encoder<InputStream> {

    /* renamed from: a */
    private static final String f13387a = "StreamEncoder";

    /* renamed from: b */
    private final ArrayPool f13388b;

    public StreamEncoder(ArrayPool bVar) {
        this.f13388b = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27703a(@NonNull InputStream inputStream, @NonNull File file, @NonNull Options fVar) {
        IOException e;
        byte[] bArr = (byte[]) this.f13388b.mo28226a(65536, byte[].class);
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
                            if (Log.isLoggable(f13387a, 3)) {
                                Log.d(f13387a, "Failed to encode data onto the OutputStream", e);
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            this.f13388b.mo28221a((ArrayPool) bArr);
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
                            this.f13388b.mo28221a((ArrayPool) bArr);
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
            this.f13388b.mo28221a((ArrayPool) bArr);
            return z;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
