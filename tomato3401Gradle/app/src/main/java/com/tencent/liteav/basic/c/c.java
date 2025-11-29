package com.tencent.liteav.basic.c;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.liteav.basic.util.a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: HttpFileUtil.java */
/* loaded from: classes3.dex */
public class c extends a {

    /* renamed from: b  reason: collision with root package name */
    private Context f792b;
    private String c;
    private String d;
    private String e;
    private b f;
    private long g;
    private long h;
    private boolean i;

    public c(Context context, String str, String str2, String str3, b bVar, boolean z) {
        this.f792b = context;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = bVar;
        this.i = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c2 A[Catch: IOException -> 0x01d3, TryCatch #5 {IOException -> 0x01d3, blocks: (B:121:0x01bd, B:123:0x01c2, B:125:0x01c7, B:126:0x01ca, B:128:0x01ce), top: B:158:0x01bd }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c7 A[Catch: IOException -> 0x01d3, TryCatch #5 {IOException -> 0x01d3, blocks: (B:121:0x01bd, B:123:0x01c2, B:125:0x01c7, B:126:0x01ca, B:128:0x01ce), top: B:158:0x01bd }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ce A[Catch: IOException -> 0x01d3, TRY_LEAVE, TryCatch #5 {IOException -> 0x01d3, blocks: (B:121:0x01bd, B:123:0x01c2, B:125:0x01c7, B:126:0x01ca, B:128:0x01ce), top: B:158:0x01bd }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01db A[Catch: IOException -> 0x0197, TRY_ENTER, TryCatch #1 {IOException -> 0x0197, blocks: (B:101:0x0193, B:104:0x019b, B:106:0x01a0, B:107:0x01a3, B:109:0x01a7, B:110:0x01a9, B:135:0x01db, B:137:0x01e0, B:139:0x01e5, B:140:0x01e8, B:142:0x01ec), top: B:154:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e0 A[Catch: IOException -> 0x0197, TryCatch #1 {IOException -> 0x0197, blocks: (B:101:0x0193, B:104:0x019b, B:106:0x01a0, B:107:0x01a3, B:109:0x01a7, B:110:0x01a9, B:135:0x01db, B:137:0x01e0, B:139:0x01e5, B:140:0x01e8, B:142:0x01ec), top: B:154:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e5 A[Catch: IOException -> 0x0197, TryCatch #1 {IOException -> 0x0197, blocks: (B:101:0x0193, B:104:0x019b, B:106:0x01a0, B:107:0x01a3, B:109:0x01a7, B:110:0x01a9, B:135:0x01db, B:137:0x01e0, B:139:0x01e5, B:140:0x01e8, B:142:0x01ec), top: B:154:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ec A[Catch: IOException -> 0x0197, TRY_LEAVE, TryCatch #1 {IOException -> 0x0197, blocks: (B:101:0x0193, B:104:0x019b, B:106:0x01a0, B:107:0x01a3, B:109:0x01a7, B:110:0x01a9, B:135:0x01db, B:137:0x01e0, B:139:0x01e5, B:140:0x01e8, B:142:0x01ec), top: B:154:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v63, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.tencent.liteav.basic.c.d] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        String str;
        b bVar;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        Exception e;
        b bVar2;
        Exception exc;
        InputStream inputStream2;
        Throwable th;
        String str2;
        b bVar3;
        int i = 0;
        FileOutputStream fileOutputStream = null;
        if (!a.a(this.f792b) || TextUtils.isEmpty(this.c) || TextUtils.isEmpty(this.d) || TextUtils.isEmpty(this.e) || !this.c.startsWith("http")) {
            a(null, 0);
            return;
        }
        File file = new File(this.d);
        if (!file.exists()) {
            file.mkdirs();
        } else if (file.isFile() && (bVar3 = this.f) != null) {
            bVar3.a(file, null);
            return;
        }
        String str3 = this.d + File.separator + this.e;
        File file2 = new File(str3);
        try {
            try {
                if (file2.exists()) {
                    try {
                        file2.delete();
                    } catch (Exception e2) {
                        httpURLConnection = null;
                        inputStream = null;
                        e = e2;
                        z = false;
                        if (fileOutputStream != null) {
                        }
                        if (inputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        str = e;
                        if (this.f != null) {
                        }
                        if (z) {
                        }
                        bVar.a(file2, null);
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = null;
                        inputStream2 = null;
                        if (fileOutputStream != null) {
                        }
                        if (inputStream2 != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        if (this.f != null) {
                        }
                        throw th;
                    }
                }
                file2.createNewFile();
                httpURLConnection = (HttpURLConnection) new URL(this.c).openConnection();
                try {
                    try {
                        httpURLConnection.setConnectTimeout(30000);
                        httpURLConnection.setReadTimeout(30000);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setRequestMethod("GET");
                        int responseCode = httpURLConnection.getResponseCode();
                        z = httpURLConnection.getResponseCode() == 200;
                        try {
                            if (z) {
                                if (this.i) {
                                    try {
                                        this.g = httpURLConnection.getContentLength();
                                        if (this.g <= 0) {
                                            if (this.f != null) {
                                                this.f.a(file2, null);
                                            }
                                            if (httpURLConnection != null) {
                                                try {
                                                    httpURLConnection.disconnect();
                                                } catch (IOException unused) {
                                                    return;
                                                }
                                            }
                                            if (this.f != null) {
                                                this.f.a();
                                                return;
                                            }
                                            return;
                                        } else if (!a.a(this.g)) {
                                            if (this.f != null) {
                                                this.f.a(file2, null);
                                            }
                                            if (httpURLConnection != null) {
                                                try {
                                                    httpURLConnection.disconnect();
                                                } catch (IOException unused2) {
                                                    return;
                                                }
                                            }
                                            if (this.f != null) {
                                                this.f.a();
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        inputStream = null;
                                        if (fileOutputStream != null) {
                                        }
                                        if (inputStream != null) {
                                        }
                                        if (httpURLConnection != null) {
                                        }
                                        str = e;
                                        if (this.f != null) {
                                        }
                                        if (z) {
                                        }
                                        bVar.a(file2, null);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStream2 = null;
                                        if (fileOutputStream != null) {
                                        }
                                        if (inputStream2 != null) {
                                        }
                                        if (httpURLConnection != null) {
                                        }
                                        if (this.f != null) {
                                        }
                                        throw th;
                                    }
                                }
                                inputStream = httpURLConnection.getInputStream();
                                try {
                                    byte[] bArr = new byte[8192];
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                                    try {
                                        this.h = 0L;
                                        while (true) {
                                            int read = inputStream.read(bArr);
                                            if (read == -1) {
                                                break;
                                            }
                                            fileOutputStream2.write(bArr, i, read);
                                            if (this.i) {
                                                int i2 = (int) ((this.h * 100) / this.g);
                                                fileOutputStream = fileOutputStream2;
                                                try {
                                                    this.h += read;
                                                    int i3 = (int) ((this.h * 100) / this.g);
                                                    if (!(i2 == i3 || this.f == null)) {
                                                        this.f.a(i3);
                                                    }
                                                    fileOutputStream2 = fileOutputStream;
                                                    i = 0;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    if (fileOutputStream != null) {
                                                    }
                                                    if (inputStream != null) {
                                                    }
                                                    if (httpURLConnection != null) {
                                                    }
                                                    str = e;
                                                    if (this.f != null) {
                                                    }
                                                    if (z) {
                                                    }
                                                    bVar.a(file2, null);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    inputStream2 = inputStream;
                                                    if (fileOutputStream != null) {
                                                    }
                                                    if (inputStream2 != null) {
                                                    }
                                                    if (httpURLConnection != null) {
                                                    }
                                                    if (this.f != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                        }
                                        fileOutputStream = fileOutputStream2;
                                        fileOutputStream.flush();
                                        if (this.f != null) {
                                            this.f.a(100);
                                            this.f.a(file2);
                                        }
                                        str2 = null;
                                    } catch (Exception e5) {
                                        e = e5;
                                        fileOutputStream = fileOutputStream2;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fileOutputStream = fileOutputStream2;
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    fileOutputStream = null;
                                } catch (Throwable th6) {
                                    th = th6;
                                    inputStream2 = inputStream;
                                    fileOutputStream = null;
                                }
                            } else {
                                str2 = new d("http status got exception. code = " + responseCode);
                                fileOutputStream = null;
                                inputStream = null;
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            str = str2;
                        } catch (Exception e7) {
                            e = e7;
                            fileOutputStream = null;
                            inputStream = null;
                        }
                    } catch (Exception e8) {
                        fileOutputStream = null;
                        exc = e8;
                        inputStream = null;
                        e = exc;
                        z = false;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        str = e;
                        if (this.f != null) {
                            bVar2 = this.f;
                            str3 = e;
                            bVar2.a();
                            str = str3;
                        }
                        if (z) {
                        }
                        bVar.a(file2, null);
                    }
                } catch (Throwable th7) {
                    th = th7;
                    fileOutputStream = null;
                    inputStream2 = null;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                            throw th;
                        }
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (this.f != null) {
                        this.f.a();
                    }
                    throw th;
                }
            } catch (IOException unused4) {
                str = str3;
            }
        } catch (Exception e9) {
            fileOutputStream = null;
            httpURLConnection = null;
            exc = e9;
        } catch (Throwable th8) {
            th = th8;
            fileOutputStream = null;
            httpURLConnection = null;
        }
        if (this.f != null) {
            bVar2 = this.f;
            str3 = str2;
            bVar2.a();
            str = str3;
        }
        if ((z || str != null) && (bVar = this.f) != null) {
            bVar.a(file2, null);
        }
    }

    private void a(Exception exc, int i) {
        b bVar = this.f;
        if (bVar != null) {
            bVar.a(null, exc);
        }
        this.f = null;
    }
}
