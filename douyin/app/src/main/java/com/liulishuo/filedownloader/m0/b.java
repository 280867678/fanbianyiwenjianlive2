package com.liulishuo.filedownloader.m0;

import com.liulishuo.filedownloader.n0.d;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: FileDownloadRandomAccessFile.java */
/* loaded from: classes2.dex */
public class b implements com.liulishuo.filedownloader.m0.a {

    /* renamed from: a  reason: collision with root package name */
    private final BufferedOutputStream f7943a;

    /* renamed from: b  reason: collision with root package name */
    private final FileDescriptor f7944b;

    /* renamed from: c  reason: collision with root package name */
    private final RandomAccessFile f7945c;

    /* compiled from: FileDownloadRandomAccessFile.java */
    /* loaded from: classes2.dex */
    public static class a implements d.e {
        @Override // com.liulishuo.filedownloader.n0.d.e
        public com.liulishuo.filedownloader.m0.a a(File file) throws IOException {
            return new b(file);
        }

        @Override // com.liulishuo.filedownloader.n0.d.e
        public boolean a() {
            return true;
        }
    }

    b(File file) throws IOException {
        this.f7945c = new RandomAccessFile(file, "rw");
        this.f7944b = this.f7945c.getFD();
        this.f7943a = new BufferedOutputStream(new FileOutputStream(this.f7945c.getFD()));
    }

    @Override // com.liulishuo.filedownloader.m0.a
    public void a() throws IOException {
        this.f7943a.flush();
        this.f7944b.sync();
    }

    @Override // com.liulishuo.filedownloader.m0.a
    public void b(long j) throws IOException {
        this.f7945c.seek(j);
    }

    @Override // com.liulishuo.filedownloader.m0.a
    public void close() throws IOException {
        this.f7943a.close();
        this.f7945c.close();
    }

    @Override // com.liulishuo.filedownloader.m0.a
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f7943a.write(bArr, i, i2);
    }

    @Override // com.liulishuo.filedownloader.m0.a
    public void a(long j) throws IOException {
        this.f7945c.setLength(j);
    }
}
