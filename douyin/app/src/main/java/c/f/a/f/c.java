package c.f.a.f;

import android.os.Environment;
import android.text.TextUtils;
import com.lzy.okgo.model.Progress;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import okhttp3.d0;
import okhttp3.e0;

/* compiled from: FileConvert.java */
/* loaded from: classes2.dex */
public class c implements c.f.a.f.b<File> {

    /* renamed from: d  reason: collision with root package name */
    public static final String f2800d = File.separator + "download" + File.separator;

    /* renamed from: a  reason: collision with root package name */
    private String f2801a;

    /* renamed from: b  reason: collision with root package name */
    private String f2802b;

    /* renamed from: c  reason: collision with root package name */
    private c.f.a.e.c<File> f2803c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileConvert.java */
    /* loaded from: classes2.dex */
    public class a implements Progress.a {
        a() {
        }

        @Override // com.lzy.okgo.model.Progress.a
        public void a(Progress progress) {
            c.this.a(progress);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileConvert.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        final /* synthetic */ Progress o0;

        b(Progress progress) {
            this.o0 = progress;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f2803c.downloadProgress(this.o0);
        }
    }

    public c() {
        this(null);
    }

    public c(String str) {
        this(Environment.getExternalStorageDirectory() + f2800d, str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // c.f.a.f.b
    public File convertResponse(d0 d0Var) throws Throwable {
        InputStream inputStream;
        Throwable th;
        String vVar = d0Var.f0().h().toString();
        if (TextUtils.isEmpty(this.f2801a)) {
            this.f2801a = Environment.getExternalStorageDirectory() + f2800d;
        }
        if (TextUtils.isEmpty(this.f2802b)) {
            this.f2802b = c.f.a.i.b.a(d0Var, vVar);
        }
        File file = new File(this.f2801a);
        c.f.a.i.c.b(file);
        File file2 = new File(file, this.f2802b);
        c.f.a.i.c.e(file2);
        byte[] bArr = new byte[8192];
        FileOutputStream fileOutputStream = null;
        try {
            e0 Q = d0Var.Q();
            if (Q == null) {
                c.f.a.i.c.a((Closeable) null);
                c.f.a.i.c.a((Closeable) null);
                return null;
            }
            inputStream = Q.Q();
            try {
                Progress progress = new Progress();
                progress.totalSize = Q.T();
                progress.fileName = this.f2802b;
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
                            if (this.f2803c != null) {
                                Progress.changeProgress(progress, read, new a());
                            }
                        } else {
                            fileOutputStream2.flush();
                            c.f.a.i.c.a((Closeable) inputStream);
                            c.f.a.i.c.a((Closeable) fileOutputStream2);
                            return file2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        c.f.a.i.c.a((Closeable) inputStream);
                        c.f.a.i.c.a((Closeable) fileOutputStream);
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

    public c(String str, String str2) {
        this.f2801a = str;
        this.f2802b = str2;
    }

    public void a(c.f.a.e.c<File> cVar) {
        this.f2803c = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Progress progress) {
        c.f.a.i.b.a(new b(progress));
    }
}
