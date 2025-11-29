package i.a.a.a.a;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.util.ByteArrayBuffer;

/* compiled from: HttpMultipart.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: f  reason: collision with root package name */
    private static final ByteArrayBuffer f12561f = a(e.DEFAULT_CHARSET, ": ");

    /* renamed from: g  reason: collision with root package name */
    private static final ByteArrayBuffer f12562g = a(e.DEFAULT_CHARSET, "\r\n");

    /* renamed from: h  reason: collision with root package name */
    private static final ByteArrayBuffer f12563h = a(e.DEFAULT_CHARSET, "--");

    /* renamed from: a  reason: collision with root package name */
    private final String f12564a;

    /* renamed from: b  reason: collision with root package name */
    private final Charset f12565b;

    /* renamed from: c  reason: collision with root package name */
    private final String f12566c;

    /* renamed from: d  reason: collision with root package name */
    private final List<i.a.a.a.a.a> f12567d;

    /* renamed from: e  reason: collision with root package name */
    private final d f12568e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpMultipart.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12569a = new int[d.values().length];

        static {
            try {
                f12569a[d.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12569a[d.BROWSER_COMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(String str, Charset charset, String str2, d dVar) {
        if (str == null) {
            throw new IllegalArgumentException("Multipart subtype may not be null");
        } else if (str2 != null) {
            this.f12564a = str;
            this.f12565b = charset == null ? e.DEFAULT_CHARSET : charset;
            this.f12566c = str2;
            this.f12567d = new ArrayList();
            this.f12568e = dVar;
        } else {
            throw new IllegalArgumentException("Multipart boundary may not be null");
        }
    }

    private static ByteArrayBuffer a(Charset charset, String str) {
        ByteBuffer encode = charset.encode(CharBuffer.wrap(str));
        ByteArrayBuffer byteArrayBuffer = new ByteArrayBuffer(encode.remaining());
        byteArrayBuffer.append(encode.array(), encode.position(), encode.remaining());
        return byteArrayBuffer;
    }

    public String b() {
        return this.f12566c;
    }

    public Charset c() {
        return this.f12565b;
    }

    public d d() {
        return this.f12568e;
    }

    public String e() {
        return this.f12564a;
    }

    public long f() {
        ByteArrayOutputStream byteArrayOutputStream;
        long j2 = 0;
        for (i.a.a.a.a.a aVar : this.f12567d) {
            long contentLength = aVar.a().getContentLength();
            if (contentLength < 0) {
                return -1L;
            }
            j2 += contentLength;
        }
        try {
            a(this.f12568e, (OutputStream) new ByteArrayOutputStream(), false);
            return j2 + byteArrayOutputStream.toByteArray().length;
        } catch (IOException unused) {
            return -1L;
        }
    }

    private static void a(ByteArrayBuffer byteArrayBuffer, OutputStream outputStream) throws IOException {
        outputStream.write(byteArrayBuffer.buffer(), 0, byteArrayBuffer.length());
    }

    private static void a(String str, Charset charset, OutputStream outputStream) throws IOException {
        a(a(charset, str), outputStream);
    }

    private static void a(String str, OutputStream outputStream) throws IOException {
        a(a(e.DEFAULT_CHARSET, str), outputStream);
    }

    public c(String str, Charset charset, String str2) {
        this(str, charset, str2, d.STRICT);
    }

    private static void a(f fVar, OutputStream outputStream) throws IOException {
        a(fVar.b(), outputStream);
        a(f12561f, outputStream);
        a(fVar.a(), outputStream);
        a(f12562g, outputStream);
    }

    public c(String str, String str2) {
        this(str, null, str2);
    }

    private static void a(f fVar, Charset charset, OutputStream outputStream) throws IOException {
        a(fVar.b(), charset, outputStream);
        a(f12561f, outputStream);
        a(fVar.a(), charset, outputStream);
        a(f12562g, outputStream);
    }

    public List<i.a.a.a.a.a> a() {
        return this.f12567d;
    }

    public void a(i.a.a.a.a.a aVar) {
        if (aVar != null) {
            this.f12567d.add(aVar);
        }
    }

    private void a(d dVar, OutputStream outputStream, boolean z) throws IOException {
        ByteArrayBuffer a2 = a(this.f12565b, b());
        for (i.a.a.a.a.a aVar : this.f12567d) {
            a(f12563h, outputStream);
            a(a2, outputStream);
            a(f12562g, outputStream);
            b b2 = aVar.b();
            int i2 = a.f12569a[dVar.ordinal()];
            if (i2 == 1) {
                Iterator<f> it = b2.iterator();
                while (it.hasNext()) {
                    a(it.next(), outputStream);
                }
            } else if (i2 == 2) {
                a(aVar.b().a(e.CONTENT_DISPOSITION), this.f12565b, outputStream);
                if (aVar.a().e() != null) {
                    a(aVar.b().a("Content-Type"), this.f12565b, outputStream);
                }
            }
            a(f12562g, outputStream);
            if (z) {
                aVar.a().writeTo(outputStream);
            }
            a(f12562g, outputStream);
        }
        a(f12563h, outputStream);
        a(a2, outputStream);
        a(f12563h, outputStream);
        a(f12562g, outputStream);
    }

    public void a(OutputStream outputStream) throws IOException {
        a(this.f12568e, outputStream, true);
    }
}
