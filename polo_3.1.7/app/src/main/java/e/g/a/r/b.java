package e.g.a.r;

import com.danikula.videocache.ProxyCacheException;
import e.g.a.a;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: FileCache.java */
/* loaded from: classes.dex */
public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final a f8847a;

    /* renamed from: b  reason: collision with root package name */
    public File f8848b;

    /* renamed from: c  reason: collision with root package name */
    public RandomAccessFile f8849c;

    public b(File file, a aVar) throws ProxyCacheException {
        File file2;
        try {
            if (aVar != null) {
                this.f8847a = aVar;
                d.b(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + ".download");
                }
                this.f8848b = file2;
                this.f8849c = new RandomAccessFile(this.f8848b, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e2) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e2);
        }
    }

    @Override // e.g.a.a
    public synchronized int a(byte[] bArr, long j, int i2) throws ProxyCacheException {
        try {
            this.f8849c.seek(j);
        } catch (IOException e2) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i2), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e2);
        }
        return this.f8849c.read(bArr, 0, i2);
    }

    @Override // e.g.a.a
    public synchronized long available() throws ProxyCacheException {
        try {
        } catch (IOException e2) {
            throw new ProxyCacheException("Error reading length of file " + this.f8848b, e2);
        }
        return (int) this.f8849c.length();
    }

    @Override // e.g.a.a
    public synchronized void close() throws ProxyCacheException {
        try {
            this.f8849c.close();
            this.f8847a.a(this.f8848b);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error closing file " + this.f8848b, e2);
        }
    }

    @Override // e.g.a.a
    public synchronized void complete() throws ProxyCacheException {
        if (!a()) {
            close();
            File file = new File(this.f8848b.getParentFile(), this.f8848b.getName().substring(0, this.f8848b.getName().length() - 9));
            if (this.f8848b.renameTo(file)) {
                this.f8848b = file;
                try {
                    this.f8849c = new RandomAccessFile(this.f8848b, "r");
                    this.f8847a.a(this.f8848b);
                } catch (IOException e2) {
                    throw new ProxyCacheException("Error opening " + this.f8848b + " as disc cache", e2);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.f8848b + " to " + file + " for completion!");
            }
        }
    }

    @Override // e.g.a.a
    public synchronized void a(byte[] bArr, int i2) throws ProxyCacheException {
        try {
            if (!a()) {
                this.f8849c.seek(available());
                this.f8849c.write(bArr, 0, i2);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.f8848b + " is completed!");
            }
        } catch (IOException e2) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i2), this.f8849c, Integer.valueOf(bArr.length)), e2);
        }
    }

    @Override // e.g.a.a
    public synchronized boolean a() {
        return !a(this.f8848b);
    }

    public final boolean a(File file) {
        return file.getName().endsWith(".download");
    }
}
