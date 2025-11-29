package p448h;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import p423f.p426c0.C7079d;
import p423f.p436w.C7190b;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7233k;
import p423f.p437x.p439c.C7234l;
import p448h.C7533y;
import p448h.p449i0.C7313b;
import p462i.AbstractC7561h;
import p462i.C7557f;
import p462i.C7562i;

/* renamed from: h.f0 */
/* loaded from: classes2.dex */
public abstract class AbstractC7296f0 implements Closeable {
    public static final C7298b Companion = new C7298b(null);
    private Reader reader;

    /* renamed from: h.f0$a */
    /* loaded from: classes2.dex */
    public static final class C7297a extends Reader {

        /* renamed from: a */
        private boolean f26558a;

        /* renamed from: b */
        private Reader f26559b;

        /* renamed from: c */
        private final AbstractC7561h f26560c;

        /* renamed from: d */
        private final Charset f26561d;

        public C7297a(AbstractC7561h abstractC7561h, Charset charset) {
            C7234l.m30617e(abstractC7561h, "source");
            C7234l.m30617e(charset, "charset");
            this.f26560c = abstractC7561h;
            this.f26561d = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f26558a = true;
            Reader reader = this.f26559b;
            if (reader != null) {
                reader.close();
            } else {
                this.f26560c.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            C7234l.m30617e(cArr, "cbuf");
            if (!this.f26558a) {
                Reader reader = this.f26559b;
                if (reader == null) {
                    reader = new InputStreamReader(this.f26560c.mo26041z(), C7313b.m30982F(this.f26560c, this.f26561d));
                    this.f26559b = reader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    /* renamed from: h.f0$b */
    /* loaded from: classes2.dex */
    public static final class C7298b {

        /* renamed from: h.f0$b$a */
        /* loaded from: classes2.dex */
        public static final class C7299a extends AbstractC7296f0 {

            /* renamed from: a */
            final /* synthetic */ AbstractC7561h f26562a;

            /* renamed from: b */
            final /* synthetic */ C7533y f26563b;

            /* renamed from: c */
            final /* synthetic */ long f26564c;

            C7299a(AbstractC7561h abstractC7561h, C7533y c7533y, long j) {
                this.f26562a = abstractC7561h;
                this.f26563b = c7533y;
                this.f26564c = j;
            }

            @Override // p448h.AbstractC7296f0
            public long contentLength() {
                return this.f26564c;
            }

            @Override // p448h.AbstractC7296f0
            public C7533y contentType() {
                return this.f26563b;
            }

            @Override // p448h.AbstractC7296f0
            public AbstractC7561h source() {
                return this.f26562a;
            }
        }

        private C7298b() {
        }

        public /* synthetic */ C7298b(C7229g c7229g) {
            this();
        }

        /* renamed from: i */
        public static /* synthetic */ AbstractC7296f0 m30932i(C7298b c7298b, byte[] bArr, C7533y c7533y, int i, Object obj) {
            if ((i & 1) != 0) {
                c7533y = null;
            }
            return c7298b.mo25291h(bArr, c7533y);
        }

        /* renamed from: a */
        public final AbstractC7296f0 mo25284a(String str, C7533y c7533y) {
            C7234l.m30617e(str, "$this$toResponseBody");
            Charset charset = C7079d.f26255a;
            if (c7533y != null) {
                Charset m31964d = C7533y.m31964d(c7533y, null, 1, null);
                if (m31964d == null) {
                    C7533y.C7534a c7534a = C7533y.f27353c;
                    c7533y = c7534a.mo25939b(c7533y + "; charset=utf-8");
                } else {
                    charset = m31964d;
                }
            }
            C7557f mo26013k0 = new C7557f().mo26013k0(str, charset);
            return mo25289f(mo26013k0, c7533y, mo26013k0.mo25987X());
        }

        /* renamed from: b */
        public final AbstractC7296f0 mo25285b(C7533y c7533y, long j, AbstractC7561h abstractC7561h) {
            C7234l.m30617e(abstractC7561h, "content");
            return mo25289f(abstractC7561h, c7533y, j);
        }

        /* renamed from: c */
        public final AbstractC7296f0 mo25286c(C7533y c7533y, String str) {
            C7234l.m30617e(str, "content");
            return mo25284a(str, c7533y);
        }

        /* renamed from: d */
        public final AbstractC7296f0 mo25287d(C7533y c7533y, C7562i c7562i) {
            C7234l.m30617e(c7562i, "content");
            return mo25290g(c7562i, c7533y);
        }

        /* renamed from: e */
        public final AbstractC7296f0 mo25288e(C7533y c7533y, byte[] bArr) {
            C7234l.m30617e(bArr, "content");
            return mo25291h(bArr, c7533y);
        }

        /* renamed from: f */
        public final AbstractC7296f0 mo25289f(AbstractC7561h abstractC7561h, C7533y c7533y, long j) {
            C7234l.m30617e(abstractC7561h, "$this$asResponseBody");
            return new C7299a(abstractC7561h, c7533y, j);
        }

        /* renamed from: g */
        public final AbstractC7296f0 mo25290g(C7562i c7562i, C7533y c7533y) {
            C7234l.m30617e(c7562i, "$this$toResponseBody");
            return mo25289f(new C7557f().mo26030u(c7562i), c7533y, c7562i.mo26073s());
        }

        /* renamed from: h */
        public final AbstractC7296f0 mo25291h(byte[] bArr, C7533y c7533y) {
            C7234l.m30617e(bArr, "$this$toResponseBody");
            return mo25289f(new C7557f().write(bArr), c7533y, bArr.length);
        }
    }

    private final Charset charset() {
        Charset mo25932c;
        C7533y contentType = contentType();
        return (contentType == null || (mo25932c = contentType.mo25932c(C7079d.f26255a)) == null) ? C7079d.f26255a : mo25932c;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
    private final <T> T consumeSource(AbstractC7209l<? super AbstractC7561h, ? extends T> abstractC7209l, AbstractC7209l<? super T, Integer> abstractC7209l2) {
        long contentLength = contentLength();
        if (contentLength > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        AbstractC7561h source = source();
        try {
            T mo21298a = abstractC7209l.mo21298a(source);
            C7233k.m30612b(1);
            C7190b.m30588a(source, null);
            C7233k.m30611a(1);
            int intValue = abstractC7209l2.mo21298a(mo21298a).intValue();
            if (contentLength == -1 || contentLength == intValue) {
                return mo21298a;
            }
            throw new IOException("Content-Length (" + contentLength + ") and stream length (" + intValue + ") disagree");
        } finally {
        }
    }

    public static final AbstractC7296f0 create(C7533y c7533y, long j, AbstractC7561h abstractC7561h) {
        return Companion.mo25285b(c7533y, j, abstractC7561h);
    }

    public static final AbstractC7296f0 create(C7533y c7533y, C7562i c7562i) {
        return Companion.mo25287d(c7533y, c7562i);
    }

    public static final AbstractC7296f0 create(C7533y c7533y, String str) {
        return Companion.mo25286c(c7533y, str);
    }

    public static final AbstractC7296f0 create(C7533y c7533y, byte[] bArr) {
        return Companion.mo25288e(c7533y, bArr);
    }

    public static final AbstractC7296f0 create(AbstractC7561h abstractC7561h, C7533y c7533y, long j) {
        return Companion.mo25289f(abstractC7561h, c7533y, j);
    }

    public static final AbstractC7296f0 create(C7562i c7562i, C7533y c7533y) {
        return Companion.mo25290g(c7562i, c7533y);
    }

    public static final AbstractC7296f0 create(String str, C7533y c7533y) {
        return Companion.mo25284a(str, c7533y);
    }

    public static final AbstractC7296f0 create(byte[] bArr, C7533y c7533y) {
        return Companion.mo25291h(bArr, c7533y);
    }

    public final InputStream byteStream() {
        return source().mo26041z();
    }

    public final C7562i byteString() {
        long contentLength = contentLength();
        if (contentLength > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        AbstractC7561h source = source();
        try {
            C7562i mo26021r = source.mo26021r();
            C7190b.m30588a(source, null);
            int mo26073s = mo26021r.mo26073s();
            if (contentLength == -1 || contentLength == mo26073s) {
                return mo26021r;
            }
            throw new IOException("Content-Length (" + contentLength + ") and stream length (" + mo26073s + ") disagree");
        } finally {
        }
    }

    public final byte[] bytes() {
        long contentLength = contentLength();
        if (contentLength > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        AbstractC7561h source = source();
        try {
            byte[] mo26002g = source.mo26002g();
            C7190b.m30588a(source, null);
            int length = mo26002g.length;
            if (contentLength == -1 || contentLength == length) {
                return mo26002g;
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
        C7297a c7297a = new C7297a(source(), charset());
        this.reader = c7297a;
        return c7297a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C7313b.m31008j(source());
    }

    public abstract long contentLength();

    public abstract C7533y contentType();

    public abstract AbstractC7561h source();

    public final String string() {
        AbstractC7561h source = source();
        try {
            th = null;
            return source.mo26017n(C7313b.m30982F(source, charset()));
        } finally {
        }
    }
}
