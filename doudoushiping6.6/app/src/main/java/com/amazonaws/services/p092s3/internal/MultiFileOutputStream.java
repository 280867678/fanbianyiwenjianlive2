package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AbortedException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.OnFileDelete;
import com.amazonaws.services.p092s3.UploadObjectObserver;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.Semaphore;

/* renamed from: com.amazonaws.services.s3.internal.MultiFileOutputStream */
/* loaded from: classes2.dex */
public class MultiFileOutputStream extends OutputStream implements OnFileDelete {

    /* renamed from: a */
    private static final int f8386a = 20;

    /* renamed from: b */
    private static final int f8387b = 5;

    /* renamed from: c */
    private static final int f8388c = 5242880;

    /* renamed from: d */
    private final File f8389d;

    /* renamed from: e */
    private final String f8390e;

    /* renamed from: f */
    private int f8391f;

    /* renamed from: g */
    private long f8392g;

    /* renamed from: h */
    private long f8393h;

    /* renamed from: i */
    private UploadObjectObserver f8394i;

    /* renamed from: j */
    private int f8395j;

    /* renamed from: k */
    private long f8396k;

    /* renamed from: l */
    private FileOutputStream f8397l;

    /* renamed from: m */
    private boolean f8398m;

    /* renamed from: n */
    private Semaphore f8399n;

    public MultiFileOutputStream() {
        this.f8392g = 5242880L;
        this.f8393h = Long.MAX_VALUE;
        this.f8389d = new File(System.getProperty("java.io.tmpdir"));
        this.f8390e = m63307g() + "." + UUID.randomUUID();
    }

    public MultiFileOutputStream(File file, String str) {
        this.f8392g = 5242880L;
        this.f8393h = Long.MAX_VALUE;
        if (file == null || !file.isDirectory() || !file.canWrite()) {
            throw new IllegalArgumentException(file + " must be a writable directory");
        } else if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException("Please specify a non-empty name prefix");
        } else {
            this.f8389d = file;
            this.f8390e = str;
        }
    }

    /* renamed from: a */
    public MultiFileOutputStream m63314a(UploadObjectObserver uploadObjectObserver, long j, long j2) {
        if (uploadObjectObserver != null) {
            this.f8394i = uploadObjectObserver;
            if (j2 >= (j << 1)) {
                this.f8392g = j;
                this.f8393h = j2;
                int i = (int) (j2 / j);
                this.f8399n = i < 0 ? null : new Semaphore(i);
                return this;
            }
            throw new IllegalArgumentException("Maximum temporary disk space must be at least twice as large as the part size: partSize=" + j + ", diskSize=" + j2);
        }
        throw new IllegalArgumentException("Observer must be specified");
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        m63304j().write(i);
        this.f8395j++;
        this.f8396k++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        if (bArr.length != 0) {
            m63304j().write(bArr);
            this.f8395j += bArr.length;
            this.f8396k += bArr.length;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (bArr.length != 0) {
            m63304j().write(bArr, i, i2);
            this.f8395j += i2;
            this.f8396k += i2;
        }
    }

    /* renamed from: j */
    private FileOutputStream m63304j() throws IOException {
        if (!this.f8398m) {
            if (this.f8397l == null || this.f8395j >= this.f8392g) {
                FileOutputStream fileOutputStream = this.f8397l;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                    this.f8394i.m63354a(new PartCreationEvent(m63315a(this.f8391f), this.f8391f, false, this));
                }
                this.f8395j = 0;
                this.f8391f++;
                m63303k();
                File a = m63315a(this.f8391f);
                a.deleteOnExit();
                this.f8397l = new FileOutputStream(a);
            }
            return this.f8397l;
        }
        throw new IOException("Output stream is already closed");
    }

    @Override // com.amazonaws.services.p092s3.OnFileDelete
    /* renamed from: a */
    public void mo63313a(FileDeletionEvent fileDeletionEvent) {
        Semaphore semaphore = this.f8399n;
        if (semaphore != null) {
            semaphore.release();
        }
    }

    /* renamed from: k */
    private void m63303k() {
        Semaphore semaphore = this.f8399n;
        if (semaphore != null && this.f8393h != Long.MAX_VALUE) {
            try {
                semaphore.acquire();
            } catch (InterruptedException e) {
                throw new AbortedException(e);
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        FileOutputStream fileOutputStream = this.f8397l;
        if (fileOutputStream != null) {
            fileOutputStream.flush();
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f8398m) {
            this.f8398m = true;
            FileOutputStream fileOutputStream = this.f8397l;
            if (fileOutputStream != null) {
                fileOutputStream.close();
                File a = m63315a(this.f8391f);
                if (a.length() != 0) {
                    this.f8394i.m63354a(new PartCreationEvent(m63315a(this.f8391f), this.f8391f, true, this));
                } else if (!a.delete()) {
                    Log a2 = LogFactory.m65837a(getClass());
                    a2.mo65850b("Ignoring failure to delete empty file " + a);
                }
            }
        }
    }

    /* renamed from: a */
    public void m63316a() {
        for (int i = 0; i < m63312b(); i++) {
            File a = m63315a(i);
            if (a.exists() && !a.delete()) {
                Log a2 = LogFactory.m65837a(getClass());
                a2.mo65850b("Ignoring failure to delete file " + a);
            }
        }
    }

    /* renamed from: b */
    public int m63312b() {
        return this.f8391f;
    }

    /* renamed from: a */
    public File m63315a(int i) {
        File file = this.f8389d;
        return new File(file, this.f8390e + "." + i);
    }

    /* renamed from: c */
    public long m63311c() {
        return this.f8392g;
    }

    /* renamed from: d */
    public File m63310d() {
        return this.f8389d;
    }

    /* renamed from: e */
    public String m63309e() {
        return this.f8390e;
    }

    /* renamed from: f */
    public long m63308f() {
        return this.f8396k;
    }

    /* renamed from: g */
    static String m63307g() {
        return new SimpleDateFormat("yyMMdd-hhmmss").format(new Date());
    }

    /* renamed from: h */
    public boolean m63306h() {
        return this.f8398m;
    }

    /* renamed from: i */
    public long m63305i() {
        return this.f8393h;
    }
}
