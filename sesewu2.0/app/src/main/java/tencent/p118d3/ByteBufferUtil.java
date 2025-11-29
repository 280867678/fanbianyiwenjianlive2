package tencent.p118d3;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: tencent.d3.a */
/* loaded from: classes.dex */
public final class ByteBufferUtil {

    /* renamed from: a */
    public static final AtomicReference<byte[]> f7187a = new AtomicReference<>();

    /* compiled from: ByteBufferUtil.java */
    /* renamed from: tencent.d3.a$b */
    /* loaded from: classes.dex */
    public static final class C1475b {

        /* renamed from: a */
        public final int f7190a;

        /* renamed from: b */
        public final int f7191b;

        /* renamed from: c */
        public final byte[] f7192c;

        public C1475b(byte[] bArr, int i, int i2) {
            this.f7192c = bArr;
            this.f7190a = i;
            this.f7191b = i2;
        }
    }

    /* renamed from: a */
    public static ByteBuffer m9266a(File file) {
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
            } else {
                throw new IOException("File unsuitable for memory mapping");
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    /* renamed from: b */
    public static void m9265b(ByteBuffer byteBuffer, File file) {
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
                try {
                    fileChannel.close();
                } catch (IOException unused) {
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

    /* compiled from: ByteBufferUtil.java */
    /* renamed from: tencent.d3.a$a */
    /* loaded from: classes.dex */
    public static class C1474a extends InputStream {

        /* renamed from: a */
        public final ByteBuffer f7188a;

        /* renamed from: b */
        public int f7189b = -1;

        public C1474a(ByteBuffer byteBuffer) {
            this.f7188a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f7188a.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.f7189b = this.f7188a.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (!this.f7188a.hasRemaining()) {
                return -1;
            }
            return this.f7188a.get() & 255;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i = this.f7189b;
            if (i != -1) {
                this.f7188a.position(i);
            } else {
                throw new IOException("Cannot reset to unset mark position");
            }
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (!this.f7188a.hasRemaining()) {
                return -1L;
            }
            long min = Math.min(j, available());
            ByteBuffer byteBuffer = this.f7188a;
            byteBuffer.position((int) (byteBuffer.position() + min));
            return min;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (!this.f7188a.hasRemaining()) {
                return -1;
            }
            int min = Math.min(i2, available());
            this.f7188a.get(bArr, i, min);
            return min;
        }
    }
}
