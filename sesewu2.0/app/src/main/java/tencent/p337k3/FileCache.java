package tencent.p337k3;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import tencent.p306j3.Cache;
import tencent.p306j3.ProxyCacheException;
import tencent.p676v1.C5708a;

/* renamed from: tencent.k3.b */
/* loaded from: classes.dex */
public class FileCache implements Cache {

    /* renamed from: a */
    public final DiskUsage f12376a;

    /* renamed from: b */
    public File f12377b;

    /* renamed from: c */
    public RandomAccessFile f12378c;

    public FileCache(File file, DiskUsage aVar) {
        File file2;
        try {
            if (aVar != null) {
                this.f12376a = aVar;
                C5708a.m2886k0(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + ".download");
                }
                this.f12377b = file2;
                this.f12378c = new RandomAccessFile(this.f12377b, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // tencent.p306j3.Cache
    /* renamed from: a */
    public synchronized void mo7513a() {
        if (!mo7510d()) {
            close();
            File file = new File(this.f12377b.getParentFile(), this.f12377b.getName().substring(0, this.f12377b.getName().length() - 9));
            if (this.f12377b.renameTo(file)) {
                this.f12377b = file;
                try {
                    this.f12378c = new RandomAccessFile(this.f12377b, "r");
                    ((LruDiskUsage) this.f12376a).m7508b(this.f12377b);
                } catch (IOException e) {
                    throw new ProxyCacheException("Error opening " + this.f12377b + " as disc cache", e);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.f12377b + " to " + file + " for completion!");
            }
        }
    }

    @Override // tencent.p306j3.Cache
    /* renamed from: b */
    public synchronized long mo7512b() {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.f12377b, e);
        }
        return (int) this.f12378c.length();
    }

    @Override // tencent.p306j3.Cache
    /* renamed from: c */
    public synchronized void mo7511c(byte[] bArr, int i) {
        try {
            if (!mo7510d()) {
                this.f12378c.seek(mo7512b());
                this.f12378c.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.f12377b + " is completed!");
            }
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f12378c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // tencent.p306j3.Cache
    public synchronized void close() {
        try {
            this.f12378c.close();
            ((LruDiskUsage) this.f12376a).m7508b(this.f12377b);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.f12377b, e);
        }
    }

    @Override // tencent.p306j3.Cache
    /* renamed from: d */
    public synchronized boolean mo7510d() {
        return !this.f12377b.getName().endsWith(".download");
    }

    @Override // tencent.p306j3.Cache
    /* renamed from: e */
    public synchronized int mo7509e(byte[] bArr, long j, int i) {
        try {
            this.f12378c.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(mo7512b()), Integer.valueOf(bArr.length)), e);
        }
        return this.f12378c.read(bArr, 0, i);
    }
}
