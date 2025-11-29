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

/* renamed from: io.fabric.sdk.android.services.common.q */
/* loaded from: classes.dex */
public class C17633q implements Closeable {

    /* renamed from: a */
    static final int f55975a = 16;

    /* renamed from: c */
    private static final Logger f55976c = Logger.getLogger(C17633q.class.getName());

    /* renamed from: d */
    private static final int f55977d = 4096;

    /* renamed from: b */
    int f55978b;

    /* renamed from: e */
    private final RandomAccessFile f55979e;

    /* renamed from: f */
    private int f55980f;

    /* renamed from: g */
    private C17635a f55981g;

    /* renamed from: h */
    private C17635a f55982h;

    /* renamed from: i */
    private final byte[] f55983i;

    /* renamed from: io.fabric.sdk.android.services.common.q$c */
    /* loaded from: classes.dex */
    public interface AbstractC17637c {
        /* renamed from: a */
        void mo17761a(InputStream inputStream, int i) throws IOException;
    }

    public C17633q(File file) throws IOException {
        this.f55983i = new byte[16];
        if (!file.exists()) {
            m17782a(file);
        }
        this.f55979e = m17772b(file);
        m17763g();
    }

    C17633q(RandomAccessFile randomAccessFile) throws IOException {
        this.f55983i = new byte[16];
        this.f55979e = randomAccessFile;
        m17763g();
    }

    /* renamed from: b */
    private static void m17770b(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    /* renamed from: a */
    private static void m17777a(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            m17770b(bArr, i, i2);
            i += 4;
        }
    }

    /* renamed from: a */
    private static int m17779a(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    /* renamed from: g */
    private void m17763g() throws IOException {
        this.f55979e.seek(0L);
        this.f55979e.readFully(this.f55983i);
        this.f55978b = m17779a(this.f55983i, 0);
        if (this.f55978b <= this.f55979e.length()) {
            this.f55980f = m17779a(this.f55983i, 4);
            int a = m17779a(this.f55983i, 8);
            int a2 = m17779a(this.f55983i, 12);
            this.f55981g = m17790a(a);
            this.f55982h = m17790a(a2);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f55978b + ", Actual length: " + this.f55979e.length());
    }

    /* renamed from: a */
    private void m17788a(int i, int i2, int i3, int i4) throws IOException {
        m17777a(this.f55983i, i, i2, i3, i4);
        this.f55979e.seek(0L);
        this.f55979e.write(this.f55983i);
    }

    /* renamed from: a */
    private C17635a m17790a(int i) throws IOException {
        if (i == 0) {
            return C17635a.f55988b;
        }
        this.f55979e.seek(i);
        return new C17635a(i, this.f55979e.readInt());
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private static void m17782a(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile b = m17772b(file2);
        try {
            b.setLength(4096L);
            b.seek(0L);
            byte[] bArr = new byte[16];
            m17777a(bArr, 4096, 0, 0, 0);
            b.write(bArr);
            b.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            b.close();
            throw th;
        }
    }

    /* renamed from: b */
    private static RandomAccessFile m17772b(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m17775b(int i) {
        int i2 = this.f55978b;
        return i < i2 ? i : (i + 16) - i2;
    }

    /* renamed from: a */
    private void m17787a(int i, byte[] bArr, int i2, int i3) throws IOException {
        int b = m17775b(i);
        int i4 = b + i3;
        int i5 = this.f55978b;
        if (i4 <= i5) {
            this.f55979e.seek(b);
            this.f55979e.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - b;
        this.f55979e.seek(b);
        this.f55979e.write(bArr, i2, i6);
        this.f55979e.seek(16L);
        this.f55979e.write(bArr, i2 + i6, i3 - i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m17774b(int i, byte[] bArr, int i2, int i3) throws IOException {
        int b = m17775b(i);
        int i4 = b + i3;
        int i5 = this.f55978b;
        if (i4 <= i5) {
            this.f55979e.seek(b);
            this.f55979e.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - b;
        this.f55979e.seek(b);
        this.f55979e.readFully(bArr, i2, i6);
        this.f55979e.seek(16L);
        this.f55979e.readFully(bArr, i2 + i6, i3 - i6);
    }

    /* renamed from: a */
    public void m17780a(byte[] bArr) throws IOException {
        m17778a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public synchronized void m17778a(byte[] bArr, int i, int i2) throws IOException {
        m17771b(bArr, "buffer");
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        m17768c(i2);
        boolean b = m17776b();
        C17635a aVar = new C17635a(b ? 16 : m17775b(this.f55982h.f55989c + 4 + this.f55982h.f55990d), i2);
        m17770b(this.f55983i, 0, i2);
        m17787a(aVar.f55989c, this.f55983i, 0, 4);
        m17787a(aVar.f55989c + 4, bArr, i, i2);
        m17788a(this.f55978b, this.f55980f + 1, b ? aVar.f55989c : this.f55981g.f55989c, aVar.f55989c);
        this.f55982h = aVar;
        this.f55980f++;
        if (b) {
            this.f55981g = this.f55982h;
        }
    }

    /* renamed from: a */
    public int m17791a() {
        if (this.f55980f == 0) {
            return 16;
        }
        if (this.f55982h.f55989c >= this.f55981g.f55989c) {
            return (this.f55982h.f55989c - this.f55981g.f55989c) + 4 + this.f55982h.f55990d + 16;
        }
        return (((this.f55982h.f55989c + 4) + this.f55982h.f55990d) + this.f55978b) - this.f55981g.f55989c;
    }

    /* renamed from: h */
    private int m17762h() {
        return this.f55978b - m17791a();
    }

    /* renamed from: b */
    public synchronized boolean m17776b() {
        return this.f55980f == 0;
    }

    /* renamed from: c */
    private void m17768c(int i) throws IOException {
        int i2 = i + 4;
        int h = m17762h();
        if (h < i2) {
            int i3 = this.f55978b;
            do {
                h += i3;
                i3 <<= 1;
            } while (h < i2);
            m17766d(i3);
            int b = m17775b(this.f55982h.f55989c + 4 + this.f55982h.f55990d);
            if (b < this.f55981g.f55989c) {
                FileChannel channel = this.f55979e.getChannel();
                channel.position(this.f55978b);
                long j = b - 4;
                if (channel.transferTo(16L, j, channel) != j) {
                    throw new AssertionError("Copied insufficient number of bytes!");
                }
            }
            if (this.f55982h.f55989c < this.f55981g.f55989c) {
                int i4 = (this.f55978b + this.f55982h.f55989c) - 16;
                m17788a(i3, this.f55980f, this.f55981g.f55989c, i4);
                this.f55982h = new C17635a(i4, this.f55982h.f55990d);
            } else {
                m17788a(i3, this.f55980f, this.f55981g.f55989c, this.f55982h.f55989c);
            }
            this.f55978b = i3;
        }
    }

    /* renamed from: d */
    private void m17766d(int i) throws IOException {
        this.f55979e.setLength(i);
        this.f55979e.getChannel().force(true);
    }

    /* renamed from: c */
    public synchronized byte[] m17769c() throws IOException {
        if (m17776b()) {
            return null;
        }
        int i = this.f55981g.f55990d;
        byte[] bArr = new byte[i];
        m17774b(this.f55981g.f55989c + 4, bArr, 0, i);
        return bArr;
    }

    /* renamed from: a */
    public synchronized void m17786a(AbstractC17637c cVar) throws IOException {
        if (this.f55980f > 0) {
            cVar.mo17761a(new C17636b(this.f55981g), this.f55981g.f55990d);
        }
    }

    /* renamed from: b */
    public synchronized void m17773b(AbstractC17637c cVar) throws IOException {
        int i = this.f55981g.f55989c;
        for (int i2 = 0; i2 < this.f55980f; i2++) {
            C17635a a = m17790a(i);
            cVar.mo17761a(new C17636b(a), a.f55990d);
            i = m17775b(a.f55989c + 4 + a.f55990d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static <T> T m17771b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.fabric.sdk.android.services.common.q$b */
    /* loaded from: classes.dex */
    public final class C17636b extends InputStream {

        /* renamed from: b */
        private int f55992b;

        /* renamed from: c */
        private int f55993c;

        private C17636b(C17635a aVar) {
            this.f55992b = C17633q.this.m17775b(aVar.f55989c + 4);
            this.f55993c = aVar.f55990d;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            C17633q.m17771b(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.f55993c;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            C17633q.this.m17774b(this.f55992b, bArr, i, i2);
            this.f55992b = C17633q.this.m17775b(this.f55992b + i2);
            this.f55993c -= i2;
            return i2;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f55993c == 0) {
                return -1;
            }
            C17633q.this.f55979e.seek(this.f55992b);
            int read = C17633q.this.f55979e.read();
            this.f55992b = C17633q.this.m17775b(this.f55992b + 1);
            this.f55993c--;
            return read;
        }
    }

    /* renamed from: d */
    public synchronized int m17767d() {
        return this.f55980f;
    }

    /* renamed from: e */
    public synchronized void m17765e() throws IOException {
        if (m17776b()) {
            throw new NoSuchElementException();
        } else if (this.f55980f == 1) {
            m17764f();
        } else {
            int b = m17775b(this.f55981g.f55989c + 4 + this.f55981g.f55990d);
            m17774b(b, this.f55983i, 0, 4);
            int a = m17779a(this.f55983i, 0);
            m17788a(this.f55978b, this.f55980f - 1, b, this.f55982h.f55989c);
            this.f55980f--;
            this.f55981g = new C17635a(b, a);
        }
    }

    /* renamed from: f */
    public synchronized void m17764f() throws IOException {
        m17788a(4096, 0, 0, 0);
        this.f55980f = 0;
        this.f55981g = C17635a.f55988b;
        this.f55982h = C17635a.f55988b;
        if (this.f55978b > 4096) {
            m17766d(4096);
        }
        this.f55978b = 4096;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f55979e.close();
    }

    /* renamed from: a */
    public boolean m17789a(int i, int i2) {
        return (m17791a() + 4) + i <= i2;
    }

    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f55978b);
        sb.append(", size=");
        sb.append(this.f55980f);
        sb.append(", first=");
        sb.append(this.f55981g);
        sb.append(", last=");
        sb.append(this.f55982h);
        sb.append(", element lengths=[");
        try {
            m17773b(new AbstractC17637c() { // from class: io.fabric.sdk.android.services.common.q.1

                /* renamed from: a */
                boolean f55984a = true;

                @Override // io.fabric.sdk.android.services.common.C17633q.AbstractC17637c
                /* renamed from: a */
                public void mo17761a(InputStream inputStream, int i) throws IOException {
                    if (this.f55984a) {
                        this.f55984a = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(i);
                }
            });
        } catch (IOException e) {
            f55976c.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.fabric.sdk.android.services.common.q$a */
    /* loaded from: classes.dex */
    public static class C17635a {

        /* renamed from: a */
        static final int f55987a = 4;

        /* renamed from: b */
        static final C17635a f55988b = new C17635a(0, 0);

        /* renamed from: c */
        final int f55989c;

        /* renamed from: d */
        final int f55990d;

        C17635a(int i, int i2) {
            this.f55989c = i;
            this.f55990d = i2;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f55989c + ", length = " + this.f55990d + "]";
        }
    }
}
