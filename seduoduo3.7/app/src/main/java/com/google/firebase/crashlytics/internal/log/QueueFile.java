package com.google.firebase.crashlytics.internal.log;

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

/* loaded from: classes2.dex */
public class QueueFile implements Closeable {

    /* renamed from: a */
    public static final Logger f27064a = Logger.getLogger(QueueFile.class.getName());

    /* renamed from: b */
    public final RandomAccessFile f27065b;

    /* renamed from: c */
    public int f27066c;

    /* renamed from: d */
    public int f27067d;

    /* renamed from: e */
    public Element f27068e;

    /* renamed from: f */
    public Element f27069f;

    /* renamed from: g */
    public final byte[] f27070g = new byte[16];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class Element {

        /* renamed from: a */
        public static final Element f27073a = new Element(0, 0);

        /* renamed from: b */
        public final int f27074b;

        /* renamed from: c */
        public final int f27075c;

        public Element(int i, int i2) {
            this.f27074b = i;
            this.f27075c = i2;
        }

        public String toString() {
            return Element.class.getSimpleName() + "[position = " + this.f27074b + ", length = " + this.f27075c + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class ElementInputStream extends InputStream {

        /* renamed from: a */
        public int f27076a;

        /* renamed from: b */
        public int f27077b;

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            QueueFile.m16193b(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.f27077b;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            QueueFile.this.m16207a(this.f27076a, bArr, i, i2);
            this.f27076a = QueueFile.this.m16185g(this.f27076a + i2);
            this.f27077b -= i2;
            return i2;
        }

        public ElementInputStream(Element element) {
            this.f27076a = QueueFile.this.m16185g(element.f27074b + 4);
            this.f27077b = element.f27075c;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f27077b == 0) {
                return -1;
            }
            QueueFile.this.f27065b.seek(this.f27076a);
            int read = QueueFile.this.f27065b.read();
            this.f27076a = QueueFile.this.m16185g(this.f27076a + 1);
            this.f27077b--;
            return read;
        }
    }

    /* loaded from: classes2.dex */
    public interface ElementReader {
        /* renamed from: a */
        void mo16176a(InputStream inputStream, int i) throws IOException;
    }

    public QueueFile(File file) throws IOException {
        if (!file.exists()) {
            m16202a(file);
        }
        this.f27065b = m16194b(file);
        m16191c();
    }

    /* renamed from: b */
    public static void m16192b(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    /* renamed from: c */
    public final void m16191c() throws IOException {
        this.f27065b.seek(0L);
        this.f27065b.readFully(this.f27070g);
        this.f27066c = m16199a(this.f27070g, 0);
        if (this.f27066c <= this.f27065b.length()) {
            this.f27067d = m16199a(this.f27070g, 4);
            int a = m16199a(this.f27070g, 8);
            int a2 = m16199a(this.f27070g, 12);
            this.f27068e = m16188e(a);
            this.f27069f = m16188e(a2);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f27066c + ", Actual length: " + this.f27065b.length());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f27065b.close();
    }

    /* renamed from: d */
    public final int m16190d() {
        return this.f27066c - m16187f();
    }

    /* renamed from: e */
    public final Element m16188e(int i) throws IOException {
        if (i == 0) {
            return Element.f27073a;
        }
        this.f27065b.seek(i);
        return new Element(i, this.f27065b.readInt());
    }

    /* renamed from: f */
    public int m16187f() {
        if (this.f27067d == 0) {
            return 16;
        }
        Element element = this.f27069f;
        int i = element.f27074b;
        int i2 = this.f27068e.f27074b;
        if (i >= i2) {
            return (i - i2) + 4 + element.f27075c + 16;
        }
        return (((i + 4) + element.f27075c) + this.f27066c) - i2;
    }

    /* renamed from: g */
    public final int m16185g(int i) {
        int i2 = this.f27066c;
        return i < i2 ? i : (i + 16) - i2;
    }

    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(QueueFile.class.getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f27066c);
        sb.append(", size=");
        sb.append(this.f27067d);
        sb.append(", first=");
        sb.append(this.f27068e);
        sb.append(", last=");
        sb.append(this.f27069f);
        sb.append(", element lengths=[");
        try {
            m16206a(new ElementReader() { // from class: com.google.firebase.crashlytics.internal.log.QueueFile.1

                /* renamed from: a */
                public boolean f27071a = true;

                @Override // com.google.firebase.crashlytics.internal.log.QueueFile.ElementReader
                /* renamed from: a */
                public void mo16176a(InputStream inputStream, int i) throws IOException {
                    if (this.f27071a) {
                        this.f27071a = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(i);
                }
            });
        } catch (IOException e) {
            f27064a.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    /* renamed from: e */
    public synchronized void m16189e() throws IOException {
        if (m16196b()) {
            throw new NoSuchElementException();
        } else if (this.f27067d == 1) {
            m16210a();
        } else {
            int g = m16185g(this.f27068e.f27074b + 4 + this.f27068e.f27075c);
            m16207a(g, this.f27070g, 0, 4);
            int a = m16199a(this.f27070g, 0);
            m16208a(this.f27066c, this.f27067d - 1, g, this.f27069f.f27074b);
            this.f27067d--;
            this.f27068e = new Element(g, a);
        }
    }

    /* renamed from: a */
    public static void m16197a(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            m16192b(bArr, i, i2);
            i += 4;
        }
    }

    /* renamed from: b */
    public static RandomAccessFile m16194b(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    /* renamed from: f */
    public final void m16186f(int i) throws IOException {
        this.f27065b.setLength(i);
        this.f27065b.getChannel().force(true);
    }

    /* renamed from: b */
    public final void m16195b(int i, byte[] bArr, int i2, int i3) throws IOException {
        int g = m16185g(i);
        int i4 = g + i3;
        int i5 = this.f27066c;
        if (i4 <= i5) {
            this.f27065b.seek(g);
            this.f27065b.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - g;
        this.f27065b.seek(g);
        this.f27065b.write(bArr, i2, i6);
        this.f27065b.seek(16L);
        this.f27065b.write(bArr, i2 + i6, i3 - i6);
    }

    /* renamed from: a */
    public static int m16199a(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    /* renamed from: a */
    public final void m16208a(int i, int i2, int i3, int i4) throws IOException {
        m16197a(this.f27070g, i, i2, i3, i4);
        this.f27065b.seek(0L);
        this.f27065b.write(this.f27070g);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static void m16202a(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile b = m16194b(file2);
        try {
            b.setLength(4096L);
            b.seek(0L);
            byte[] bArr = new byte[16];
            m16197a(bArr, 4096, 0, 0, 0);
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
    public synchronized boolean m16196b() {
        return this.f27067d == 0;
    }

    /* renamed from: b */
    public static <T> T m16193b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: a */
    public final void m16207a(int i, byte[] bArr, int i2, int i3) throws IOException {
        int g = m16185g(i);
        int i4 = g + i3;
        int i5 = this.f27066c;
        if (i4 <= i5) {
            this.f27065b.seek(g);
            this.f27065b.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - g;
        this.f27065b.seek(g);
        this.f27065b.readFully(bArr, i2, i6);
        this.f27065b.seek(16L);
        this.f27065b.readFully(bArr, i2 + i6, i3 - i6);
    }

    /* renamed from: a */
    public void m16200a(byte[] bArr) throws IOException {
        m16198a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public synchronized void m16198a(byte[] bArr, int i, int i2) throws IOException {
        m16193b(bArr, "buffer");
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        m16209a(i2);
        boolean b = m16196b();
        Element element = new Element(b ? 16 : m16185g(this.f27069f.f27074b + 4 + this.f27069f.f27075c), i2);
        m16192b(this.f27070g, 0, i2);
        m16195b(element.f27074b, this.f27070g, 0, 4);
        m16195b(element.f27074b + 4, bArr, i, i2);
        m16208a(this.f27066c, this.f27067d + 1, b ? element.f27074b : this.f27068e.f27074b, element.f27074b);
        this.f27069f = element;
        this.f27067d++;
        if (b) {
            this.f27068e = this.f27069f;
        }
    }

    /* renamed from: a */
    public final void m16209a(int i) throws IOException {
        int i2 = i + 4;
        int d = m16190d();
        if (d < i2) {
            int i3 = this.f27066c;
            do {
                d += i3;
                i3 <<= 1;
            } while (d < i2);
            m16186f(i3);
            Element element = this.f27069f;
            int g = m16185g(element.f27074b + 4 + element.f27075c);
            if (g < this.f27068e.f27074b) {
                FileChannel channel = this.f27065b.getChannel();
                channel.position(this.f27066c);
                long j = g - 4;
                if (channel.transferTo(16L, j, channel) != j) {
                    throw new AssertionError("Copied insufficient number of bytes!");
                }
            }
            int i4 = this.f27069f.f27074b;
            int i5 = this.f27068e.f27074b;
            if (i4 < i5) {
                int i6 = (this.f27066c + i4) - 16;
                m16208a(i3, this.f27067d, i5, i6);
                this.f27069f = new Element(i6, this.f27069f.f27075c);
            } else {
                m16208a(i3, this.f27067d, i5, i4);
            }
            this.f27066c = i3;
        }
    }

    /* renamed from: a */
    public synchronized void m16206a(ElementReader elementReader) throws IOException {
        int i = this.f27068e.f27074b;
        for (int i2 = 0; i2 < this.f27067d; i2++) {
            Element e = m16188e(i);
            elementReader.mo16176a(new ElementInputStream(e), e.f27075c);
            i = m16185g(e.f27074b + 4 + e.f27075c);
        }
    }

    /* renamed from: a */
    public synchronized void m16210a() throws IOException {
        m16208a(4096, 0, 0, 0);
        this.f27067d = 0;
        this.f27068e = Element.f27073a;
        this.f27069f = Element.f27073a;
        if (this.f27066c > 4096) {
            m16186f(4096);
        }
        this.f27066c = 4096;
    }
}
