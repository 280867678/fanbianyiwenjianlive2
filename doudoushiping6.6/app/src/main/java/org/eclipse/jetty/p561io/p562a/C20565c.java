package org.eclipse.jetty.p561io.p562a;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import org.eclipse.jetty.p561io.AbstractC20562a;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.io.a.c */
/* loaded from: classes.dex */
public class C20565c extends AbstractC20562a implements AbstractC20567e {

    /* renamed from: v */
    private static final AbstractC20904e f63851v = C20902d.m3444a(C20565c.class);

    /* renamed from: u */
    protected final ByteBuffer f63852u;

    /* renamed from: w */
    private ReadableByteChannel f63853w;

    /* renamed from: x */
    private InputStream f63854x;

    /* renamed from: y */
    private WritableByteChannel f63855y;

    /* renamed from: z */
    private OutputStream f63856z;

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: A */
    public byte[] mo5365A() {
        return null;
    }

    @Override // org.eclipse.jetty.p561io.p562a.AbstractC20567e
    /* renamed from: C */
    public boolean mo5585C() {
        return true;
    }

    public C20565c(int i) {
        super(2, false);
        this.f63852u = ByteBuffer.allocateDirect(i);
        this.f63852u.position(0);
        ByteBuffer byteBuffer = this.f63852u;
        byteBuffer.limit(byteBuffer.capacity());
    }

    public C20565c(ByteBuffer byteBuffer, boolean z) {
        super(z ? 0 : 2, false);
        if (byteBuffer.isDirect()) {
            this.f63852u = byteBuffer;
            mo5450d(byteBuffer.position());
            mo5447f(byteBuffer.limit());
            return;
        }
        throw new IllegalArgumentException();
    }

    public C20565c(File file) throws IOException {
        super(1, false);
        Throwable th;
        FileInputStream fileInputStream;
        FileChannel fileChannel = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileChannel = fileInputStream.getChannel();
                this.f63852u = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                mo5450d(0);
                mo5447f((int) file.length());
                this.f63832e = 0;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e) {
                        f63851v.mo3390d(e);
                    }
                }
                C20950k.m3084b(fileInputStream);
            } catch (Throwable th2) {
                th = th2;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e2) {
                        f63851v.mo3390d(e2);
                    }
                }
                C20950k.m3084b(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: B */
    public int mo5364B() {
        return this.f63852u.capacity();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: i */
    public byte mo5353i(int i) {
        return this.f63852u.get(i);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: b */
    public int mo5358b(int i, byte[] bArr, int i2, int i3) {
        if ((i + i3 > mo5364B() && (i3 = mo5364B() - i) == 0) || i3 < 0) {
            return -1;
        }
        try {
            this.f63852u.position(i);
            this.f63852u.get(bArr, i2, i3);
            return i3;
        } finally {
            this.f63852u.position(0);
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public void mo5363a(int i, byte b) {
        if (mo5352m()) {
            throw new IllegalStateException("READONLY");
        } else if (i < 0) {
            throw new IllegalArgumentException("index<0: " + i + "<0");
        } else if (i <= mo5364B()) {
            this.f63852u.put(i, b);
        } else {
            throw new IllegalArgumentException("index>capacity(): " + i + ">" + mo5364B());
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5361a(int i, AbstractC20592e eVar) {
        if (!mo5352m()) {
            byte[] A = eVar.mo5365A();
            if (A != null) {
                return mo5360a(i, A, eVar.mo5444j(), eVar.mo5441o());
            }
            AbstractC20592e f = eVar.mo5356f();
            if (!(f instanceof C20565c)) {
                return super.mo5361a(i, eVar);
            }
            ByteBuffer byteBuffer = ((C20565c) f).f63852u;
            ByteBuffer byteBuffer2 = this.f63852u;
            if (byteBuffer == byteBuffer2) {
                byteBuffer = byteBuffer2.duplicate();
            }
            try {
                this.f63852u.position(i);
                int remaining = this.f63852u.remaining();
                int o = eVar.mo5441o();
                if (o <= remaining) {
                    remaining = o;
                }
                byteBuffer.position(eVar.mo5444j());
                byteBuffer.limit(eVar.mo5444j() + remaining);
                this.f63852u.put(byteBuffer);
                return remaining;
            } finally {
                this.f63852u.position(0);
                byteBuffer.limit(byteBuffer.capacity());
                byteBuffer.position(0);
            }
        } else {
            throw new IllegalStateException("READONLY");
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5360a(int i, byte[] bArr, int i2, int i3) {
        if (mo5352m()) {
            throw new IllegalStateException("READONLY");
        } else if (i < 0) {
            throw new IllegalArgumentException("index<0: " + i + "<0");
        } else if (i + i3 <= mo5364B() || (i3 = mo5364B() - i) >= 0) {
            try {
                this.f63852u.position(i);
                int remaining = this.f63852u.remaining();
                if (i3 <= remaining) {
                    remaining = i3;
                }
                if (remaining > 0) {
                    this.f63852u.put(bArr, i2, remaining);
                }
                return remaining;
            } finally {
                this.f63852u.position(0);
            }
        } else {
            throw new IllegalArgumentException("index>capacity(): " + i + ">" + mo5364B());
        }
    }

    @Override // org.eclipse.jetty.p561io.p562a.AbstractC20567e
    /* renamed from: D */
    public ByteBuffer mo5584D() {
        return this.f63852u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        r9.f63853w = null;
        r9.f63854x = r10;
     */
    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo5407a(java.io.InputStream r10, int r11) throws java.io.IOException {
        /*
            r9 = this;
            java.nio.channels.ReadableByteChannel r0 = r9.f63853w
            if (r0 == 0) goto Le
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto Le
            java.io.InputStream r0 = r9.f63854x
            if (r10 == r0) goto L16
        Le:
            java.nio.channels.ReadableByteChannel r0 = java.nio.channels.Channels.newChannel(r10)
            r9.f63853w = r0
            r9.f63854x = r10
        L16:
            if (r11 < 0) goto L1e
            int r0 = r9.mo5403x()
            if (r11 <= r0) goto L22
        L1e:
            int r11 = r9.mo5403x()
        L22:
            int r0 = r9.mo5437s()
            r1 = 0
            r3 = r11
            r2 = r0
            r0 = 0
            r4 = 0
            r5 = 0
        L2c:
            r6 = 0
            if (r0 >= r11) goto L87
            java.nio.ByteBuffer r5 = r9.f63852u     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            r5.position(r2)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            java.nio.ByteBuffer r5 = r9.f63852u     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            int r7 = r2 + r3
            r5.limit(r7)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            java.nio.channels.ReadableByteChannel r5 = r9.f63853w     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            java.nio.ByteBuffer r7 = r9.f63852u     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            int r5 = r5.read(r7)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            if (r5 >= 0) goto L4a
            r9.f63853w = r6     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            r9.f63854x = r10     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            goto L87
        L4a:
            if (r5 <= 0) goto L54
            int r2 = r2 + r5
            int r0 = r0 + r5
            int r3 = r3 - r5
            r9.mo5447f(r2)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            r4 = 0
            goto L5b
        L54:
            int r7 = r4 + 1
            r8 = 1
            if (r4 <= r8) goto L5a
            goto L87
        L5a:
            r4 = r7
        L5b:
            int r7 = r10.available()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            if (r7 > 0) goto L2c
            goto L87
        L62:
            r11 = move-exception
            goto L6a
        L64:
            r11 = move-exception
            r9.f63853w = r6     // Catch: java.lang.Throwable -> L62
            r9.f63854x = r10     // Catch: java.lang.Throwable -> L62
            throw r11     // Catch: java.lang.Throwable -> L62
        L6a:
            java.nio.channels.ReadableByteChannel r0 = r9.f63853w
            if (r0 == 0) goto L78
            boolean r0 = r0.isOpen()
            if (r0 != 0) goto L78
            r9.f63853w = r6
            r9.f63854x = r10
        L78:
            java.nio.ByteBuffer r10 = r9.f63852u
            r10.position(r1)
            java.nio.ByteBuffer r10 = r9.f63852u
            int r0 = r10.capacity()
            r10.limit(r0)
            throw r11
        L87:
            if (r5 >= 0) goto La9
            if (r0 != 0) goto La9
            r11 = -1
            java.nio.channels.ReadableByteChannel r0 = r9.f63853w
            if (r0 == 0) goto L9a
            boolean r0 = r0.isOpen()
            if (r0 != 0) goto L9a
            r9.f63853w = r6
            r9.f63854x = r10
        L9a:
            java.nio.ByteBuffer r10 = r9.f63852u
            r10.position(r1)
            java.nio.ByteBuffer r10 = r9.f63852u
            int r0 = r10.capacity()
            r10.limit(r0)
            return r11
        La9:
            java.nio.channels.ReadableByteChannel r11 = r9.f63853w
            if (r11 == 0) goto Lb7
            boolean r11 = r11.isOpen()
            if (r11 != 0) goto Lb7
            r9.f63853w = r6
            r9.f63854x = r10
        Lb7:
            java.nio.ByteBuffer r10 = r9.f63852u
            r10.position(r1)
            java.nio.ByteBuffer r10 = r9.f63852u
            int r11 = r10.capacity()
            r10.limit(r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.p561io.p562a.C20565c.mo5407a(java.io.InputStream, int):int");
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public void mo5406a(OutputStream outputStream) throws IOException {
        int write;
        WritableByteChannel writableByteChannel = this.f63855y;
        if (writableByteChannel == null || !writableByteChannel.isOpen() || outputStream != this.f63856z) {
            this.f63855y = Channels.newChannel(outputStream);
            this.f63856z = outputStream;
        }
        synchronized (this.f63852u) {
            loop0: while (true) {
                int i = 0;
                while (mo5443k() && this.f63855y.isOpen()) {
                    try {
                        this.f63852u.position(mo5444j());
                        this.f63852u.limit(mo5437s());
                        write = this.f63855y.write(this.f63852u);
                        if (write < 0) {
                            break loop0;
                        } else if (write > 0) {
                            break;
                        } else {
                            i++;
                            if (i > 1) {
                                break loop0;
                            }
                        }
                    } catch (IOException e) {
                        this.f63855y = null;
                        this.f63856z = null;
                        throw e;
                    }
                }
                mo5446g(write);
            }
            if (this.f63855y != null && !this.f63855y.isOpen()) {
                this.f63855y = null;
                this.f63856z = null;
            }
            this.f63852u.position(0);
            this.f63852u.limit(this.f63852u.capacity());
        }
    }
}
