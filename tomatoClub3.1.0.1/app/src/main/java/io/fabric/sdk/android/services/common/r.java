package io.fabric.sdk.android.services.common;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: QueueFile.java */
/* loaded from: classes2.dex */
public class r implements Closeable {
    private static final Logger g = Logger.getLogger(r.class.getName());
    private final RandomAccessFile a;
    int b;
    private int c;
    private b d;
    private b e;
    private final byte[] f = new byte[16];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: QueueFile.java */
    /* loaded from: classes2.dex */
    public class a implements d {
        boolean a = true;
        final /* synthetic */ StringBuilder b;

        a(r rVar, StringBuilder sb) {
            this.b = sb;
        }

        @Override // io.fabric.sdk.android.services.common.r.d
        public void read(InputStream inputStream, int i) throws IOException {
            if (this.a) {
                this.a = false;
            } else {
                this.b.append(", ");
            }
            this.b.append(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: QueueFile.java */
    /* loaded from: classes2.dex */
    public static class b {
        static final b c = new b(0, 0);
        final int a;
        final int b;

        b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            return b.class.getSimpleName() + "[position = " + this.a + ", length = " + this.b + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QueueFile.java */
    /* loaded from: classes2.dex */
    public final class c extends InputStream {
        private int a;
        private int b;

        /* synthetic */ c(r rVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            r.b(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.b;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            r.this.a(this.a, bArr, i, i2);
            this.a = r.this.e(this.a + i2);
            this.b -= i2;
            return i2;
        }

        private c(b bVar) {
            this.a = r.this.e(bVar.a + 4);
            this.b = bVar.b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.b == 0) {
                return -1;
            }
            r.this.a.seek(this.a);
            int read = r.this.a.read();
            this.a = r.this.e(this.a + 1);
            this.b--;
            return read;
        }
    }

    /* compiled from: QueueFile.java */
    /* loaded from: classes2.dex */
    public interface d {
        void read(InputStream inputStream, int i) throws IOException;
    }

    public r(File file) throws IOException {
        if (!file.exists()) {
            a(file);
        }
        this.a = b(file);
        r();
    }

    private static void b(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    private b c(int i) throws IOException {
        if (i == 0) {
            return b.c;
        }
        this.a.seek(i);
        return new b(i, this.a.readInt());
    }

    private void d(int i) throws IOException {
        this.a.setLength(i);
        this.a.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int e(int i) {
        int i2 = this.b;
        return i < i2 ? i : (i + 16) - i2;
    }

    private void r() throws IOException {
        this.a.seek(0L);
        this.a.readFully(this.f);
        this.b = a(this.f, 0);
        if (this.b <= this.a.length()) {
            this.c = a(this.f, 4);
            int a2 = a(this.f, 8);
            int a3 = a(this.f, 12);
            this.d = c(a2);
            this.e = c(a3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.b + ", Actual length: " + this.a.length());
    }

    private int s() {
        return this.b - q();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.a.close();
    }

    public synchronized void n() throws IOException {
        a(4096, 0, 0, 0);
        this.c = 0;
        this.d = b.c;
        this.e = b.c;
        if (this.b > 4096) {
            d(4096);
        }
        this.b = 4096;
    }

    public synchronized boolean o() {
        return this.c == 0;
    }

    public synchronized void p() throws IOException {
        if (o()) {
            throw new NoSuchElementException();
        } else if (this.c == 1) {
            n();
        } else {
            int e = e(this.d.a + 4 + this.d.b);
            a(e, this.f, 0, 4);
            int a2 = a(this.f, 0);
            a(this.b, this.c - 1, e, this.e.a);
            this.c--;
            this.d = new b(e, a2);
        }
    }

    public int q() {
        if (this.c == 0) {
            return 16;
        }
        b bVar = this.e;
        int i = bVar.a;
        int i2 = this.d.a;
        if (i >= i2) {
            return (i - i2) + 4 + bVar.b + 16;
        }
        return (((i + 4) + bVar.b) + this.b) - i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(r.class.getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", first=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", element lengths=[");
        try {
            a(new a(this, sb));
        } catch (IOException e) {
            g.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    private static void a(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            b(bArr, i, i2);
            i += 4;
        }
    }

    private static RandomAccessFile b(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    private void b(int i, byte[] bArr, int i2, int i3) throws IOException {
        int e = e(i);
        int i4 = e + i3;
        int i5 = this.b;
        if (i4 <= i5) {
            this.a.seek(e);
            this.a.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - e;
        this.a.seek(e);
        this.a.write(bArr, i2, i6);
        this.a.seek(16L);
        this.a.write(bArr, i2 + i6, i3 - i6);
    }

    private static int a(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    private void a(int i, int i2, int i3, int i4) throws IOException {
        a(this.f, i, i2, i3, i4);
        this.a.seek(0L);
        this.a.write(this.f);
    }

    /* JADX WARN: Finally extract failed */
    private static void a(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile b2 = b(file2);
        try {
            b2.setLength(4096L);
            b2.seek(0L);
            byte[] bArr = new byte[16];
            a(bArr, 4096, 0, 0, 0);
            b2.write(bArr);
            b2.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            b2.close();
            throw th;
        }
    }

    private void b(int i) throws IOException {
        int i2 = i + 4;
        int s = s();
        if (s < i2) {
            int i3 = this.b;
            do {
                s += i3;
                i3 <<= 1;
            } while (s < i2);
            d(i3);
            b bVar = this.e;
            int e = e(bVar.a + 4 + bVar.b);
            if (e < this.d.a) {
                FileChannel channel = this.a.getChannel();
                channel.position(this.b);
                long j = e - 4;
                if (channel.transferTo(16L, j, channel) != j) {
                    throw new AssertionError("Copied insufficient number of bytes!");
                }
            }
            int i4 = this.e.a;
            int i5 = this.d.a;
            if (i4 < i5) {
                int i6 = (this.b + i4) - 16;
                a(i3, this.c, i5, i6);
                this.e = new b(i6, this.e.b);
            } else {
                a(i3, this.c, i5, i4);
            }
            this.b = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, byte[] bArr, int i2, int i3) throws IOException {
        int e = e(i);
        int i4 = e + i3;
        int i5 = this.b;
        if (i4 <= i5) {
            this.a.seek(e);
            this.a.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - e;
        this.a.seek(e);
        this.a.readFully(bArr, i2, i6);
        this.a.seek(16L);
        this.a.readFully(bArr, i2 + i6, i3 - i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public void a(byte[] bArr) throws IOException {
        a(bArr, 0, bArr.length);
    }

    public synchronized void a(byte[] bArr, int i, int i2) throws IOException {
        b(bArr, "buffer");
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        b(i2);
        boolean o = o();
        b bVar = new b(o ? 16 : e(this.e.a + 4 + this.e.b), i2);
        b(this.f, 0, i2);
        b(bVar.a, this.f, 0, 4);
        b(bVar.a + 4, bArr, i, i2);
        a(this.b, this.c + 1, o ? bVar.a : this.d.a, bVar.a);
        this.e = bVar;
        this.c++;
        if (o) {
            this.d = this.e;
        }
    }

    public synchronized void a(d dVar) throws IOException {
        int i = this.d.a;
        for (int i2 = 0; i2 < this.c; i2++) {
            b c2 = c(i);
            dVar.read(new c(this, c2, null), c2.b);
            i = e(c2.a + 4 + c2.b);
        }
    }

    public boolean a(int i, int i2) {
        return (q() + 4) + i <= i2;
    }
}
