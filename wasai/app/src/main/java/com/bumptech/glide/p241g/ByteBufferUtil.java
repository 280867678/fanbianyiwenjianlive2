package com.bumptech.glide.p241g;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.bumptech.glide.g.a */
/* loaded from: classes.dex */
public final class ByteBufferUtil {

    /* renamed from: a */
    private static final AtomicReference<byte[]> f13632a = new AtomicReference<>();

    /* renamed from: a */
    public static ByteBuffer m11260a(File file) throws IOException {
        Throwable th;
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            } else if (length != 0) {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    try {
                        MappedByteBuffer load = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                        if (channel != null) {
                            try {
                                channel.close();
                            } catch (IOException unused) {
                            }
                        }
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused2) {
                        }
                        return load;
                    } catch (Throwable th2) {
                        th = th2;
                        fileChannel = channel;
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
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                throw new IOException("File unsuitable for memory mapping");
            }
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = null;
        }
    }

    /* renamed from: a */
    public static void m11258a(ByteBuffer byteBuffer, File file) throws IOException {
        Throwable th;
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
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused) {
                    }
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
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
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    /* renamed from: a */
    public static byte[] m11259a(ByteBuffer byteBuffer) {
        C2712b c = m11256c(byteBuffer);
        if (c != null && c.f13635a == 0 && c.f13636b == c.f13637c.length) {
            return byteBuffer.array();
        }
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[asReadOnlyBuffer.limit()];
        asReadOnlyBuffer.position(0);
        asReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: b */
    public static InputStream m11257b(ByteBuffer byteBuffer) {
        return new C2711a(byteBuffer);
    }

    /* renamed from: c */
    private static C2712b m11256c(ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new C2712b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferUtil.java */
    /* renamed from: com.bumptech.glide.g.a$b */
    /* loaded from: classes.dex */
    public static final class C2712b {

        /* renamed from: a */
        final int f13635a;

        /* renamed from: b */
        final int f13636b;

        /* renamed from: c */
        final byte[] f13637c;

        C2712b(byte[] bArr, int i, int i2) {
            this.f13637c = bArr;
            this.f13635a = i;
            this.f13636b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteBufferUtil.java */
    /* renamed from: com.bumptech.glide.g.a$a */
    /* loaded from: classes.dex */
    public static class C2711a extends InputStream {

        /* renamed from: a */
        private final ByteBuffer f13633a;

        /* renamed from: b */
        private int f13634b = -1;

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        C2711a(ByteBuffer byteBuffer) {
            this.f13633a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f13633a.remaining();
        }

        @Override // java.io.InputStream
        public int read() {
            if (!this.f13633a.hasRemaining()) {
                return -1;
            }
            return this.f13633a.get();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.f13634b = this.f13633a.position();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!this.f13633a.hasRemaining()) {
                return -1;
            }
            int min = Math.min(i2, available());
            this.f13633a.get(bArr, i, min);
            return min;
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            if (this.f13634b != -1) {
                this.f13633a.position(this.f13634b);
            } else {
                throw new IOException("Cannot reset to unset mark position");
            }
        }

        @Override // java.io.InputStream
        public long skip(long j) throws IOException {
            if (!this.f13633a.hasRemaining()) {
                return -1L;
            }
            long min = Math.min(j, available());
            ByteBuffer byteBuffer = this.f13633a;
            byteBuffer.position((int) (byteBuffer.position() + min));
            return min;
        }
    }
}
