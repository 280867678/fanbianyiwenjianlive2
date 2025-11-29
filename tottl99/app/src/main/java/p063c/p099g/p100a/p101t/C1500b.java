package p063c.p099g.p100a.p101t;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import p063c.p099g.p100a.AbstractC1471a;
import p063c.p099g.p100a.C1494o;

/* renamed from: c.g.a.t.b */
/* loaded from: classes.dex */
public class C1500b implements AbstractC1471a {

    /* renamed from: a */
    private final AbstractC1499a f6970a;

    /* renamed from: b */
    public File f6971b;

    /* renamed from: c */
    private RandomAccessFile f6972c;

    public C1500b(File file, AbstractC1499a abstractC1499a) {
        File file2;
        try {
            if (abstractC1499a == null) {
                throw new NullPointerException();
            }
            this.f6970a = abstractC1499a;
            C1502d.m7589b(file.getParentFile());
            boolean exists = file.exists();
            if (exists) {
                file2 = file;
            } else {
                File parentFile = file.getParentFile();
                file2 = new File(parentFile, file.getName() + ".download");
            }
            this.f6971b = file2;
            this.f6972c = new RandomAccessFile(this.f6971b, exists ? "r" : "rw");
        } catch (IOException e) {
            throw new C1494o("Error using file " + file + " as disc cache", e);
        }
    }

    /* renamed from: e */
    private boolean m7582e(File file) {
        return file.getName().endsWith(".download");
    }

    @Override // p063c.p099g.p100a.AbstractC1471a
    /* renamed from: a */
    public synchronized void mo6796a() {
        if (mo6799c()) {
            return;
        }
        close();
        File file = new File(this.f6971b.getParentFile(), this.f6971b.getName().substring(0, this.f6971b.getName().length() - 9));
        if (!this.f6971b.renameTo(file)) {
            throw new C1494o("Error renaming file " + this.f6971b + " to " + file + " for completion!");
        }
        this.f6971b = file;
        try {
            this.f6972c = new RandomAccessFile(this.f6971b, "r");
            this.f6970a.mo6850a(this.f6971b);
        } catch (IOException e) {
            throw new C1494o("Error opening " + this.f6971b + " as disc cache", e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1471a
    public synchronized long available() {
        try {
        } catch (IOException e) {
            throw new C1494o("Error reading length of file " + this.f6971b, e);
        }
        return (int) this.f6972c.length();
    }

    @Override // p063c.p099g.p100a.AbstractC1471a
    /* renamed from: b */
    public synchronized void mo6798b(byte[] bArr, int i) {
        try {
            if (mo6799c()) {
                throw new C1494o("Error append cache: cache file " + this.f6971b + " is completed!");
            }
            this.f6972c.seek(available());
            this.f6972c.write(bArr, 0, i);
        } catch (IOException e) {
            throw new C1494o(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f6972c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1471a
    /* renamed from: c */
    public synchronized boolean mo6799c() {
        return !m7582e(this.f6971b);
    }

    @Override // p063c.p099g.p100a.AbstractC1471a
    public synchronized void close() {
        try {
            this.f6972c.close();
            this.f6970a.mo6850a(this.f6971b);
        } catch (IOException e) {
            throw new C1494o("Error closing file " + this.f6971b, e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1471a
    /* renamed from: d */
    public synchronized int mo6801d(byte[] bArr, long j, int i) {
        try {
            this.f6972c.seek(j);
        } catch (IOException e) {
            throw new C1494o(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.f6972c.read(bArr, 0, i);
    }
}
