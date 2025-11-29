package com.lzy.okgo.p257c;

import android.os.Environment;
import android.text.TextUtils;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.p256b.Callback;
import com.lzy.okgo.p262f.HttpUtils;
import com.lzy.okgo.p262f.IOUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import okhttp3.C6415ad;
import okhttp3.ResponseBody;

/* renamed from: com.lzy.okgo.c.c */
/* loaded from: classes2.dex */
public class FileConvert implements Converter<File> {

    /* renamed from: a */
    public static final String f26079a = File.separator + "download" + File.separator;

    /* renamed from: b */
    private String f26080b;

    /* renamed from: c */
    private String f26081c;

    /* renamed from: d */
    private Callback<File> f26082d;

    public FileConvert() {
        this(null);
    }

    public FileConvert(String str) {
        this(Environment.getExternalStorageDirectory() + f26079a, str);
    }

    public FileConvert(String str, String str2) {
        this.f26080b = str;
        this.f26081c = str2;
    }

    /* renamed from: a */
    public void m10340a(Callback<File> cVar) {
        this.f26082d = cVar;
    }

    /* renamed from: a */
    public File convertResponse(C6415ad adVar) throws Throwable {
        InputStream inputStream;
        Throwable th;
        String vVar = adVar.m1857a().m1892a().toString();
        if (TextUtils.isEmpty(this.f26080b)) {
            this.f26080b = Environment.getExternalStorageDirectory() + f26079a;
        }
        if (TextUtils.isEmpty(this.f26081c)) {
            this.f26081c = HttpUtils.m10202a(adVar, vVar);
        }
        File file = new File(this.f26080b);
        IOUtils.m10197a(file);
        File file2 = new File(file, this.f26081c);
        IOUtils.m10145e(file2);
        byte[] bArr = new byte[8192];
        FileOutputStream fileOutputStream = null;
        try {
            ResponseBody h = adVar.m1846h();
            if (h == null) {
                IOUtils.m10198a((Closeable) null);
                IOUtils.m10198a((Closeable) null);
                return null;
            }
            inputStream = h.m1813e();
            try {
                Progress progress = new Progress();
                progress.totalSize = h.mo1570b();
                progress.fileName = this.f26081c;
                progress.filePath = file2.getAbsolutePath();
                progress.status = 2;
                progress.url = vVar;
                progress.tag = vVar;
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read != -1) {
                            fileOutputStream2.write(bArr, 0, read);
                            if (this.f26082d != null) {
                                Progress.changeProgress(progress, read, new Progress.AbstractC4634a() { // from class: com.lzy.okgo.c.c.1
                                    @Override // com.lzy.okgo.model.Progress.AbstractC4634a
                                    /* renamed from: a */
                                    public void mo10085a(Progress progress2) {
                                        FileConvert.this.m10337a(progress2);
                                    }
                                });
                            }
                        } else {
                            fileOutputStream2.flush();
                            IOUtils.m10198a((Closeable) inputStream);
                            IOUtils.m10198a((Closeable) fileOutputStream2);
                            return file2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        IOUtils.m10198a((Closeable) inputStream);
                        IOUtils.m10198a((Closeable) fileOutputStream);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10337a(final Progress progress) {
        HttpUtils.m10207a(new Runnable() { // from class: com.lzy.okgo.c.c.2
            @Override // java.lang.Runnable
            public void run() {
                FileConvert.this.f26082d.downloadProgress(progress);
            }
        });
    }
}
