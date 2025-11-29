package com.kwai.filedownloader.d;

import com.kwai.filedownloader.e.c;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;

/* loaded from: classes6.dex */
public final class b implements com.kwai.filedownloader.d.a {

    /* renamed from: a  reason: collision with root package name */
    private final BufferedOutputStream f3854a;

    /* renamed from: b  reason: collision with root package name */
    private final FileDescriptor f3855b;
    private final RandomAccessFile c;

    /* loaded from: classes6.dex */
    public static class a implements c.e {
        @Override // com.kwai.filedownloader.e.c.e
        public final com.kwai.filedownloader.d.a a(File file) {
            return new b(file);
        }
    }

    b(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.c = randomAccessFile;
        this.f3855b = randomAccessFile.getFD();
        this.f3854a = new BufferedOutputStream(new FileOutputStream(randomAccessFile.getFD()));
    }

    @Override // com.kwai.filedownloader.d.a
    public final void a() {
        this.f3854a.flush();
        this.f3855b.sync();
    }

    @Override // com.kwai.filedownloader.d.a
    public final void a(long j) {
        this.c.seek(j);
    }

    @Override // com.kwai.filedownloader.d.a
    public final void a(byte[] bArr, int i, int i2) {
        this.f3854a.write(bArr, 0, i2);
    }

    @Override // com.kwai.filedownloader.d.a
    public final void b(long j) {
        this.c.setLength(j);
    }

    @Override // com.kwai.filedownloader.d.a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3854a.close();
        this.c.close();
    }
}
