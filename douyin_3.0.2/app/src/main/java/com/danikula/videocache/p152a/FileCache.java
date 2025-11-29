package com.danikula.videocache.p152a;

import com.danikula.videocache.AbstractC2024c;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.danikula.videocache.a.b */
/* loaded from: classes.dex */
public class FileCache implements AbstractC2024c {

    /* renamed from: b */
    private static final String f12722b = ".download";

    /* renamed from: a */
    public File f12723a;

    /* renamed from: c */
    private final DiskUsage f12724c;

    /* renamed from: d */
    private RandomAccessFile f12725d;

    public FileCache(File file) throws ProxyCacheException {
        this(file, new UnlimitedDiskUsage());
    }

    public FileCache(File file, DiskUsage aVar) throws ProxyCacheException {
        File file2;
        try {
            if (aVar != null) {
                this.f12724c = aVar;
                Files.m24069a(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + f12722b);
                }
                this.f12723a = file2;
                this.f12725d = new RandomAccessFile(this.f12723a, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: a */
    public synchronized long mo24053a() throws ProxyCacheException {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.f12723a, e);
        }
        return (int) this.f12725d.length();
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: a */
    public synchronized int mo24051a(byte[] bArr, long j, int i) throws ProxyCacheException {
        try {
            this.f12725d.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(mo24053a()), Integer.valueOf(bArr.length)), e);
        }
        return this.f12725d.read(bArr, 0, i);
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: a */
    public synchronized void mo24052a(byte[] bArr, int i) throws ProxyCacheException {
        try {
            if (!mo24048d()) {
                this.f12725d.seek(mo24053a());
                this.f12725d.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.f12723a + " is completed!");
            }
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f12725d, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: b */
    public synchronized void mo24050b() throws ProxyCacheException {
        try {
            this.f12725d.close();
            this.f12724c.mo24054a(this.f12723a);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.f12723a, e);
        }
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: c */
    public synchronized void mo24049c() throws ProxyCacheException {
        if (!mo24048d()) {
            mo24050b();
            File file = new File(this.f12723a.getParentFile(), this.f12723a.getName().substring(0, this.f12723a.getName().length() - 9));
            if (this.f12723a.renameTo(file)) {
                this.f12723a = file;
                try {
                    this.f12725d = new RandomAccessFile(this.f12723a, "r");
                    this.f12724c.mo24054a(this.f12723a);
                } catch (IOException e) {
                    throw new ProxyCacheException("Error opening " + this.f12723a + " as disc cache", e);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.f12723a + " to " + file + " for completion!");
            }
        }
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: d */
    public synchronized boolean mo24048d() {
        return !m24071a(this.f12723a);
    }

    /* renamed from: e */
    public File m24070e() {
        return this.f12723a;
    }

    /* renamed from: a */
    private boolean m24071a(File file) {
        return file.getName().endsWith(f12722b);
    }
}
