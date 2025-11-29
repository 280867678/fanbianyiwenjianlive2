package tencent.p498p9;

import androidx.recyclerview.widget.RecyclerView;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.p9.e */
/* loaded from: classes.dex */
public class QueueFile implements Closeable {

    /* renamed from: g */
    public static final Logger f17158g = Logger.getLogger(QueueFile.class.getName());

    /* renamed from: a */
    public final RandomAccessFile f17159a;

    /* renamed from: b */
    public int f17160b;

    /* renamed from: c */
    public int f17161c;

    /* renamed from: d */
    public C4303b f17162d;

    /* renamed from: e */
    public C4303b f17163e;

    /* renamed from: f */
    public final byte[] f17164f = new byte[16];

    /* compiled from: QueueFile.java */
    /* renamed from: tencent.p9.e$a */
    /* loaded from: classes.dex */
    public class C4302a implements AbstractC4305d {

        /* renamed from: a */
        public boolean f17165a = true;

        /* renamed from: b */
        public final /* synthetic */ StringBuilder f17166b;

        public C4302a(QueueFile eVar, StringBuilder sb) {
            this.f17166b = sb;
        }

        @Override // tencent.p498p9.QueueFile.AbstractC4305d
        /* renamed from: a */
        public void mo4917a(InputStream inputStream, int i) {
            if (this.f17165a) {
                this.f17165a = false;
            } else {
                this.f17166b.append(", ");
            }
            this.f17166b.append(i);
        }
    }

    /* compiled from: QueueFile.java */
    /* renamed from: tencent.p9.e$b */
    /* loaded from: classes.dex */
    public static class C4303b {

        /* renamed from: c */
        public static final C4303b f17167c = new C4303b(0, 0);

        /* renamed from: a */
        public final int f17168a;

        /* renamed from: b */
        public final int f17169b;

        public C4303b(int i, int i2) {
            this.f17168a = i;
            this.f17169b = i2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(C4303b.class.getSimpleName());
            sb.append("[position = ");
            sb.append(this.f17168a);
            sb.append(", length = ");
            return outline.m3656J(sb, this.f17169b, "]");
        }
    }

    /* compiled from: QueueFile.java */
    /* renamed from: tencent.p9.e$d */
    /* loaded from: classes.dex */
    public interface AbstractC4305d {
        /* renamed from: a */
        void mo4917a(InputStream inputStream, int i);
    }

    /* JADX WARN: Finally extract failed */
    public QueueFile(File file) {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(IjkMediaMeta.AV_CH_TOP_FRONT_LEFT);
                randomAccessFile.seek(0L);
                byte[] bArr = new byte[16];
                int[] iArr = {RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT, 0, 0, 0};
                int i = 0;
                for (int i2 = 0; i2 < 4; i2++) {
                    m4920p0(bArr, i, iArr[i2]);
                    i += 4;
                }
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f17159a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(this.f17164f);
        int a0 = m4928a0(this.f17164f, 0);
        this.f17160b = a0;
        if (a0 <= randomAccessFile2.length()) {
            this.f17161c = m4928a0(this.f17164f, 4);
            int a02 = m4928a0(this.f17164f, 8);
            int a03 = m4928a0(this.f17164f, 12);
            this.f17162d = m4929W(a02);
            this.f17163e = m4929W(a03);
            return;
        }
        StringBuilder T = outline.m3646T("File is truncated. Expected length: ");
        T.append(this.f17160b);
        T.append(", Actual length: ");
        T.append(randomAccessFile2.length());
        throw new IOException(T.toString());
    }

    /* renamed from: a0 */
    public static int m4928a0(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    /* renamed from: b */
    public static int m4927b(QueueFile eVar, int i) {
        int i2 = eVar.f17160b;
        return i < i2 ? i : (i + 16) - i2;
    }

    /* renamed from: p0 */
    public static void m4920p0(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    /* renamed from: Q */
    public final void m4932Q(int i) {
        int i2 = i + 4;
        int m0 = this.f17160b - m4923m0();
        if (m0 < i2) {
            int i3 = this.f17160b;
            do {
                m0 += i3;
                i3 <<= 1;
            } while (m0 < i2);
            this.f17159a.setLength(i3);
            this.f17159a.getChannel().force(true);
            C4303b bVar = this.f17163e;
            int n0 = m4922n0(bVar.f17168a + 4 + bVar.f17169b);
            if (n0 < this.f17162d.f17168a) {
                FileChannel channel = this.f17159a.getChannel();
                channel.position(this.f17160b);
                long j = n0 - 4;
                if (channel.transferTo(16L, j, channel) != j) {
                    throw new AssertionError("Copied insufficient number of bytes!");
                }
            }
            int i4 = this.f17163e.f17168a;
            int i5 = this.f17162d.f17168a;
            if (i4 < i5) {
                int i6 = (this.f17160b + i4) - 16;
                m4921o0(i3, this.f17161c, i5, i6);
                this.f17163e = new C4303b(i6, this.f17163e.f17169b);
            } else {
                m4921o0(i3, this.f17161c, i5, i4);
            }
            this.f17160b = i3;
        }
    }

    /* renamed from: S */
    public synchronized void m4931S(AbstractC4305d dVar) {
        int i = this.f17162d.f17168a;
        for (int i2 = 0; i2 < this.f17161c; i2++) {
            C4303b W = m4929W(i);
            dVar.mo4917a(new C4304c(W, null), W.f17169b);
            i = m4922n0(W.f17168a + 4 + W.f17169b);
        }
    }

    /* renamed from: T */
    public synchronized boolean m4930T() {
        return this.f17161c == 0;
    }

    /* renamed from: W */
    public final C4303b m4929W(int i) {
        if (i == 0) {
            return C4303b.f17167c;
        }
        this.f17159a.seek(i);
        return new C4303b(i, this.f17159a.readInt());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f17159a.close();
    }

    /* renamed from: d0 */
    public synchronized void m4926d0() {
        if (m4930T()) {
            throw new NoSuchElementException();
        } else if (this.f17161c == 1) {
            m4918s();
        } else {
            C4303b bVar = this.f17162d;
            int n0 = m4922n0(bVar.f17168a + 4 + bVar.f17169b);
            m4925k0(n0, this.f17164f, 0, 4);
            int a0 = m4928a0(this.f17164f, 0);
            m4921o0(this.f17160b, this.f17161c - 1, n0, this.f17163e.f17168a);
            this.f17161c--;
            this.f17162d = new C4303b(n0, a0);
        }
    }

    /* renamed from: k0 */
    public final void m4925k0(int i, byte[] bArr, int i2, int i3) {
        int i4 = this.f17160b;
        if (i >= i4) {
            i = (i + 16) - i4;
        }
        if (i + i3 <= i4) {
            this.f17159a.seek(i);
            this.f17159a.readFully(bArr, i2, i3);
            return;
        }
        int i5 = i4 - i;
        this.f17159a.seek(i);
        this.f17159a.readFully(bArr, i2, i5);
        this.f17159a.seek(16L);
        this.f17159a.readFully(bArr, i2 + i5, i3 - i5);
    }

    /* renamed from: l0 */
    public final void m4924l0(int i, byte[] bArr, int i2, int i3) {
        int i4 = this.f17160b;
        if (i >= i4) {
            i = (i + 16) - i4;
        }
        if (i + i3 <= i4) {
            this.f17159a.seek(i);
            this.f17159a.write(bArr, i2, i3);
            return;
        }
        int i5 = i4 - i;
        this.f17159a.seek(i);
        this.f17159a.write(bArr, i2, i5);
        this.f17159a.seek(16L);
        this.f17159a.write(bArr, i2 + i5, i3 - i5);
    }

    /* renamed from: m0 */
    public int m4923m0() {
        if (this.f17161c == 0) {
            return 16;
        }
        C4303b bVar = this.f17163e;
        int i = bVar.f17168a;
        int i2 = this.f17162d.f17168a;
        if (i >= i2) {
            return (i - i2) + 4 + bVar.f17169b + 16;
        }
        return (((i + 4) + bVar.f17169b) + this.f17160b) - i2;
    }

    /* renamed from: n0 */
    public final int m4922n0(int i) {
        int i2 = this.f17160b;
        return i < i2 ? i : (i + 16) - i2;
    }

    /* renamed from: o0 */
    public final void m4921o0(int i, int i2, int i3, int i4) {
        byte[] bArr = this.f17164f;
        int[] iArr = {i, i2, i3, i4};
        int i5 = 0;
        for (int i6 = 0; i6 < 4; i6++) {
            m4920p0(bArr, i5, iArr[i6]);
            i5 += 4;
        }
        this.f17159a.seek(0L);
        this.f17159a.write(this.f17164f);
    }

    /* renamed from: q */
    public void m4919q(byte[] bArr) {
        int i;
        int length = bArr.length;
        synchronized (this) {
            if ((0 | length) >= 0) {
                if (length <= bArr.length - 0) {
                    m4932Q(length);
                    boolean T = m4930T();
                    if (T) {
                        i = 16;
                    } else {
                        C4303b bVar = this.f17163e;
                        i = m4922n0(bVar.f17168a + 4 + bVar.f17169b);
                    }
                    C4303b bVar2 = new C4303b(i, length);
                    m4920p0(this.f17164f, 0, length);
                    m4924l0(bVar2.f17168a, this.f17164f, 0, 4);
                    m4924l0(bVar2.f17168a + 4, bArr, 0, length);
                    m4921o0(this.f17160b, this.f17161c + 1, T ? bVar2.f17168a : this.f17162d.f17168a, bVar2.f17168a);
                    this.f17163e = bVar2;
                    this.f17161c++;
                    if (T) {
                        this.f17162d = bVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    /* renamed from: s */
    public synchronized void m4918s() {
        m4921o0(RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT, 0, 0, 0);
        this.f17161c = 0;
        C4303b bVar = C4303b.f17167c;
        this.f17162d = bVar;
        this.f17163e = bVar;
        if (this.f17160b > 4096) {
            this.f17159a.setLength((long) RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT);
            this.f17159a.getChannel().force(true);
        }
        this.f17160b = RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(QueueFile.class.getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f17160b);
        sb.append(", size=");
        sb.append(this.f17161c);
        sb.append(", first=");
        sb.append(this.f17162d);
        sb.append(", last=");
        sb.append(this.f17163e);
        sb.append(", element lengths=[");
        try {
            m4931S(new C4302a(this, sb));
        } catch (IOException e) {
            f17158g.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    /* compiled from: QueueFile.java */
    /* renamed from: tencent.p9.e$c */
    /* loaded from: classes.dex */
    public final class C4304c extends InputStream {

        /* renamed from: a */
        public int f17170a;

        /* renamed from: b */
        public int f17171b;

        public C4304c(C4303b bVar, C4302a aVar) {
            int i = bVar.f17168a + 4;
            int i2 = QueueFile.this.f17160b;
            this.f17170a = i >= i2 ? (i + 16) - i2 : i;
            this.f17171b = bVar.f17169b;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            Objects.requireNonNull(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.f17171b;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            QueueFile.this.m4925k0(this.f17170a, bArr, i, i2);
            this.f17170a = QueueFile.m4927b(QueueFile.this, this.f17170a + i2);
            this.f17171b -= i2;
            return i2;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f17171b == 0) {
                return -1;
            }
            QueueFile.this.f17159a.seek(this.f17170a);
            int read = QueueFile.this.f17159a.read();
            this.f17170a = QueueFile.m4927b(QueueFile.this, this.f17170a + 1);
            this.f17171b--;
            return read;
        }
    }
}
