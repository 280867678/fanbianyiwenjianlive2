package p451h;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import p426f.p429c0.C7448d;
import p426f.p439w.C7559b;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7602k;
import p426f.p440x.p442c.C7603l;
import p451h.C7924y;
import p451h.p452k0.C7687b;
import p466i.AbstractC7954h;
import p466i.C7949f;
import p466i.C7955i;

/* renamed from: h.f0 */
/* loaded from: classes2.dex */
public abstract class AbstractC7666f0 implements Closeable {
    public static final C7668b Companion = new C7668b(null);
    private Reader reader;

    /* renamed from: h.f0$a */
    /* loaded from: classes2.dex */
    public static final class C7667a extends Reader {

        /* renamed from: a */
        private boolean f30166a;

        /* renamed from: b */
        private Reader f30167b;

        /* renamed from: c */
        private final AbstractC7954h f30168c;

        /* renamed from: d */
        private final Charset f30169d;

        public C7667a(AbstractC7954h abstractC7954h, Charset charset) {
            C7603l.m1980e(abstractC7954h, "source");
            C7603l.m1980e(charset, "charset");
            this.f30168c = abstractC7954h;
            this.f30169d = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f30166a = true;
            Reader reader = this.f30167b;
            if (reader != null) {
                reader.close();
            } else {
                this.f30168c.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            C7603l.m1980e(cArr, "cbuf");
            if (!this.f30166a) {
                Reader reader = this.f30167b;
                if (reader == null) {
                    reader = new InputStreamReader(this.f30168c.mo560B(), C7687b.m1636F(this.f30168c, this.f30169d));
                    this.f30167b = reader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    /* renamed from: h.f0$b */
    /* loaded from: classes2.dex */
    public static final class C7668b {

        /* renamed from: h.f0$b$a */
        /* loaded from: classes2.dex */
        public static final class C7669a extends AbstractC7666f0 {

            /* renamed from: a */
            final /* synthetic */ AbstractC7954h f30170a;

            /* renamed from: b */
            final /* synthetic */ C7924y f30171b;

            /* renamed from: c */
            final /* synthetic */ long f30172c;

            C7669a(AbstractC7954h abstractC7954h, C7924y c7924y, long j) {
                this.f30170a = abstractC7954h;
                this.f30171b = c7924y;
                this.f30172c = j;
            }

            @Override // p451h.AbstractC7666f0
            public long contentLength() {
                return this.f30172c;
            }

            @Override // p451h.AbstractC7666f0
            public C7924y contentType() {
                return this.f30171b;
            }

            @Override // p451h.AbstractC7666f0
            public AbstractC7954h source() {
                return this.f30170a;
            }
        }

        private C7668b() {
        }

        public /* synthetic */ C7668b(C7598g c7598g) {
            this();
        }

        /* renamed from: i */
        public static /* synthetic */ AbstractC7666f0 m1684i(C7668b c7668b, byte[] bArr, C7924y c7924y, int i, Object obj) {
            if ((i & 1) != 0) {
                c7924y = null;
            }
            return c7668b.m1685h(bArr, c7924y);
        }

        /* renamed from: a */
        public final AbstractC7666f0 m1692a(String str, C7924y c7924y) {
            C7603l.m1980e(str, "$this$toResponseBody");
            Charset charset = C7448d.f29862a;
            if (c7924y != null) {
                Charset m756d = C7924y.m756d(c7924y, null, 1, null);
                if (m756d == null) {
                    C7924y.C7925a c7925a = C7924y.f31064c;
                    c7924y = c7925a.m750b(c7924y + "; charset=utf-8");
                } else {
                    charset = m756d;
                }
            }
            C7949f m652r0 = new C7949f().m652r0(str, charset);
            return m1687f(m652r0, c7924y, m652r0.m666d0());
        }

        /* renamed from: b */
        public final AbstractC7666f0 m1691b(C7924y c7924y, long j, AbstractC7954h abstractC7954h) {
            C7603l.m1980e(abstractC7954h, "content");
            return m1687f(abstractC7954h, c7924y, j);
        }

        /* renamed from: c */
        public final AbstractC7666f0 m1690c(C7924y c7924y, String str) {
            C7603l.m1980e(str, "content");
            return m1692a(str, c7924y);
        }

        /* renamed from: d */
        public final AbstractC7666f0 m1689d(C7924y c7924y, C7955i c7955i) {
            C7603l.m1980e(c7955i, "content");
            return m1686g(c7955i, c7924y);
        }

        /* renamed from: e */
        public final AbstractC7666f0 m1688e(C7924y c7924y, byte[] bArr) {
            C7603l.m1980e(bArr, "content");
            return m1685h(bArr, c7924y);
        }

        /* renamed from: f */
        public final AbstractC7666f0 m1687f(AbstractC7954h abstractC7954h, C7924y c7924y, long j) {
            C7603l.m1980e(abstractC7954h, "$this$asResponseBody");
            return new C7669a(abstractC7954h, c7924y, j);
        }

        /* renamed from: g */
        public final AbstractC7666f0 m1686g(C7955i c7955i, C7924y c7924y) {
            C7603l.m1980e(c7955i, "$this$toResponseBody");
            return m1687f(new C7949f().mo563w(c7955i), c7924y, c7955i.m635s());
        }

        /* renamed from: h */
        public final AbstractC7666f0 m1685h(byte[] bArr, C7924y c7924y) {
            C7603l.m1980e(bArr, "$this$toResponseBody");
            return m1687f(new C7949f().write(bArr), c7924y, bArr.length);
        }
    }

    private final Charset charset() {
        Charset m757c;
        C7924y contentType = contentType();
        return (contentType == null || (m757c = contentType.m757c(C7448d.f29862a)) == null) ? C7448d.f29862a : m757c;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
    private final <T> T consumeSource(AbstractC7578l<? super AbstractC7954h, ? extends T> abstractC7578l, AbstractC7578l<? super T, Integer> abstractC7578l2) {
        long contentLength = contentLength();
        if (contentLength > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        AbstractC7954h source = source();
        try {
            T mo368a = abstractC7578l.mo368a(source);
            C7602k.m1985b(1);
            C7559b.m2004a(source, null);
            C7602k.m1986a(1);
            int intValue = abstractC7578l2.mo368a(mo368a).intValue();
            if (contentLength == -1 || contentLength == intValue) {
                return mo368a;
            }
            throw new IOException("Content-Length (" + contentLength + ") and stream length (" + intValue + ") disagree");
        } finally {
        }
    }

    public static final AbstractC7666f0 create(C7924y c7924y, long j, AbstractC7954h abstractC7954h) {
        return Companion.m1691b(c7924y, j, abstractC7954h);
    }

    public static final AbstractC7666f0 create(C7924y c7924y, C7955i c7955i) {
        return Companion.m1689d(c7924y, c7955i);
    }

    public static final AbstractC7666f0 create(C7924y c7924y, String str) {
        return Companion.m1690c(c7924y, str);
    }

    public static final AbstractC7666f0 create(C7924y c7924y, byte[] bArr) {
        return Companion.m1688e(c7924y, bArr);
    }

    public static final AbstractC7666f0 create(AbstractC7954h abstractC7954h, C7924y c7924y, long j) {
        return Companion.m1687f(abstractC7954h, c7924y, j);
    }

    public static final AbstractC7666f0 create(C7955i c7955i, C7924y c7924y) {
        return Companion.m1686g(c7955i, c7924y);
    }

    public static final AbstractC7666f0 create(String str, C7924y c7924y) {
        return Companion.m1692a(str, c7924y);
    }

    public static final AbstractC7666f0 create(byte[] bArr, C7924y c7924y) {
        return Companion.m1685h(bArr, c7924y);
    }

    public final InputStream byteStream() {
        return source().mo560B();
    }

    public final C7955i byteString() {
        long contentLength = contentLength();
        if (contentLength > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        AbstractC7954h source = source();
        try {
            C7955i mo544t = source.mo544t();
            C7559b.m2004a(source, null);
            int m635s = mo544t.m635s();
            if (contentLength == -1 || contentLength == m635s) {
                return mo544t;
            }
            throw new IOException("Content-Length (" + contentLength + ") and stream length (" + m635s + ") disagree");
        } finally {
        }
    }

    public final byte[] bytes() {
        long contentLength = contentLength();
        if (contentLength > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        AbstractC7954h source = source();
        try {
            byte[] mo551h = source.mo551h();
            C7559b.m2004a(source, null);
            int length = mo551h.length;
            if (contentLength == -1 || contentLength == length) {
                return mo551h;
            }
            throw new IOException("Content-Length (" + contentLength + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        C7667a c7667a = new C7667a(source(), charset());
        this.reader = c7667a;
        return c7667a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C7687b.m1608j(source());
    }

    public abstract long contentLength();

    public abstract C7924y contentType();

    public abstract AbstractC7954h source();

    public final String string() {
        AbstractC7954h source = source();
        try {
            th = null;
            return source.mo545p(C7687b.m1636F(source, charset()));
        } finally {
        }
    }
}
