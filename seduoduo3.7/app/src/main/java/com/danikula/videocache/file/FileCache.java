package com.danikula.videocache.file;

import com.danikula.videocache.Cache;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public class FileCache implements Cache {

    /* renamed from: a */
    public final DiskUsage f12607a;

    /* renamed from: b */
    public File f12608b;

    /* renamed from: c */
    public RandomAccessFile f12609c;

    public FileCache(File file, DiskUsage diskUsage) throws ProxyCacheException {
        File file2;
        try {
            if (diskUsage != null) {
                this.f12607a = diskUsage;
                Files.m31677b(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + ".download");
                }
                this.f12608b = file2;
                this.f12609c = new RandomAccessFile(this.f12608b, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.danikula.videocache.Cache
    /* renamed from: a */
    public synchronized int mo31680a(byte[] bArr, long j, int i) throws ProxyCacheException {
        try {
            this.f12609c.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.f12609c.read(bArr, 0, i);
    }

    @Override // com.danikula.videocache.Cache
    public synchronized long available() throws ProxyCacheException {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.f12608b, e);
        }
        return (int) this.f12609c.length();
    }

    @Override // com.danikula.videocache.Cache
    public synchronized void close() throws ProxyCacheException {
        try {
            this.f12609c.close();
            this.f12607a.mo31664a(this.f12608b);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.f12608b, e);
        }
    }

    @Override // com.danikula.videocache.Cache
    /* renamed from: e */
    public synchronized void mo31679e() throws ProxyCacheException {
        if (!mo31683a()) {
            close();
            File file = new File(this.f12608b.getParentFile(), this.f12608b.getName().substring(0, this.f12608b.getName().length() - 9));
            if (this.f12608b.renameTo(file)) {
                this.f12608b = file;
                try {
                    this.f12609c = new RandomAccessFile(this.f12608b, "r");
                    this.f12607a.mo31664a(this.f12608b);
                } catch (IOException e) {
                    throw new ProxyCacheException("Error opening " + this.f12608b + " as disc cache", e);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.f12608b + " to " + file + " for completion!");
            }
        }
    }

    @Override // com.danikula.videocache.Cache
    /* renamed from: a */
    public synchronized void mo31681a(byte[] bArr, int i) throws ProxyCacheException {
        try {
            if (!mo31683a()) {
                this.f12609c.seek(available());
                this.f12609c.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.f12608b + " is completed!");
            }
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f12609c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // com.danikula.videocache.Cache
    /* renamed from: a */
    public synchronized boolean mo31683a() {
        return !m31682a(this.f12608b);
    }

    /* renamed from: a */
    public final boolean m31682a(File file) {
        return file.getName().endsWith(".download");
    }
}
