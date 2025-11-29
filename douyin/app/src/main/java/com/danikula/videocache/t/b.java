package com.danikula.videocache.t;

import com.danikula.videocache.ProxyCacheException;
import com.danikula.videocache.c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: FileCache.java */
/* loaded from: classes.dex */
public class b implements c {

    /* renamed from: d  reason: collision with root package name */
    private static final String f4375d = ".download";

    /* renamed from: a  reason: collision with root package name */
    private final a f4376a;

    /* renamed from: b  reason: collision with root package name */
    public File f4377b;

    /* renamed from: c  reason: collision with root package name */
    private RandomAccessFile f4378c;

    public b(File file) throws ProxyCacheException {
        this(file, new i());
    }

    @Override // com.danikula.videocache.c
    public synchronized boolean Q() {
        return !a(this.f4377b);
    }

    @Override // com.danikula.videocache.c
    public synchronized void S() throws ProxyCacheException {
        if (!Q()) {
            close();
            File file = new File(this.f4377b.getParentFile(), this.f4377b.getName().substring(0, this.f4377b.getName().length() - 9));
            if (this.f4377b.renameTo(file)) {
                this.f4377b = file;
                try {
                    this.f4378c = new RandomAccessFile(this.f4377b, "r");
                    this.f4376a.a(this.f4377b);
                } catch (IOException e) {
                    throw new ProxyCacheException("Error opening " + this.f4377b + " as disc cache", e);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.f4377b + " to " + file + " for completion!");
            }
        }
    }

    @Override // com.danikula.videocache.c
    public synchronized int a(byte[] bArr, long j, int i) throws ProxyCacheException {
        try {
            this.f4378c.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.f4378c.read(bArr, 0, i);
    }

    @Override // com.danikula.videocache.c
    public synchronized long available() throws ProxyCacheException {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.f4377b, e);
        }
        return (int) this.f4378c.length();
    }

    @Override // com.danikula.videocache.c
    public synchronized void close() throws ProxyCacheException {
        try {
            this.f4378c.close();
            this.f4376a.a(this.f4377b);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.f4377b, e);
        }
    }

    public b(File file, a aVar) throws ProxyCacheException {
        File file2;
        try {
            if (aVar != null) {
                this.f4376a = aVar;
                d.b(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + f4375d);
                }
                this.f4377b = file2;
                this.f4378c = new RandomAccessFile(this.f4377b, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.danikula.videocache.c
    public synchronized void a(byte[] bArr, int i) throws ProxyCacheException {
        try {
            if (!Q()) {
                this.f4378c.seek(available());
                this.f4378c.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.f4377b + " is completed!");
            }
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f4378c, Integer.valueOf(bArr.length)), e);
        }
    }

    public File a() {
        return this.f4377b;
    }

    private boolean a(File file) {
        return file.getName().endsWith(f4375d);
    }
}
