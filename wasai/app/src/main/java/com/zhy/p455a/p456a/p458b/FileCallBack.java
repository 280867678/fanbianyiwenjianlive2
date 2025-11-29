package com.zhy.p455a.p456a.p458b;

import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p054c.Response;

/* renamed from: com.zhy.a.a.b.b */
/* loaded from: classes2.dex */
public abstract class FileCallBack extends AbstractC6804a<File> {

    /* renamed from: a */
    private String f26158a;

    /* renamed from: b */
    private String f26159b;

    public FileCallBack(String str, String str2) {
        this.f26158a = str;
        this.f26159b = str2;
    }

    /* renamed from: a */
    public File parseNetworkResponse(Response acVar, int i) throws Exception {
        return m374b(acVar, i);
    }

    /* renamed from: b */
    public File m374b(Response acVar, final int i) throws IOException {
        InputStream inputStream;
        Throwable th;
        byte[] bArr = new byte[2048];
        FileOutputStream fileOutputStream = null;
        try {
            inputStream = acVar.m21167g().m21144c();
            try {
                final long b = acVar.m21167g().mo21139b();
                long j = 0;
                File file = new File(this.f26158a);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, this.f26159b);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        final long j2 = j + read;
                        fileOutputStream2.write(bArr, 0, read);
                        OkHttpUtils.m396a().m390b().execute(new Runnable() { // from class: com.zhy.a.a.b.b.1
                            @Override // java.lang.Runnable
                            public void run() {
                                FileCallBack bVar = FileCallBack.this;
                                long j3 = b;
                                bVar.inProgress((((float) j2) * 1.0f) / ((float) j3), j3, i);
                            }
                        });
                        j = j2;
                        bArr = bArr;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        try {
                            acVar.m21167g().close();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (IOException unused) {
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
                fileOutputStream2.flush();
                try {
                    acVar.m21167g().close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException unused3) {
                }
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                return file2;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
    }
}
