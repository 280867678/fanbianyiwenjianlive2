package com.lzy.okgo.p281c;

import android.os.Environment;
import android.text.TextUtils;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.p286f.HttpUtils;
import com.lzy.okgo.p286f.IOUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import okhttp3.C7483ad;
import okhttp3.ResponseBody;

/* renamed from: com.lzy.okgo.c.c */
/* loaded from: classes2.dex */
public class FileConvert implements Converter<File> {

    /* renamed from: a */
    public static final String f28263a = File.separator + "download" + File.separator;

    /* renamed from: b */
    private String f28264b;

    /* renamed from: c */
    private String f28265c;

    /* renamed from: d */
    private Callback<File> f28266d;

    public FileConvert() {
        this(null);
    }

    public FileConvert(String str) {
        this(Environment.getExternalStorageDirectory() + f28263a, str);
    }

    public FileConvert(String str, String str2) {
        this.f28264b = str;
        this.f28265c = str2;
    }

    /* renamed from: a */
    public void m12753a(Callback<File> cVar) {
        this.f28266d = cVar;
    }

    /* renamed from: a */
    public File convertResponse(C7483ad adVar) throws Throwable {
        InputStream inputStream;
        Throwable th;
        String vVar = adVar.m1857a().m1892a().toString();
        if (TextUtils.isEmpty(this.f28264b)) {
            this.f28264b = Environment.getExternalStorageDirectory() + f28263a;
        }
        if (TextUtils.isEmpty(this.f28265c)) {
            this.f28265c = HttpUtils.m12615a(adVar, vVar);
        }
        File file = new File(this.f28264b);
        IOUtils.m12609a(file);
        File file2 = new File(file, this.f28265c);
        IOUtils.m12557e(file2);
        byte[] bArr = new byte[8192];
        FileOutputStream fileOutputStream = null;
        try {
            ResponseBody h = adVar.m1846h();
            if (h == null) {
                IOUtils.m12610a((Closeable) null);
                IOUtils.m12610a((Closeable) null);
                return null;
            }
            inputStream = h.m1813e();
            try {
                Progress progress = new Progress();
                progress.totalSize = h.mo1570b();
                progress.fileName = this.f28265c;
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
                            if (this.f28266d != null) {
                                Progress.changeProgress(progress, read, new Progress.AbstractC5023a() { // from class: com.lzy.okgo.c.c.1
                                    @Override // com.lzy.okgo.model.Progress.AbstractC5023a
                                    /* renamed from: a */
                                    public void mo12497a(Progress progress2) {
                                        FileConvert.this.m12750a(progress2);
                                    }
                                });
                            }
                        } else {
                            fileOutputStream2.flush();
                            IOUtils.m12610a((Closeable) inputStream);
                            IOUtils.m12610a((Closeable) fileOutputStream2);
                            return file2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        IOUtils.m12610a((Closeable) inputStream);
                        IOUtils.m12610a((Closeable) fileOutputStream);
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
    public void m12750a(final Progress progress) {
        HttpUtils.m12620a(new Runnable() { // from class: com.lzy.okgo.c.c.2
            @Override // java.lang.Runnable
            public void run() {
                FileConvert.this.f28266d.downloadProgress(progress);
            }
        });
    }
}
