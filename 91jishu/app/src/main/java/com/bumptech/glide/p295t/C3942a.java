package com.bumptech.glide.p295t;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.bumptech.glide.t.a */
/* loaded from: classes.dex */
public final class C3942a {

    /* renamed from: a */
    private static final AtomicReference<byte[]> f14950a = new AtomicReference<>();

    /* renamed from: com.bumptech.glide.t.a$a */
    /* loaded from: classes.dex */
    private static class C3943a extends InputStream {

        /* renamed from: a */
        private final ByteBuffer f14951a;

        /* renamed from: b */
        private int f14952b = -1;

        C3943a(ByteBuffer byteBuffer) {
            this.f14951a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f14951a.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.f14952b = this.f14951a.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (!this.f14951a.hasRemaining()) {
                return -1;
            }
            return this.f14951a.get() & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (!this.f14951a.hasRemaining()) {
                return -1;
            }
            int min = Math.min(i2, available());
            this.f14951a.get(bArr, i, min);
            return min;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i = this.f14952b;
            if (i == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f14951a.position(i);
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (!this.f14951a.hasRemaining()) {
                return -1L;
            }
            long min = Math.min(j, available());
            ByteBuffer byteBuffer = this.f14951a;
            byteBuffer.position((int) (byteBuffer.position() + min));
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.a$b */
    /* loaded from: classes.dex */
    public static final class C3944b {

        /* renamed from: a */
        final int f14953a;

        /* renamed from: b */
        final int f14954b;

        /* renamed from: c */
        final byte[] f14955c;

        C3944b(byte[] bArr, int i, int i2) {
            this.f14955c = bArr;
            this.f14953a = i;
            this.f14954b = i2;
        }
    }

    /* renamed from: a */
    public static ByteBuffer m12995a(File file) {
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                fileChannel = randomAccessFile.getChannel();
                MappedByteBuffer load = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                try {
                    fileChannel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                return load;
            } catch (Throwable th) {
                th = th;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    /* renamed from: b */
    public static ByteBuffer m12994b(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = f14950a.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int read = inputStream.read(andSet);
            if (read < 0) {
                f14950a.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return (ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0);
            }
            byteArrayOutputStream.write(andSet, 0, read);
        }
    }

    /* renamed from: c */
    private static C3944b m12993c(ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new C3944b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    /* renamed from: d */
    public static byte[] m12992d(ByteBuffer byteBuffer) {
        C3944b m12993c = m12993c(byteBuffer);
        if (m12993c != null && m12993c.f14953a == 0 && m12993c.f14954b == m12993c.f14955c.length) {
            return byteBuffer.array();
        }
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[asReadOnlyBuffer.limit()];
        asReadOnlyBuffer.position(0);
        asReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: e */
    public static void m12991e(ByteBuffer byteBuffer, File file) {
        RandomAccessFile randomAccessFile;
        byteBuffer.position(0);
        FileChannel fileChannel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                fileChannel = randomAccessFile.getChannel();
                fileChannel.write(byteBuffer);
                fileChannel.force(false);
                fileChannel.close();
                randomAccessFile.close();
                try {
                    fileChannel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th) {
                th = th;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    /* renamed from: f */
    public static InputStream m12990f(ByteBuffer byteBuffer) {
        return new C3943a(byteBuffer);
    }
}
