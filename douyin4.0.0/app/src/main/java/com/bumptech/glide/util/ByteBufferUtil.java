package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.bumptech.glide.util.a */
/* loaded from: classes.dex */
public final class ByteBufferUtil {

    /* renamed from: a */
    private static final int f14323a = 16384;

    /* renamed from: b */
    private static final AtomicReference<byte[]> f14324b = new AtomicReference<>();

    private ByteBufferUtil() {
    }

    @NonNull
    /* renamed from: a */
    public static ByteBuffer m27386a(@NonNull File file) throws IOException {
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
    public static void m27383a(@NonNull ByteBuffer byteBuffer, @NonNull File file) throws IOException {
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
    public static void m27382a(@NonNull ByteBuffer byteBuffer, @NonNull OutputStream outputStream) throws IOException {
        C2266b c = m27380c(byteBuffer);
        if (c != null) {
            outputStream.write(c.f14330c, c.f14328a, c.f14328a + c.f14329b);
            return;
        }
        byte[] andSet = f14324b.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (byteBuffer.remaining() > 0) {
            int min = Math.min(byteBuffer.remaining(), andSet.length);
            byteBuffer.get(andSet, 0, min);
            outputStream.write(andSet, 0, min);
        }
        f14324b.set(andSet);
    }

    @NonNull
    /* renamed from: a */
    public static byte[] m27384a(@NonNull ByteBuffer byteBuffer) {
        C2266b c = m27380c(byteBuffer);
        if (c != null && c.f14328a == 0 && c.f14329b == c.f14330c.length) {
            return byteBuffer.array();
        }
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[asReadOnlyBuffer.limit()];
        asReadOnlyBuffer.position(0);
        asReadOnlyBuffer.get(bArr);
        return bArr;
    }

    @NonNull
    /* renamed from: b */
    public static InputStream m27381b(@NonNull ByteBuffer byteBuffer) {
        return new C2265a(byteBuffer);
    }

    @NonNull
    /* renamed from: a */
    public static ByteBuffer m27385a(@NonNull InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = f14324b.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int read = inputStream.read(andSet);
            if (read >= 0) {
                byteArrayOutputStream.write(andSet, 0, read);
            } else {
                f14324b.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return (ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0);
            }
        }
    }

    @Nullable
    /* renamed from: c */
    private static C2266b m27380c(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new C2266b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferUtil.java */
    /* renamed from: com.bumptech.glide.util.a$b */
    /* loaded from: classes.dex */
    public static final class C2266b {

        /* renamed from: a */
        final int f14328a;

        /* renamed from: b */
        final int f14329b;

        /* renamed from: c */
        final byte[] f14330c;

        C2266b(@NonNull byte[] bArr, int i, int i2) {
            this.f14330c = bArr;
            this.f14328a = i;
            this.f14329b = i2;
        }
    }

    /* compiled from: ByteBufferUtil.java */
    /* renamed from: com.bumptech.glide.util.a$a */
    /* loaded from: classes.dex */
    private static class C2265a extends InputStream {

        /* renamed from: a */
        private static final int f14325a = -1;
        @NonNull

        /* renamed from: b */
        private final ByteBuffer f14326b;

        /* renamed from: c */
        private int f14327c = -1;

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        C2265a(@NonNull ByteBuffer byteBuffer) {
            this.f14326b = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f14326b.remaining();
        }

        @Override // java.io.InputStream
        public int read() {
            if (!this.f14326b.hasRemaining()) {
                return -1;
            }
            return this.f14326b.get() & 255;
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.f14327c = this.f14326b.position();
        }

        @Override // java.io.InputStream
        public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
            if (!this.f14326b.hasRemaining()) {
                return -1;
            }
            int min = Math.min(i2, available());
            this.f14326b.get(bArr, i, min);
            return min;
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            if (this.f14327c != -1) {
                this.f14326b.position(this.f14327c);
            } else {
                throw new IOException("Cannot reset to unset mark position");
            }
        }

        @Override // java.io.InputStream
        public long skip(long j) throws IOException {
            if (!this.f14326b.hasRemaining()) {
                return -1L;
            }
            long min = Math.min(j, available());
            ByteBuffer byteBuffer = this.f14326b;
            byteBuffer.position((int) (byteBuffer.position() + min));
            return min;
        }
    }
}
