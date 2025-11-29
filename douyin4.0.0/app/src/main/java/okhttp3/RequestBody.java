package okhttp3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.internal.C7516c;
import okio.AbstractC7607x;
import okio.BufferedSink;
import okio.ByteString;
import okio.Okio;

/* renamed from: okhttp3.ac */
/* loaded from: classes2.dex */
public abstract class RequestBody {
    @Nullable
    /* renamed from: a */
    public abstract MediaType mo935a();

    /* renamed from: a */
    public abstract void mo932a(BufferedSink dVar) throws IOException;

    /* renamed from: b */
    public long mo930b() throws IOException {
        return -1L;
    }

    /* renamed from: a */
    public static RequestBody m1861a(@Nullable MediaType xVar, String str) {
        Charset charset = C7516c.f36749e;
        if (xVar != null && (charset = xVar.m936c()) == null) {
            charset = C7516c.f36749e;
            xVar = MediaType.m937b(xVar + "; charset=utf-8");
        }
        return m1859a(xVar, str.getBytes(charset));
    }

    /* renamed from: a */
    public static RequestBody m1860a(@Nullable final MediaType xVar, final ByteString byteString) {
        return new RequestBody() { // from class: okhttp3.ac.1
            @Override // okhttp3.RequestBody
            @Nullable
            /* renamed from: a */
            public MediaType mo935a() {
                return MediaType.this;
            }

            @Override // okhttp3.RequestBody
            /* renamed from: b */
            public long mo930b() throws IOException {
                return byteString.size();
            }

            @Override // okhttp3.RequestBody
            /* renamed from: a */
            public void mo932a(BufferedSink dVar) throws IOException {
                dVar.mo682g(byteString);
            }
        };
    }

    /* renamed from: a */
    public static RequestBody m1859a(@Nullable MediaType xVar, byte[] bArr) {
        return m1858a(xVar, bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static RequestBody m1858a(@Nullable final MediaType xVar, final byte[] bArr, final int i, final int i2) {
        if (bArr != null) {
            C7516c.m1642a(bArr.length, i, i2);
            return new RequestBody() { // from class: okhttp3.ac.2
                @Override // okhttp3.RequestBody
                @Nullable
                /* renamed from: a */
                public MediaType mo935a() {
                    return MediaType.this;
                }

                @Override // okhttp3.RequestBody
                /* renamed from: b */
                public long mo930b() {
                    return i2;
                }

                @Override // okhttp3.RequestBody
                /* renamed from: a */
                public void mo932a(BufferedSink dVar) throws IOException {
                    dVar.mo686c(bArr, i, i2);
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    /* renamed from: a */
    public static RequestBody m1862a(@Nullable final MediaType xVar, final File file) {
        if (file != null) {
            return new RequestBody() { // from class: okhttp3.ac.3
                @Override // okhttp3.RequestBody
                @Nullable
                /* renamed from: a */
                public MediaType mo935a() {
                    return MediaType.this;
                }

                @Override // okhttp3.RequestBody
                /* renamed from: b */
                public long mo930b() {
                    return file.length();
                }

                @Override // okhttp3.RequestBody
                /* renamed from: a */
                public void mo932a(BufferedSink dVar) throws IOException {
                    AbstractC7607x xVar2 = null;
                    try {
                        xVar2 = Okio.m716a(file);
                        dVar.mo692a(xVar2);
                    } finally {
                        C7516c.m1641a(xVar2);
                    }
                }
            };
        }
        throw new NullPointerException("file == null");
    }
}
