package i.a.a.a.a.h;

import com.heytap.mcssdk.n.d;
import i.a.a.a.a.e;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: StringBody.java */
/* loaded from: classes.dex */
public class g extends a {

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f12588d;

    /* renamed from: e  reason: collision with root package name */
    private final Charset f12589e;

    public g(String str, String str2, Charset charset) throws UnsupportedEncodingException {
        super(str2);
        if (str != null) {
            charset = charset == null ? Charset.forName("US-ASCII") : charset;
            this.f12588d = str.getBytes(charset.name());
            this.f12589e = charset;
            return;
        }
        throw new IllegalArgumentException("Text may not be null");
    }

    public static g a(String str, String str2, Charset charset) throws IllegalArgumentException {
        try {
            return new g(str, str2, charset);
        } catch (UnsupportedEncodingException e2) {
            throw new IllegalArgumentException("Charset " + charset + " is not supported", e2);
        }
    }

    @Override // i.a.a.a.a.h.d
    public String a() {
        return e.ENC_8BIT;
    }

    @Override // i.a.a.a.a.h.d
    public String b() {
        return this.f12589e.name();
    }

    @Override // i.a.a.a.a.h.c
    public String e() {
        return null;
    }

    public Reader f() {
        return new InputStreamReader(new ByteArrayInputStream(this.f12588d), this.f12589e);
    }

    @Override // i.a.a.a.a.h.d
    public long getContentLength() {
        return this.f12588d.length;
    }

    @Override // i.a.a.a.a.h.c
    public void writeTo(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.f12588d);
            byte[] bArr = new byte[d.MESSAGE_BASE];
            while (true) {
                int read = byteArrayInputStream.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Output stream may not be null");
        }
    }

    public static g a(String str, Charset charset) throws IllegalArgumentException {
        return a(str, null, charset);
    }

    public static g a(String str) throws IllegalArgumentException {
        return a(str, null, null);
    }

    @Deprecated
    public void a(OutputStream outputStream, int i2) throws IOException {
        writeTo(outputStream);
    }

    public g(String str, Charset charset) throws UnsupportedEncodingException {
        this(str, "text/plain", charset);
    }

    public g(String str) throws UnsupportedEncodingException {
        this(str, "text/plain", null);
    }
}
