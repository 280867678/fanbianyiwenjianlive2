package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;

/* loaded from: classes3.dex */
public abstract class ResponseBody implements Closeable {

    /* renamed from: a */
    public Reader f41672a;

    /* loaded from: classes3.dex */
    static final class BomAwareReader extends Reader {

        /* renamed from: a */
        public final BufferedSource f41676a;

        /* renamed from: b */
        public final Charset f41677b;

        /* renamed from: c */
        public boolean f41678c;

        /* renamed from: d */
        public Reader f41679d;

        public BomAwareReader(BufferedSource bufferedSource, Charset charset) {
            this.f41676a = bufferedSource;
            this.f41677b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f41678c = true;
            Reader reader = this.f41679d;
            if (reader != null) {
                reader.close();
            } else {
                this.f41676a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (!this.f41678c) {
                Reader reader = this.f41679d;
                if (reader == null) {
                    InputStreamReader inputStreamReader = new InputStreamReader(this.f41676a.mo2456x(), Util.m3050a(this.f41676a, this.f41677b));
                    this.f41679d = inputStreamReader;
                    reader = inputStreamReader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    /* renamed from: a */
    public final InputStream m3104a() {
        return mo222g().mo2456x();
    }

    /* renamed from: b */
    public final byte[] m3099b() throws IOException {
        long e = mo224e();
        if (e <= 2147483647L) {
            th = null;
            try {
                byte[] r = mo222g().mo2462r();
                if (e == -1 || e == r.length) {
                    return r;
                }
                throw new IOException("Content-Length (" + e + ") and stream length (" + r.length + ") disagree");
            } finally {
                try {
                } finally {
                }
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + e);
        }
    }

    /* renamed from: c */
    public final Reader m3098c() {
        Reader reader = this.f41672a;
        if (reader != null) {
            return reader;
        }
        BomAwareReader bomAwareReader = new BomAwareReader(mo222g(), m3097d());
        this.f41672a = bomAwareReader;
        return bomAwareReader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.m3071a(mo222g());
    }

    /* renamed from: d */
    public final Charset m3097d() {
        MediaType f = mo223f();
        return f != null ? f.m3231a(StandardCharsets.UTF_8) : StandardCharsets.UTF_8;
    }

    /* renamed from: e */
    public abstract long mo224e();

    /* renamed from: f */
    public abstract MediaType mo223f();

    /* renamed from: g */
    public abstract BufferedSource mo222g();

    /* renamed from: h */
    public final String m3096h() throws IOException {
        BufferedSource g = mo222g();
        th = null;
        try {
            return g.mo2475a(Util.m3050a(g, m3097d()));
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m3103a(Throwable th, AutoCloseable autoCloseable) {
        if (th != null) {
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else {
            autoCloseable.close();
        }
    }

    /* renamed from: a */
    public static ResponseBody m3101a(MediaType mediaType, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (mediaType != null && (charset = mediaType.m3233a()) == null) {
            charset = StandardCharsets.UTF_8;
            mediaType = MediaType.m3229b(mediaType + "; charset=utf-8");
        }
        Buffer a = new Buffer().m2546a(str, charset);
        return m3102a(mediaType, a.size(), a);
    }

    /* renamed from: a */
    public static ResponseBody m3100a(MediaType mediaType, byte[] bArr) {
        return m3102a(mediaType, bArr.length, new Buffer().write(bArr));
    }

    /* renamed from: a */
    public static ResponseBody m3102a(final MediaType mediaType, final long j, final BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            return new ResponseBody() { // from class: okhttp3.ResponseBody.1
                @Override // okhttp3.ResponseBody
                /* renamed from: e */
                public long mo224e() {
                    return j;
                }

                @Override // okhttp3.ResponseBody
                /* renamed from: f */
                public MediaType mo223f() {
                    return MediaType.this;
                }

                @Override // okhttp3.ResponseBody
                /* renamed from: g */
                public BufferedSource mo222g() {
                    return bufferedSource;
                }
            };
        }
        throw new NullPointerException("source == null");
    }
}
