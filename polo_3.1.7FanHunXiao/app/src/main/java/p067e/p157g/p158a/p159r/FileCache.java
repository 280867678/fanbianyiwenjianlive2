package p067e.p157g.p158a.p159r;

import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import p067e.p157g.p158a.Cache;

/* renamed from: e.g.a.r.b */
/* loaded from: classes.dex */
public class FileCache implements Cache {

    /* renamed from: a */
    public final DiskUsage f13328a;

    /* renamed from: b */
    public File f13329b;

    /* renamed from: c */
    public RandomAccessFile f13330c;

    public FileCache(File file, DiskUsage aVar) throws ProxyCacheException {
        File file2;
        try {
            if (aVar != null) {
                this.f13328a = aVar;
                Files.m8869b(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + ".download");
                }
                this.f13329b = file2;
                this.f13330c = new RandomAccessFile(this.f13329b, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // p067e.p157g.p158a.Cache
    /* renamed from: a */
    public synchronized int mo8871a(byte[] bArr, long j, int i) throws ProxyCacheException {
        try {
            this.f13330c.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.f13330c.read(bArr, 0, i);
    }

    @Override // p067e.p157g.p158a.Cache
    public synchronized long available() throws ProxyCacheException {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.f13329b, e);
        }
        return (int) this.f13330c.length();
    }

    @Override // p067e.p157g.p158a.Cache
    public synchronized void close() throws ProxyCacheException {
        try {
            this.f13330c.close();
            this.f13328a.mo8862a(this.f13329b);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.f13329b, e);
        }
    }

    @Override // p067e.p157g.p158a.Cache
    public synchronized void complete() throws ProxyCacheException {
        if (!mo8874a()) {
            close();
            File file = new File(this.f13329b.getParentFile(), this.f13329b.getName().substring(0, this.f13329b.getName().length() - 9));
            if (this.f13329b.renameTo(file)) {
                this.f13329b = file;
                try {
                    this.f13330c = new RandomAccessFile(this.f13329b, "r");
                    this.f13328a.mo8862a(this.f13329b);
                } catch (IOException e) {
                    throw new ProxyCacheException("Error opening " + this.f13329b + " as disc cache", e);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.f13329b + " to " + file + " for completion!");
            }
        }
    }

    @Override // p067e.p157g.p158a.Cache
    /* renamed from: a */
    public synchronized void mo8872a(byte[] bArr, int i) throws ProxyCacheException {
        try {
            if (!mo8874a()) {
                this.f13330c.seek(available());
                this.f13330c.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.f13329b + " is completed!");
            }
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f13330c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // p067e.p157g.p158a.Cache
    /* renamed from: a */
    public synchronized boolean mo8874a() {
        return !m8873a(this.f13329b);
    }

    /* renamed from: a */
    public final boolean m8873a(File file) {
        return file.getName().endsWith(".download");
    }
}
