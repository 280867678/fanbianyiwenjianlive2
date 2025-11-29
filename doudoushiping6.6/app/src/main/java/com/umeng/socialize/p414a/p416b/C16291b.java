package com.umeng.socialize.p414a.p416b;

import android.os.Environment;
import android.text.TextUtils;
import com.umeng.socialize.utils.C16502a;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16508g;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.umeng.socialize.a.b.b */
/* loaded from: classes5.dex */
public class C16291b {

    /* renamed from: b */
    private static C16291b f50765b = new C16291b();

    /* renamed from: a */
    private String f50766a;

    private C16291b() {
        this.f50766a = "";
        try {
            this.f50766a = C16502a.m22599a().getCacheDir().getCanonicalPath();
        } catch (IOException e) {
            C16504c.m22575c(C16508g.f51773f + e.getMessage());
        }
    }

    /* renamed from: a */
    public static C16291b m23297a() {
        C16291b bVar = f50765b;
        return bVar == null ? new C16291b() : bVar;
    }

    /* renamed from: b */
    public File m23295b() throws IOException {
        C16288a.m23300b();
        File file = new File(m23294c(), m23293d());
        if (file.exists()) {
            file.delete();
        }
        file.createNewFile();
        return file;
    }

    /* renamed from: c */
    public File m23294c() throws IOException {
        String str;
        if (Environment.getExternalStorageDirectory() != null && !TextUtils.isEmpty(Environment.getExternalStorageDirectory().getCanonicalPath())) {
            str = Environment.getExternalStorageDirectory().getCanonicalPath();
        } else if (!TextUtils.isEmpty(this.f50766a)) {
            str = this.f50766a;
            C16504c.m22575c(C16508g.f51736D);
        } else {
            throw new IOException("dirpath is unknow");
        }
        File file = new File(str + C16292c.f50772f);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* renamed from: a */
    public byte[] m23296a(File file) {
        FileInputStream fileInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        Error e;
        FileNotFoundException e2;
        IOException e3;
        try {
            try {
                fileInputStream = new FileInputStream((File) file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e4) {
            e2 = e4;
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (IOException e5) {
            e3 = e5;
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Error e6) {
            e = e6;
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
            file = 0;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                } catch (IOException e7) {
                    C16504c.m22575c(C16508g.f51774g + e7.getMessage());
                }
                return byteArray;
            } catch (FileNotFoundException e8) {
                e2 = e8;
                C16504c.m22575c(C16508g.f51774g + e2.getMessage());
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e9) {
                        C16504c.m22575c(C16508g.f51774g + e9.getMessage());
                        return null;
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                return null;
            } catch (IOException e10) {
                e3 = e10;
                C16504c.m22575c(C16508g.f51774g + e3.getMessage());
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e11) {
                        C16504c.m22575c(C16508g.f51774g + e11.getMessage());
                        return null;
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                return null;
            } catch (Error e12) {
                e = e12;
                C16504c.m22575c(C16508g.f51774g + e.getMessage());
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e13) {
                        C16504c.m22575c(C16508g.f51774g + e13.getMessage());
                        return null;
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                return null;
            }
        } catch (FileNotFoundException e14) {
            e2 = e14;
            byteArrayOutputStream = null;
        } catch (IOException e15) {
            e3 = e15;
            byteArrayOutputStream = null;
        } catch (Error e16) {
            e = e16;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            file = 0;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e17) {
                    C16504c.m22575c(C16508g.f51774g + e17.getMessage());
                    throw th;
                }
            }
            if (file != 0) {
                file.close();
            }
            throw th;
        }
    }

    /* renamed from: d */
    public String m23293d() {
        return C16506e.m22525e(String.valueOf(System.currentTimeMillis()));
    }
}
