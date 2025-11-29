package org.eclipse.jetty.p561io.p562a;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import org.eclipse.jetty.p561io.AbstractC20562a;
import org.eclipse.jetty.p561io.AbstractC20592e;

/* renamed from: org.eclipse.jetty.io.a.g */
/* loaded from: classes.dex */
public class C20569g extends AbstractC20562a implements AbstractC20592e {

    /* renamed from: x */
    static final /* synthetic */ boolean f63860x = !C20569g.class.desiredAssertionStatus();

    /* renamed from: u */
    final RandomAccessFile f63861u;

    /* renamed from: v */
    final FileChannel f63862v;

    /* renamed from: w */
    final int f63863w;

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: A */
    public byte[] mo5365A() {
        return null;
    }

    public C20569g(File file) throws FileNotFoundException {
        super(2, true);
        if (f63860x || file.length() <= 2147483647L) {
            this.f63861u = new RandomAccessFile(file, "rw");
            this.f63862v = this.f63861u.getChannel();
            this.f63863w = Integer.MAX_VALUE;
            mo5450d(0);
            mo5447f((int) file.length());
            return;
        }
        throw new AssertionError();
    }

    public C20569g(File file, int i) throws FileNotFoundException {
        super(2, true);
        if (!f63860x && i < file.length()) {
            throw new AssertionError();
        } else if (f63860x || file.length() <= 2147483647L) {
            this.f63863w = i;
            this.f63861u = new RandomAccessFile(file, "rw");
            this.f63862v = this.f63861u.getChannel();
            mo5450d(0);
            mo5447f((int) file.length());
        } else {
            throw new AssertionError();
        }
    }

    public C20569g(File file, int i, int i2) throws FileNotFoundException {
        super(i2, true);
        if (!f63860x && i < file.length()) {
            throw new AssertionError();
        } else if (f63860x || file.length() <= 2147483647L) {
            this.f63863w = i;
            this.f63861u = new RandomAccessFile(file, i2 == 2 ? "rw" : "r");
            this.f63862v = this.f63861u.getChannel();
            mo5450d(0);
            mo5447f((int) file.length());
        } else {
            throw new AssertionError();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: B */
    public int mo5364B() {
        return this.f63863w;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: g */
    public void mo5355g() {
        try {
            synchronized (this.f63861u) {
                super.mo5355g();
                this.f63861u.setLength(0L);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: r */
    public byte mo5438r() {
        byte readByte;
        synchronized (this.f63861u) {
            try {
                try {
                    if (this.f63834g != this.f63861u.getFilePointer()) {
                        this.f63861u.seek(this.f63834g);
                    }
                    readByte = this.f63861u.readByte();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return readByte;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: i */
    public byte mo5353i(int i) {
        byte readByte;
        synchronized (this.f63861u) {
            try {
                try {
                    this.f63861u.seek(i);
                    readByte = this.f63861u.readByte();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return readByte;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: b */
    public int mo5358b(int i, byte[] bArr, int i2, int i3) {
        int read;
        synchronized (this.f63861u) {
            try {
                try {
                    this.f63861u.seek(i);
                    read = this.f63861u.read(bArr, i2, i3);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return read;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public void mo5363a(int i, byte b) {
        synchronized (this.f63861u) {
            try {
                try {
                    this.f63861u.seek(i);
                    this.f63861u.writeByte(b);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5360a(int i, byte[] bArr, int i2, int i3) {
        synchronized (this.f63861u) {
            try {
                try {
                    this.f63861u.seek(i);
                    this.f63861u.write(bArr, i2, i3);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i3;
    }

    /* renamed from: a */
    public int m5578a(WritableByteChannel writableByteChannel, int i, int i2) throws IOException {
        int transferTo;
        synchronized (this.f63861u) {
            transferTo = (int) this.f63862v.transferTo(i, i2, writableByteChannel);
        }
        return transferTo;
    }
}
