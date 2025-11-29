package i.a.a.a.a.h;

import com.heytap.mcssdk.n.d;
import d.g.a.a.t;
import i.a.a.a.a.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: InputStreamBody.java */
/* loaded from: classes.dex */
public class f extends a {

    /* renamed from: d  reason: collision with root package name */
    private final InputStream f12586d;

    /* renamed from: e  reason: collision with root package name */
    private final String f12587e;

    public f(InputStream inputStream, String str, String str2) {
        super(str);
        if (inputStream != null) {
            this.f12586d = inputStream;
            this.f12587e = str2;
            return;
        }
        throw new IllegalArgumentException("Input stream may not be null");
    }

    @Override // i.a.a.a.a.h.d
    public String a() {
        return e.ENC_BINARY;
    }

    @Deprecated
    public void a(OutputStream outputStream, int i2) throws IOException {
        writeTo(outputStream);
    }

    @Override // i.a.a.a.a.h.d
    public String b() {
        return null;
    }

    @Override // i.a.a.a.a.h.c
    public String e() {
        return this.f12587e;
    }

    public InputStream f() {
        return this.f12586d;
    }

    @Override // i.a.a.a.a.h.d
    public long getContentLength() {
        return -1L;
    }

    @Override // i.a.a.a.a.h.c
    public void writeTo(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            try {
                byte[] bArr = new byte[d.MESSAGE_BASE];
                while (true) {
                    int read = this.f12586d.read(bArr);
                    if (read != -1) {
                        outputStream.write(bArr, 0, read);
                    } else {
                        outputStream.flush();
                        return;
                    }
                }
            } finally {
                this.f12586d.close();
            }
        } else {
            throw new IllegalArgumentException("Output stream may not be null");
        }
    }

    public f(InputStream inputStream, String str) {
        this(inputStream, t.APPLICATION_OCTET_STREAM, str);
    }
}
