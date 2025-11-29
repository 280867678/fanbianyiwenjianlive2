package com.danikula.videocache.p150c;

import com.danikula.videocache.AbstractC4439d;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.danikula.videocache.c.b */
/* loaded from: classes2.dex */
public class C4426b implements AbstractC4439d {

    /* renamed from: b */
    private static final String f12939b = ".download";

    /* renamed from: a */
    public File f12940a;

    /* renamed from: c */
    private final AbstractC4405a f12941c;

    /* renamed from: d */
    private RandomAccessFile f12942d;

    public C4426b(File file) throws ProxyCacheException {
        this(file, new C4438k());
    }

    public C4426b(File file, AbstractC4405a aVar) throws ProxyCacheException {
        File file2;
        try {
            if (aVar != null) {
                this.f12941c = aVar;
                C4429e.m55818a(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + "." + System.currentTimeMillis() + f12939b);
                }
                this.f12940a = file2;
                this.f12942d = new RandomAccessFile(this.f12940a, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            e.printStackTrace();
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: a */
    public synchronized long mo55786a() throws ProxyCacheException {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.f12940a, e);
        }
        return (int) this.f12942d.length();
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: a */
    public synchronized int mo55784a(byte[] bArr, long j, int i) throws ProxyCacheException {
        try {
            this.f12942d.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(mo55786a()), Integer.valueOf(bArr.length)), e);
        }
        return this.f12942d.read(bArr, 0, i);
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: a */
    public synchronized void mo55785a(byte[] bArr, int i) throws ProxyCacheException {
        try {
            if (!mo55781d()) {
                this.f12942d.seek(mo55786a());
                this.f12942d.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.f12940a + " is completed!");
            }
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f12942d, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: b */
    public synchronized void mo55783b() throws ProxyCacheException {
        try {
            this.f12942d.close();
            this.f12941c.mo55787a(this.f12940a);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.f12940a, e);
        }
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: c */
    public synchronized void mo55782c() throws ProxyCacheException {
        if (!mo55781d()) {
            mo55783b();
            String substring = this.f12940a.getName().substring(0, this.f12940a.getName().length() - 9);
            File file = new File(this.f12940a.getParentFile(), substring.substring(0, substring.lastIndexOf(".")));
            if (this.f12940a.renameTo(file)) {
                this.f12940a = file;
                try {
                    this.f12942d = new RandomAccessFile(this.f12940a, "r");
                    this.f12941c.mo55787a(this.f12940a);
                } catch (IOException e) {
                    throw new ProxyCacheException("Error opening " + this.f12940a + " as disc cache", e);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.f12940a + " to " + file + " for completion!");
            }
        }
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: d */
    public synchronized boolean mo55781d() {
        return !m55832a(this.f12940a);
    }

    /* renamed from: e */
    public File m55831e() {
        return this.f12940a;
    }

    /* renamed from: a */
    private boolean m55832a(File file) {
        return file.getName().endsWith(f12939b);
    }
}
