package p063c.p099g.p100a.p101t;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import p063c.p099g.p100a.AbstractC1489a;
import p063c.p099g.p100a.C1512o;

/* renamed from: c.g.a.t.b */
/* loaded from: classes.dex */
public class C1518b implements AbstractC1489a {

    /* renamed from: a */
    private final AbstractC1517a f6976a;

    /* renamed from: b */
    public File f6977b;

    /* renamed from: c */
    private RandomAccessFile f6978c;

    public C1518b(File file, AbstractC1517a abstractC1517a) {
        File file2;
        try {
            if (abstractC1517a == null) {
                throw new NullPointerException();
            }
            this.f6976a = abstractC1517a;
            C1520d.m20467b(file.getParentFile());
            boolean exists = file.exists();
            if (exists) {
                file2 = file;
            } else {
                File parentFile = file.getParentFile();
                file2 = new File(parentFile, file.getName() + ".download");
            }
            this.f6977b = file2;
            this.f6978c = new RandomAccessFile(this.f6977b, exists ? "r" : "rw");
        } catch (IOException e) {
            throw new C1512o("Error using file " + file + " as disc cache", e);
        }
    }

    /* renamed from: e */
    private boolean m20469e(File file) {
        return file.getName().endsWith(".download");
    }

    @Override // p063c.p099g.p100a.AbstractC1489a
    /* renamed from: a */
    public synchronized void mo20473a() {
        if (mo20471c()) {
            return;
        }
        close();
        File file = new File(this.f6977b.getParentFile(), this.f6977b.getName().substring(0, this.f6977b.getName().length() - 9));
        if (!this.f6977b.renameTo(file)) {
            throw new C1512o("Error renaming file " + this.f6977b + " to " + file + " for completion!");
        }
        this.f6977b = file;
        try {
            this.f6978c = new RandomAccessFile(this.f6977b, "r");
            this.f6976a.mo20461a(this.f6977b);
        } catch (IOException e) {
            throw new C1512o("Error opening " + this.f6977b + " as disc cache", e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1489a
    public synchronized long available() {
        try {
        } catch (IOException e) {
            throw new C1512o("Error reading length of file " + this.f6977b, e);
        }
        return (int) this.f6978c.length();
    }

    @Override // p063c.p099g.p100a.AbstractC1489a
    /* renamed from: b */
    public synchronized void mo20472b(byte[] bArr, int i) {
        try {
            if (mo20471c()) {
                throw new C1512o("Error append cache: cache file " + this.f6977b + " is completed!");
            }
            this.f6978c.seek(available());
            this.f6978c.write(bArr, 0, i);
        } catch (IOException e) {
            throw new C1512o(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f6978c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1489a
    /* renamed from: c */
    public synchronized boolean mo20471c() {
        return !m20469e(this.f6977b);
    }

    @Override // p063c.p099g.p100a.AbstractC1489a
    public synchronized void close() {
        try {
            this.f6978c.close();
            this.f6976a.mo20461a(this.f6977b);
        } catch (IOException e) {
            throw new C1512o("Error closing file " + this.f6977b, e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1489a
    /* renamed from: d */
    public synchronized int mo20470d(byte[] bArr, long j, int i) {
        try {
            this.f6978c.seek(j);
        } catch (IOException e) {
            throw new C1512o(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.f6978c.read(bArr, 0, i);
    }
}
