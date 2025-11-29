package com.liulishuo.filedownloader.p273f;

import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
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
    private final BufferedOutputStream f27411a;

    /* renamed from: b */
    private final FileDescriptor f27412b;

    /* renamed from: c */
    private final RandomAccessFile f27413c;

    FileDownloadRandomAccessFile(File file) throws IOException {
        this.f27413c = new RandomAccessFile(file, "rw");
        this.f27412b = this.f27413c.getFD();
        this.f27411a = new BufferedOutputStream(new FileOutputStream(this.f27413c.getFD()));
    }

    @Override // com.liulishuo.filedownloader.p273f.FileDownloadOutputStream
    /* renamed from: a */
    public void mo13774a(byte[] bArr, int i, int i2) throws IOException {
        this.f27411a.write(bArr, i, i2);
    }

    @Override // com.liulishuo.filedownloader.p273f.FileDownloadOutputStream
    /* renamed from: a */
    public void mo13776a() throws IOException {
        this.f27411a.flush();
        this.f27412b.sync();
    }

    @Override // com.liulishuo.filedownloader.p273f.FileDownloadOutputStream
    /* renamed from: b */
    public void mo13773b() throws IOException {
        this.f27411a.close();
        this.f27413c.close();
    }

    @Override // com.liulishuo.filedownloader.p273f.FileDownloadOutputStream
    /* renamed from: a */
    public void mo13775a(long j) throws IOException {
        this.f27413c.seek(j);
    }

    @Override // com.liulishuo.filedownloader.p273f.FileDownloadOutputStream
    /* renamed from: b */
    public void mo13772b(long j) throws IOException {
        this.f27413c.setLength(j);
    }

    /* compiled from: FileDownloadRandomAccessFile.java */
    /* renamed from: com.liulishuo.filedownloader.f.b$a */
    /* loaded from: classes2.dex */
    public static class C4811a implements FileDownloadHelper.AbstractC4819e {
        @Override // com.liulishuo.filedownloader.p274g.FileDownloadHelper.AbstractC4819e
        /* renamed from: a */
        public boolean mo13745a() {
            return true;
        }

        @Override // com.liulishuo.filedownloader.p274g.FileDownloadHelper.AbstractC4819e
        /* renamed from: a */
        public FileDownloadOutputStream mo13744a(File file) throws IOException {
            return new FileDownloadRandomAccessFile(file);
        }
    }
}
