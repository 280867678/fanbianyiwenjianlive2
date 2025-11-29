package com.liulishuo.filedownloader.p249f;

import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.liulishuo.filedownloader.f.b */
/* loaded from: classes2.dex */
public class FileDownloadRandomAccessFile implements FileDownloadOutputStream {

    /* renamed from: a */
    private final BufferedOutputStream f25227a;

    /* renamed from: b */
    private final FileDescriptor f25228b;

    /* renamed from: c */
    private final RandomAccessFile f25229c;

    FileDownloadRandomAccessFile(File file) throws IOException {
        this.f25229c = new RandomAccessFile(file, "rw");
        this.f25228b = this.f25229c.getFD();
        this.f25227a = new BufferedOutputStream(new FileOutputStream(this.f25229c.getFD()));
    }

    @Override // com.liulishuo.filedownloader.p249f.FileDownloadOutputStream
    /* renamed from: a */
    public void mo11372a(byte[] bArr, int i, int i2) throws IOException {
        this.f25227a.write(bArr, i, i2);
    }

    @Override // com.liulishuo.filedownloader.p249f.FileDownloadOutputStream
    /* renamed from: a */
    public void mo11374a() throws IOException {
        this.f25227a.flush();
        this.f25228b.sync();
    }

    @Override // com.liulishuo.filedownloader.p249f.FileDownloadOutputStream
    /* renamed from: b */
    public void mo11371b() throws IOException {
        this.f25227a.close();
        this.f25229c.close();
    }

    @Override // com.liulishuo.filedownloader.p249f.FileDownloadOutputStream
    /* renamed from: a */
    public void mo11373a(long j) throws IOException {
        this.f25229c.seek(j);
    }

    @Override // com.liulishuo.filedownloader.p249f.FileDownloadOutputStream
    /* renamed from: b */
    public void mo11370b(long j) throws IOException {
        this.f25229c.setLength(j);
    }

    /* compiled from: FileDownloadRandomAccessFile.java */
    /* renamed from: com.liulishuo.filedownloader.f.b$a */
    /* loaded from: classes2.dex */
    public static class C4422a implements FileDownloadHelper.AbstractC4430e {
        @Override // com.liulishuo.filedownloader.p250g.FileDownloadHelper.AbstractC4430e
        /* renamed from: a */
        public boolean mo11343a() {
            return true;
        }

        @Override // com.liulishuo.filedownloader.p250g.FileDownloadHelper.AbstractC4430e
        /* renamed from: a */
        public FileDownloadOutputStream mo11342a(File file) throws IOException {
            return new FileDownloadRandomAccessFile(file);
        }
    }
}
