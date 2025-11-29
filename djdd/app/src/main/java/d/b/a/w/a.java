package d.b.a.w;

import a.b.a.g0;
import a.b.a.h0;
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

/* compiled from: ByteBufferUtil.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int f7256a = 16384;

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReference<byte[]> f7257b = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferUtil.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        final int f7261a;

        /* renamed from: b  reason: collision with root package name */
        final int f7262b;

        /* renamed from: c  reason: collision with root package name */
        final byte[] f7263c;

        b(@g0 byte[] bArr, int i2, int i3) {
            this.f7263c = bArr;
            this.f7261a = i2;
            this.f7262b = i3;
        }
    }

    private a() {
    }

    @g0
    public static ByteBuffer a(@g0 File file) throws IOException {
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

    @g0
    public static byte[] b(@g0 ByteBuffer byteBuffer) {
        b a2 = a(byteBuffer);
        if (a2 != null && a2.f7261a == 0 && a2.f7262b == a2.f7263c.length) {
            return byteBuffer.array();
        }
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[asReadOnlyBuffer.limit()];
        asReadOnlyBuffer.position(0);
        asReadOnlyBuffer.get(bArr);
        return bArr;
    }

    @g0
    public static InputStream c(@g0 ByteBuffer byteBuffer) {
        return new C0182a(byteBuffer);
    }

    /* compiled from: ByteBufferUtil.java */
    /* renamed from: d.b.a.w.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0182a extends InputStream {

        /* renamed from: c  reason: collision with root package name */
        private static final int f7258c = -1;
        @g0

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f7259a;

        /* renamed from: b  reason: collision with root package name */
        private int f7260b = -1;

        C0182a(@g0 ByteBuffer byteBuffer) {
            this.f7259a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f7259a.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i2) {
            this.f7260b = this.f7259a.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (!this.f7259a.hasRemaining()) {
                return -1;
            }
            return this.f7259a.get();
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            if (this.f7260b != -1) {
                this.f7259a.position(this.f7260b);
            } else {
                throw new IOException("Cannot reset to unset mark position");
            }
        }

        @Override // java.io.InputStream
        public long skip(long j2) throws IOException {
            if (!this.f7259a.hasRemaining()) {
                return -1L;
            }
            long min = Math.min(j2, available());
            ByteBuffer byteBuffer = this.f7259a;
            byteBuffer.position((int) (byteBuffer.position() + min));
            return min;
        }

        @Override // java.io.InputStream
        public int read(@g0 byte[] bArr, int i2, int i3) throws IOException {
            if (!this.f7259a.hasRemaining()) {
                return -1;
            }
            int min = Math.min(i3, available());
            this.f7259a.get(bArr, i2, min);
            return min;
        }
    }

    public static void a(@g0 ByteBuffer byteBuffer, @g0 File file) throws IOException {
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

    public static void a(@g0 ByteBuffer byteBuffer, @g0 OutputStream outputStream) throws IOException {
        b a2 = a(byteBuffer);
        if (a2 != null) {
            byte[] bArr = a2.f7263c;
            int i2 = a2.f7261a;
            outputStream.write(bArr, i2, a2.f7262b + i2);
            return;
        }
        byte[] andSet = f7257b.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[f7256a];
        }
        while (byteBuffer.remaining() > 0) {
            int min = Math.min(byteBuffer.remaining(), andSet.length);
            byteBuffer.get(andSet, 0, min);
            outputStream.write(andSet, 0, min);
        }
        f7257b.set(andSet);
    }

    @g0
    public static ByteBuffer a(@g0 InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(f7256a);
        byte[] andSet = f7257b.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[f7256a];
        }
        while (true) {
            int read = inputStream.read(andSet);
            if (read >= 0) {
                byteArrayOutputStream.write(andSet, 0, read);
            } else {
                f7257b.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return (ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0);
            }
        }
    }

    @h0
    private static b a(@g0 ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }
}
