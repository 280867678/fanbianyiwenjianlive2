package defpackage;

import com.danikula.videocache.ProxyCacheException;
import com.danikula.videocache.a;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: FileCache.java */
/* renamed from: m4  reason: default package */
/* loaded from: classes.dex */
public class m4 implements a {
    private final l4 a;
    public File b;
    private RandomAccessFile c;

    public m4(File file, l4 l4Var) throws ProxyCacheException {
        File file2;
        try {
            if (l4Var != null) {
                this.a = l4Var;
                p4.a(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + ".download");
                }
                this.b = file2;
                this.c = new RandomAccessFile(this.b, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            e.printStackTrace();
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.danikula.videocache.a
    public synchronized int a(byte[] bArr, long j, int i) throws ProxyCacheException {
        try {
            this.c.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.c.read(bArr, 0, i);
    }

    @Override // com.danikula.videocache.a
    public synchronized long available() throws ProxyCacheException {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.b, e);
        }
        return (int) this.c.length();
    }

    public File b() {
        return this.b;
    }

    @Override // com.danikula.videocache.a
    public synchronized void close() throws ProxyCacheException {
        try {
            this.c.close();
            this.a.a(this.b);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.b, e);
        }
    }

    @Override // com.danikula.videocache.a
    public synchronized void complete() throws ProxyCacheException {
        if (!a()) {
            close();
            File file = new File(this.b.getParentFile(), this.b.getName().substring(0, this.b.getName().length() - 9));
            if (this.b.renameTo(file)) {
                this.b = file;
                try {
                    this.c = new RandomAccessFile(this.b, "r");
                    this.a.a(this.b);
                } catch (IOException e) {
                    throw new ProxyCacheException("Error opening " + this.b + " as disc cache", e);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.b + " to " + file + " for completion!");
            }
        }
    }

    @Override // com.danikula.videocache.a
    public synchronized void a(byte[] bArr, int i) throws ProxyCacheException {
        try {
            if (!a()) {
                this.c.seek(available());
                this.c.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.b + " is completed!");
            }
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // com.danikula.videocache.a
    public synchronized boolean a() {
        return !a(this.b);
    }

    private boolean a(File file) {
        return file.getName().endsWith(".download");
    }
}
