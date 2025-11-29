package com;

import android.util.Log;
import arm.h7;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ۢۖۢۢۢۢۢۖۖۢۢۢۢۢۖۢۢۢۖۢۢۖۖۖۖۢۖۢۖۖ */
/* renamed from: com.cH */
/* loaded from: classes6.dex */
public class C3941cH implements h7<InputStream> {

    /* renamed from: a */
    public final AbstractC7969js f11620a;

    public C3941cH(AbstractC7969js jsVar) {
        this.f11620a = jsVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* renamed from: a */
    public boolean m57222a(Object obj, File file, C7637iC iCVar) {
        FileOutputStream fileOutputStream;
        InputStream inputStream = (InputStream) obj;
        byte[] bArr = (byte[]) this.f11620a.mo42131a(65536, byte[].class);
        boolean z = false;
        FileOutputStream fileOutputStream2 = 0;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                    while (true) {
                        try {
                            int read = inputStream.read(bArr);
                            fileOutputStream2 = -1;
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        } catch (IOException unused) {
                            fileOutputStream2 = fileOutputStream;
                            Log.isLoggable("StreamEncoder", 3);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                                fileOutputStream2 = fileOutputStream2;
                            }
                            this.f11620a.mo42128a((AbstractC7969js) bArr);
                            return z;
                        } catch (Throwable th) {
                            th = th;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                            this.f11620a.mo42128a((AbstractC7969js) bArr);
                            throw th;
                        }
                    }
                    fileOutputStream.close();
                    z = true;
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
            }
            this.f11620a.mo42128a((AbstractC7969js) bArr);
            return z;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStream2;
        }
    }
}
