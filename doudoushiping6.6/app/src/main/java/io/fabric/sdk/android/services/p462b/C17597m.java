package io.fabric.sdk.android.services.p462b;

import android.content.Context;
import io.fabric.sdk.android.services.common.C17633q;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: io.fabric.sdk.android.services.b.m */
/* loaded from: classes.dex */
public class C17597m implements AbstractC17591g {

    /* renamed from: a */
    private final Context f55829a;

    /* renamed from: b */
    private final File f55830b;

    /* renamed from: c */
    private final String f55831c;

    /* renamed from: d */
    private final File f55832d;

    /* renamed from: e */
    private C17633q f55833e;

    /* renamed from: f */
    private File f55834f;

    public C17597m(Context context, File file, String str, String str2) throws IOException {
        this.f55829a = context;
        this.f55830b = file;
        this.f55831c = str2;
        this.f55832d = new File(this.f55830b, str);
        this.f55833e = new C17633q(this.f55832d);
        m17937g();
    }

    /* renamed from: g */
    private void m17937g() {
        this.f55834f = new File(this.f55830b, this.f55831c);
        if (!this.f55834f.exists()) {
            this.f55834f.mkdirs();
        }
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: a */
    public void mo17943a(byte[] bArr) throws IOException {
        this.f55833e.m17780a(bArr);
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: a */
    public int mo17950a() {
        return this.f55833e.m17791a();
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: a */
    public void mo17945a(String str) throws IOException {
        this.f55833e.close();
        m17946a(this.f55832d, new File(this.f55834f, str));
        this.f55833e = new C17633q(this.f55832d);
    }

    /* renamed from: a */
    private void m17946a(File file, File file2) throws IOException {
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
            outputStream = mo17947a(file2);
            CommonUtils.m17904a(fileInputStream, outputStream, new byte[1024]);
            CommonUtils.m17908a((Closeable) fileInputStream, "Failed to close file input stream");
            CommonUtils.m17908a((Closeable) outputStream, "Failed to close output stream");
            file.delete();
        } catch (Throwable th3) {
            th = th3;
            CommonUtils.m17908a((Closeable) fileInputStream, "Failed to close file input stream");
            CommonUtils.m17908a((Closeable) outputStream, "Failed to close output stream");
            file.delete();
            throw th;
        }
    }

    /* renamed from: a */
    public OutputStream mo17947a(File file) throws IOException {
        return new FileOutputStream(file);
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: c */
    public File mo17941c() {
        return this.f55830b;
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: d */
    public File mo17940d() {
        return this.f55834f;
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: a */
    public List<File> mo17949a(int i) {
        ArrayList arrayList = new ArrayList();
        for (File file : this.f55834f.listFiles()) {
            arrayList.add(file);
            if (arrayList.size() >= i) {
                break;
            }
        }
        return arrayList;
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: a */
    public void mo17944a(List<File> list) {
        for (File file : list) {
            CommonUtils.m17914a(this.f55829a, String.format("deleting sent analytics file %s", file.getName()));
            file.delete();
        }
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: e */
    public List<File> mo17939e() {
        return Arrays.asList(this.f55834f.listFiles());
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: f */
    public void mo17938f() {
        try {
            this.f55833e.close();
        } catch (IOException unused) {
        }
        this.f55832d.delete();
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: b */
    public boolean mo17942b() {
        return this.f55833e.m17776b();
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17591g
    /* renamed from: a */
    public boolean mo17948a(int i, int i2) {
        return this.f55833e.m17789a(i, i2);
    }
}
