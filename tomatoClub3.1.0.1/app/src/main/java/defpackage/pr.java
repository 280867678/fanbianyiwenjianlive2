package defpackage;

import android.content.Context;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.common.r;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: QueueFileEventStorage.java */
/* renamed from: pr  reason: default package */
/* loaded from: classes2.dex */
public class pr implements kr {
    private final Context a;
    private final File b;
    private final String c;
    private final File d;
    private r e;
    private File f;

    public pr(Context context, File file, String str, String str2) throws IOException {
        this.a = context;
        this.b = file;
        this.c = str2;
        this.d = new File(this.b, str);
        this.e = new r(this.d);
        e();
    }

    private void e() {
        this.f = new File(this.b, this.c);
        if (!this.f.exists()) {
            this.f.mkdirs();
        }
    }

    public OutputStream a(File file) throws IOException {
        throw null;
    }

    @Override // defpackage.kr
    public void a(byte[] bArr) throws IOException {
        this.e.a(bArr);
    }

    @Override // defpackage.kr
    public boolean b() {
        return this.e.o();
    }

    @Override // defpackage.kr
    public List<File> c() {
        return Arrays.asList(this.f.listFiles());
    }

    @Override // defpackage.kr
    public void d() {
        try {
            this.e.close();
        } catch (IOException unused) {
        }
        this.d.delete();
    }

    @Override // defpackage.kr
    public int a() {
        return this.e.q();
    }

    @Override // defpackage.kr
    public void a(String str) throws IOException {
        this.e.close();
        a(this.d, new File(this.f, str));
        this.e = new r(this.d);
    }

    private void a(File file, File file2) throws IOException {
        Throwable th;
        FileInputStream fileInputStream;
        OutputStream outputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            outputStream = a(file2);
            CommonUtils.a(fileInputStream, outputStream, new byte[1024]);
            CommonUtils.a((Closeable) fileInputStream, "Failed to close file input stream");
            CommonUtils.a((Closeable) outputStream, "Failed to close output stream");
            file.delete();
        } catch (Throwable th3) {
            th = th3;
            CommonUtils.a((Closeable) fileInputStream, "Failed to close file input stream");
            CommonUtils.a((Closeable) outputStream, "Failed to close output stream");
            file.delete();
            throw th;
        }
    }

    @Override // defpackage.kr
    public List<File> a(int i) {
        ArrayList arrayList = new ArrayList();
        for (File file : this.f.listFiles()) {
            arrayList.add(file);
            if (arrayList.size() >= i) {
                break;
            }
        }
        return arrayList;
    }

    @Override // defpackage.kr
    public void a(List<File> list) {
        for (File file : list) {
            CommonUtils.c(this.a, String.format("deleting sent analytics file %s", file.getName()));
            file.delete();
        }
    }

    @Override // defpackage.kr
    public boolean a(int i, int i2) {
        return this.e.a(i, i2);
    }
}
