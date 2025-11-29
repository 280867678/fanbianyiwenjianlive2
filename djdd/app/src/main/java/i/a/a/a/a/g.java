package i.a.a.a.a;

import i.a.a.a.a.h.c;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Random;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* compiled from: MultipartEntity.java */
/* loaded from: classes.dex */
public class g implements HttpEntity {

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f12573e = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* renamed from: a  reason: collision with root package name */
    private final c f12574a;

    /* renamed from: b  reason: collision with root package name */
    private final Header f12575b;

    /* renamed from: c  reason: collision with root package name */
    private long f12576c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f12577d;

    public g(d dVar, String str, Charset charset) {
        str = str == null ? a() : str;
        this.f12574a = new c("form-data", charset, str, dVar == null ? d.STRICT : dVar);
        this.f12575b = new BasicHeader("Content-Type", a(str, charset));
        this.f12577d = true;
    }

    protected String a(String str, Charset charset) {
        StringBuilder sb = new StringBuilder();
        sb.append("multipart/form-data; boundary=");
        sb.append(str);
        if (charset != null) {
            sb.append("; charset=");
            sb.append(charset.name());
        }
        return sb.toString();
    }

    public void consumeContent() throws IOException, UnsupportedOperationException {
        if (isStreaming()) {
            throw new UnsupportedOperationException("Streaming entity does not implement #consumeContent()");
        }
    }

    public InputStream getContent() throws IOException, UnsupportedOperationException {
        throw new UnsupportedOperationException("Multipart form entity does not implement #getContent()");
    }

    public Header getContentEncoding() {
        return null;
    }

    public long getContentLength() {
        if (this.f12577d) {
            this.f12576c = this.f12574a.f();
            this.f12577d = false;
        }
        return this.f12576c;
    }

    public Header getContentType() {
        return this.f12575b;
    }

    public boolean isChunked() {
        return !isRepeatable();
    }

    public boolean isRepeatable() {
        for (a aVar : this.f12574a.a()) {
            if (aVar.a().getContentLength() < 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isStreaming() {
        return !isRepeatable();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        this.f12574a.a(outputStream);
    }

    public g(d dVar) {
        this(dVar, null, null);
    }

    protected String a() {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        int nextInt = random.nextInt(11) + 30;
        for (int i2 = 0; i2 < nextInt; i2++) {
            char[] cArr = f12573e;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb.toString();
    }

    public g() {
        this(d.STRICT, null, null);
    }

    public void a(a aVar) {
        this.f12574a.a(aVar);
        this.f12577d = true;
    }

    public void a(String str, c cVar) {
        a(new a(str, cVar));
    }
}
