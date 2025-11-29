package p446h;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import p421f.p424c0.C7106d;
import p421f.p434w.C7217b;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7260k;
import p421f.p435x.p437c.C7261l;
import p446h.C7560y;
import p446h.p447i0.C7340b;
import p460i.AbstractC7588h;
import p460i.C7584f;
import p460i.C7589i;

/* renamed from: h.f0 */
/* loaded from: classes2.dex */
public abstract class AbstractC7323f0 implements Closeable {
    public static final C7325b Companion = new C7325b(null);
    private Reader reader;

    /* renamed from: h.f0$a */
    /* loaded from: classes2.dex */
    public static final class C7324a extends Reader {

        /* renamed from: a */
        private boolean f29407a;

        /* renamed from: b */
        private Reader f29408b;

        /* renamed from: c */
        private final AbstractC7588h f29409c;

        /* renamed from: d */
        private final Charset f29410d;

        public C7324a(AbstractC7588h abstractC7588h, Charset charset) {
            C7261l.m1863e(abstractC7588h, "source");
            C7261l.m1863e(charset, "charset");
            this.f29409c = abstractC7588h;
            this.f29410d = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f29407a = true;
            Reader reader = this.f29408b;
            if (reader != null) {
                reader.close();
            } else {
                this.f29409c.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            C7261l.m1863e(cArr, "cbuf");
            if (!this.f29407a) {
                Reader reader = this.f29408b;
                if (reader == null) {
                    reader = new InputStreamReader(this.f29409c.mo509z(), C7340b.m1532F(this.f29409c, this.f29410d));
                    this.f29408b = reader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    /* renamed from: h.f0$b */
    /* loaded from: classes2.dex */
    public static final class C7325b {

        /* renamed from: h.f0$b$a */
        /* loaded from: classes2.dex */
        public static final class C7326a extends AbstractC7323f0 {

            /* renamed from: a */
            final /* synthetic */ AbstractC7588h f29411a;

            /* renamed from: b */
            final /* synthetic */ C7560y f29412b;

            /* renamed from: c */
            final /* synthetic */ long f29413c;

            C7326a(AbstractC7588h abstractC7588h, C7560y c7560y, long j) {
                this.f29411a = abstractC7588h;
                this.f29412b = c7560y;
                this.f29413c = j;
            }

            @Override // p446h.AbstractC7323f0
            public long contentLength() {
                return this.f29413c;
            }

            @Override // p446h.AbstractC7323f0
            public C7560y contentType() {
                return this.f29412b;
            }

            @Override // p446h.AbstractC7323f0
            public AbstractC7588h source() {
                return this.f29411a;
            }
        }

        private C7325b() {
        }

        public /* synthetic */ C7325b(C7256g c7256g) {
            this();
        }

        /* renamed from: i */
        public static /* synthetic */ AbstractC7323f0 m1573i(C7325b c7325b, byte[] bArr, C7560y c7560y, int i, Object obj) {
            if ((i & 1) != 0) {
                c7560y = null;
            }
            return c7325b.m1574h(bArr, c7560y);
        }

        /* renamed from: a */
        public final AbstractC7323f0 m1581a(String str, C7560y c7560y) {
            C7261l.m1863e(str, "$this$toResponseBody");
            Charset charset = C7106d.f29104a;
            if (c7560y != null) {
                Charset m708d = C7560y.m708d(c7560y, null, 1, null);
                if (m708d == null) {
                    C7560y.C7561a c7561a = C7560y.f30202c;
                    c7560y = c7561a.m702b(c7560y + "; charset=utf-8");
                } else {
                    charset = m708d;
                }
            }
            C7584f m611k0 = new C7584f().m611k0(str, charset);
            return m1576f(m611k0, c7560y, m611k0.m626X());
        }

        /* renamed from: b */
        public final AbstractC7323f0 m1580b(C7560y c7560y, long j, AbstractC7588h abstractC7588h) {
            C7261l.m1863e(abstractC7588h, "content");
            return m1576f(abstractC7588h, c7560y, j);
        }

        /* renamed from: c */
        public final AbstractC7323f0 m1579c(C7560y c7560y, String str) {
            C7261l.m1863e(str, "content");
            return m1581a(str, c7560y);
        }

        /* renamed from: d */
        public final AbstractC7323f0 m1578d(C7560y c7560y, C7589i c7589i) {
            C7261l.m1863e(c7589i, "content");
            return m1575g(c7589i, c7560y);
        }

        /* renamed from: e */
        public final AbstractC7323f0 m1577e(C7560y c7560y, byte[] bArr) {
            C7261l.m1863e(bArr, "content");
            return m1574h(bArr, c7560y);
        }

        /* renamed from: f */
        public final AbstractC7323f0 m1576f(AbstractC7588h abstractC7588h, C7560y c7560y, long j) {
            C7261l.m1863e(abstractC7588h, "$this$asResponseBody");
            return new C7326a(abstractC7588h, c7560y, j);
        }

        /* renamed from: g */
        public final AbstractC7323f0 m1575g(C7589i c7589i, C7560y c7560y) {
            C7261l.m1863e(c7589i, "$this$toResponseBody");
            return m1576f(new C7584f().mo531u(c7589i), c7560y, c7589i.m597s());
        }

        /* renamed from: h */
        public final AbstractC7323f0 m1574h(byte[] bArr, C7560y c7560y) {
            C7261l.m1863e(bArr, "$this$toResponseBody");
            return m1576f(new C7584f().write(bArr), c7560y, bArr.length);
        }
    }

    private final Charset charset() {
        Charset m709c;
        C7560y contentType = contentType();
        return (contentType == null || (m709c = contentType.m709c(C7106d.f29104a)) == null) ? C7106d.f29104a : m709c;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
    private final <T> T consumeSource(AbstractC7236l<? super AbstractC7588h, ? extends T> abstractC7236l, AbstractC7236l<? super T, Integer> abstractC7236l2) {
        long contentLength = contentLength();
        if (contentLength > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        AbstractC7588h source = source();
        try {
            T mo336a = abstractC7236l.mo336a(source);
            C7260k.m1868b(1);
            C7217b.m1887a(source, null);
            C7260k.m1869a(1);
            int intValue = abstractC7236l2.mo336a(mo336a).intValue();
            if (contentLength == -1 || contentLength == intValue) {
                return mo336a;
            }
            throw new IOException("Content-Length (" + contentLength + ") and stream length (" + intValue + ") disagree");
        } finally {
        }
    }

    public static final AbstractC7323f0 create(C7560y c7560y, long j, AbstractC7588h abstractC7588h) {
        return Companion.m1580b(c7560y, j, abstractC7588h);
    }

    public static final AbstractC7323f0 create(C7560y c7560y, C7589i c7589i) {
        return Companion.m1578d(c7560y, c7589i);
    }

    public static final AbstractC7323f0 create(C7560y c7560y, String str) {
        return Companion.m1579c(c7560y, str);
    }

    public static final AbstractC7323f0 create(C7560y c7560y, byte[] bArr) {
        return Companion.m1577e(c7560y, bArr);
    }

    public static final AbstractC7323f0 create(AbstractC7588h abstractC7588h, C7560y c7560y, long j) {
        return Companion.m1576f(abstractC7588h, c7560y, j);
    }

    public static final AbstractC7323f0 create(C7589i c7589i, C7560y c7560y) {
        return Companion.m1575g(c7589i, c7560y);
    }

    public static final AbstractC7323f0 create(String str, C7560y c7560y) {
        return Companion.m1581a(str, c7560y);
    }

    public static final AbstractC7323f0 create(byte[] bArr, C7560y c7560y) {
        return Companion.m1574h(bArr, c7560y);
    }

    public final InputStream byteStream() {
        return source().mo509z();
    }

    public final C7589i byteString() {
        long contentLength = contentLength();
        if (contentLength > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        AbstractC7588h source = source();
        try {
            C7589i mo515r = source.mo515r();
            C7217b.m1887a(source, null);
            int m597s = mo515r.m597s();
            if (contentLength == -1 || contentLength == m597s) {
                return mo515r;
            }
            throw new IOException("Content-Length (" + contentLength + ") and stream length (" + m597s + ") disagree");
        } finally {
        }
    }

    public final byte[] bytes() {
        long contentLength = contentLength();
        if (contentLength > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        AbstractC7588h source = source();
        try {
            byte[] mo521g = source.mo521g();
            C7217b.m1887a(source, null);
            int length = mo521g.length;
            if (contentLength == -1 || contentLength == length) {
                return mo521g;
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
        C7324a c7324a = new C7324a(source(), charset());
        this.reader = c7324a;
        return c7324a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C7340b.m1506j(source());
    }

    public abstract long contentLength();

    public abstract C7560y contentType();

    public abstract AbstractC7588h source();

    public final String string() {
        AbstractC7588h source = source();
        try {
            th = null;
            return source.mo516n(C7340b.m1532F(source, charset()));
        } finally {
        }
    }
}
