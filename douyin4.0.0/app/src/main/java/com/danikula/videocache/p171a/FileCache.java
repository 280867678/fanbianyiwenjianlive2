package com.danikula.videocache.p171a;

import com.danikula.videocache.AbstractC2372c;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.danikula.videocache.a.b */
/* loaded from: classes.dex */
public class FileCache implements AbstractC2372c {

    /* renamed from: b */
    private static final String f14660b = ".download";

    /* renamed from: a */
    public File f14661a;

    /* renamed from: c */
    private final DiskUsage f14662c;

    /* renamed from: d */
    private RandomAccessFile f14663d;

    public FileCache(File file) throws ProxyCacheException {
        this(file, new UnlimitedDiskUsage());
    }

    public FileCache(File file, DiskUsage aVar) throws ProxyCacheException {
        File file2;
        try {
            if (aVar != null) {
                this.f14662c = aVar;
                Files.m26752a(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + f14660b);
                }
                this.f14661a = file2;
                this.f14663d = new RandomAccessFile(this.f14661a, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: a */
    public synchronized long mo26736a() throws ProxyCacheException {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.f14661a, e);
        }
        return (int) this.f14663d.length();
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: a */
    public synchronized int mo26734a(byte[] bArr, long j, int i) throws ProxyCacheException {
        try {
            this.f14663d.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(mo26736a()), Integer.valueOf(bArr.length)), e);
        }
        return this.f14663d.read(bArr, 0, i);
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: a */
    public synchronized void mo26735a(byte[] bArr, int i) throws ProxyCacheException {
        try {
            if (!mo26731d()) {
                this.f14663d.seek(mo26736a());
                this.f14663d.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.f14661a + " is completed!");
            }
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f14663d, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: b */
    public synchronized void mo26733b() throws ProxyCacheException {
        try {
            this.f14663d.close();
            this.f14662c.mo26737a(this.f14661a);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.f14661a, e);
        }
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: c */
    public synchronized void mo26732c() throws ProxyCacheException {
        if (!mo26731d()) {
            mo26733b();
            File file = new File(this.f14661a.getParentFile(), this.f14661a.getName().substring(0, this.f14661a.getName().length() - 9));
            if (this.f14661a.renameTo(file)) {
                this.f14661a = file;
                try {
                    this.f14663d = new RandomAccessFile(this.f14661a, "r");
                    this.f14662c.mo26737a(this.f14661a);
                } catch (IOException e) {
                    throw new ProxyCacheException("Error opening " + this.f14661a + " as disc cache", e);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.f14661a + " to " + file + " for completion!");
            }
        }
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: d */
    public synchronized boolean mo26731d() {
        return !m26754a(this.f14661a);
    }

    /* renamed from: e */
    public File m26753e() {
        return this.f14661a;
    }

    /* renamed from: a */
    private boolean m26754a(File file) {
        return file.getName().endsWith(f14660b);
    }
}
