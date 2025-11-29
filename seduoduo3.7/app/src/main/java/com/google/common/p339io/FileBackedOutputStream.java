package com.google.common.p339io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

@Beta
@GwtIncompatible
/* renamed from: com.google.common.io.FileBackedOutputStream */
/* loaded from: classes2.dex */
public final class FileBackedOutputStream extends OutputStream {

    /* renamed from: a */
    public final int f26012a;

    /* renamed from: b */
    public final boolean f26013b;

    /* renamed from: c */
    public OutputStream f26014c;

    /* renamed from: d */
    public MemoryOutput f26015d;

    /* renamed from: e */
    public File f26016e;

    /* renamed from: com.google.common.io.FileBackedOutputStream$1 */
    /* loaded from: classes2.dex */
    public class C38211 extends ByteSource {
        public final /* synthetic */ FileBackedOutputStream this$0;

        @Override // com.google.common.p339io.ByteSource
        /* renamed from: a */
        public InputStream mo17246a() throws IOException {
            return this.this$0.m17267a();
        }

        public void finalize() {
            try {
                this.this$0.m17264b();
            } catch (Throwable th) {
                th.printStackTrace(System.err);
            }
        }
    }

    /* renamed from: com.google.common.io.FileBackedOutputStream$2 */
    /* loaded from: classes2.dex */
    public class C38222 extends ByteSource {
        public final /* synthetic */ FileBackedOutputStream this$0;

        @Override // com.google.common.p339io.ByteSource
        /* renamed from: a */
        public InputStream mo17246a() throws IOException {
            return this.this$0.m17267a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.common.io.FileBackedOutputStream$MemoryOutput */
    /* loaded from: classes2.dex */
    public static class MemoryOutput extends ByteArrayOutputStream {
        public MemoryOutput() {
        }

        public int getCount() {
            return ((ByteArrayOutputStream) this).count;
        }

        /* renamed from: m */
        public byte[] m17263m() {
            return ((ByteArrayOutputStream) this).buf;
        }

        public /* synthetic */ MemoryOutput(C38211 r1) {
            this();
        }
    }

    /* renamed from: b */
    public synchronized void m17264b() throws IOException {
        close();
        if (this.f26015d == null) {
            this.f26015d = new MemoryOutput(null);
        } else {
            this.f26015d.reset();
        }
        this.f26014c = this.f26015d;
        if (this.f26016e != null) {
            File file = this.f26016e;
            this.f26016e = null;
            if (!file.delete()) {
                throw new IOException("Could not delete: " + file);
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f26014c.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public synchronized void flush() throws IOException {
        this.f26014c.flush();
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i) throws IOException {
        m17266a(1);
        this.f26014c.write(i);
    }

    /* renamed from: a */
    public final synchronized InputStream m17267a() throws IOException {
        if (this.f26016e != null) {
            return new FileInputStream(this.f26016e);
        }
        return new ByteArrayInputStream(this.f26015d.m17263m(), 0, this.f26015d.getCount());
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public final void m17266a(int i) throws IOException {
        if (this.f26016e == null && this.f26015d.getCount() + i > this.f26012a) {
            File createTempFile = File.createTempFile("FileBackedOutputStream", null);
            if (this.f26013b) {
                createTempFile.deleteOnExit();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(this.f26015d.m17263m(), 0, this.f26015d.getCount());
            fileOutputStream.flush();
            this.f26014c = fileOutputStream;
            this.f26016e = createTempFile;
            this.f26015d = null;
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) throws IOException {
        m17266a(i2);
        this.f26014c.write(bArr, i, i2);
    }
}
