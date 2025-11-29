package d.d.a.w;

import d.d.a.d;
import d.d.a.q;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: FileCache.java */
/* loaded from: classes.dex */
public class b implements d {

    /* renamed from: d  reason: collision with root package name */
    private static final String f7742d = ".download";

    /* renamed from: a  reason: collision with root package name */
    private final a f7743a;

    /* renamed from: b  reason: collision with root package name */
    public File f7744b;

    /* renamed from: c  reason: collision with root package name */
    private RandomAccessFile f7745c;

    public b(File file) throws q {
        this(file, new i());
    }

    @Override // d.d.a.d
    public synchronized int a(byte[] bArr, long j2, int i2) throws q {
        try {
            this.f7745c.seek(j2);
        } catch (IOException e2) {
            throw new q(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i2), Long.valueOf(j2), Long.valueOf(available()), Integer.valueOf(bArr.length)), e2);
        }
        return this.f7745c.read(bArr, 0, i2);
    }

    @Override // d.d.a.d
    public synchronized long available() throws q {
        try {
        } catch (IOException e2) {
            throw new q("Error reading length of file " + this.f7744b, e2);
        }
        return (int) this.f7745c.length();
    }

    @Override // d.d.a.d
    public synchronized boolean b() {
        return !a(this.f7744b);
    }

    public File c() {
        return this.f7744b;
    }

    @Override // d.d.a.d
    public synchronized void close() throws q {
        try {
            this.f7745c.close();
            this.f7743a.a(this.f7744b);
        } catch (IOException e2) {
            throw new q("Error closing file " + this.f7744b, e2);
        }
    }

    public b(File file, a aVar) throws q {
        File file2;
        try {
            if (aVar != null) {
                this.f7743a = aVar;
                d.b(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + f7742d);
                }
                this.f7744b = file2;
                this.f7745c = new RandomAccessFile(this.f7744b, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e2) {
            throw new q("Error using file " + file + " as disc cache", e2);
        }
    }

    @Override // d.d.a.d
    public synchronized void a(byte[] bArr, int i2) throws q {
        try {
            if (!b()) {
                this.f7745c.seek(available());
                this.f7745c.write(bArr, 0, i2);
            } else {
                throw new q("Error append cache: cache file " + this.f7744b + " is completed!");
            }
        } catch (IOException e2) {
            throw new q(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i2), this.f7745c, Integer.valueOf(bArr.length)), e2);
        }
    }

    @Override // d.d.a.d
    public synchronized void a() throws q {
        if (!b()) {
            close();
            File file = new File(this.f7744b.getParentFile(), this.f7744b.getName().substring(0, this.f7744b.getName().length() - 9));
            if (this.f7744b.renameTo(file)) {
                this.f7744b = file;
                try {
                    this.f7745c = new RandomAccessFile(this.f7744b, "r");
                    this.f7743a.a(this.f7744b);
                } catch (IOException e2) {
                    throw new q("Error opening " + this.f7744b + " as disc cache", e2);
                }
            } else {
                throw new q("Error renaming file " + this.f7744b + " to " + file + " for completion!");
            }
        }
    }

    private boolean a(File file) {
        return file.getName().endsWith(f7742d);
    }
}
