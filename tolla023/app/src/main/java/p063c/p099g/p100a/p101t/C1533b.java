package p063c.p099g.p100a.p101t;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import p063c.p099g.p100a.AbstractC1504a;
import p063c.p099g.p100a.C1527o;

/* renamed from: c.g.a.t.b */
/* loaded from: classes.dex */
public class C1533b implements AbstractC1504a {

    /* renamed from: a */
    private final AbstractC1532a f6981a;

    /* renamed from: b */
    public File f6982b;

    /* renamed from: c */
    private RandomAccessFile f6983c;

    public C1533b(File file, AbstractC1532a abstractC1532a) {
        File file2;
        try {
            if (abstractC1532a == null) {
                throw new NullPointerException();
            }
            this.f6981a = abstractC1532a;
            C1535d.m21497b(file.getParentFile());
            boolean exists = file.exists();
            if (exists) {
                file2 = file;
            } else {
                File parentFile = file.getParentFile();
                file2 = new File(parentFile, file.getName() + ".download");
            }
            this.f6982b = file2;
            this.f6983c = new RandomAccessFile(this.f6982b, exists ? "r" : "rw");
        } catch (IOException e) {
            throw new C1527o("Error using file " + file + " as disc cache", e);
        }
    }

    /* renamed from: e */
    private boolean m21499e(File file) {
        return file.getName().endsWith(".download");
    }

    @Override // p063c.p099g.p100a.AbstractC1504a
    /* renamed from: a */
    public synchronized void mo21503a() {
        if (mo21501c()) {
            return;
        }
        close();
        File file = new File(this.f6982b.getParentFile(), this.f6982b.getName().substring(0, this.f6982b.getName().length() - 9));
        if (!this.f6982b.renameTo(file)) {
            throw new C1527o("Error renaming file " + this.f6982b + " to " + file + " for completion!");
        }
        this.f6982b = file;
        try {
            this.f6983c = new RandomAccessFile(this.f6982b, "r");
            this.f6981a.mo21491a(this.f6982b);
        } catch (IOException e) {
            throw new C1527o("Error opening " + this.f6982b + " as disc cache", e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1504a
    public synchronized long available() {
        try {
        } catch (IOException e) {
            throw new C1527o("Error reading length of file " + this.f6982b, e);
        }
        return (int) this.f6983c.length();
    }

    @Override // p063c.p099g.p100a.AbstractC1504a
    /* renamed from: b */
    public synchronized void mo21502b(byte[] bArr, int i) {
        try {
            if (mo21501c()) {
                throw new C1527o("Error append cache: cache file " + this.f6982b + " is completed!");
            }
            this.f6983c.seek(available());
            this.f6983c.write(bArr, 0, i);
        } catch (IOException e) {
            throw new C1527o(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f6983c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1504a
    /* renamed from: c */
    public synchronized boolean mo21501c() {
        return !m21499e(this.f6982b);
    }

    @Override // p063c.p099g.p100a.AbstractC1504a
    public synchronized void close() {
        try {
            this.f6983c.close();
            this.f6981a.mo21491a(this.f6982b);
        } catch (IOException e) {
            throw new C1527o("Error closing file " + this.f6982b, e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1504a
    /* renamed from: d */
    public synchronized int mo21500d(byte[] bArr, long j, int i) {
        try {
            this.f6983c.seek(j);
        } catch (IOException e) {
            throw new C1527o(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.f6983c.read(bArr, 0, i);
    }
}
