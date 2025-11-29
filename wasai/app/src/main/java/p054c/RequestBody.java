package p054c;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import p054c.p055a.Util;
import p462d.BufferedSink;
import p462d.ByteString;
import p462d.Okio;
import p462d.Source;

/* renamed from: c.ab */
/* loaded from: classes.dex */
public abstract class RequestBody {
    public long contentLength() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract MediaType contentType();

    public abstract void writeTo(BufferedSink dVar) throws IOException;

    public static RequestBody create(@Nullable MediaType vVar, String str) {
        Charset charset = Util.f4520e;
        if (vVar != null && (charset = vVar.m20967b()) == null) {
            charset = Util.f4520e;
            vVar = MediaType.m20969a(vVar + "; charset=utf-8");
        }
        return create(vVar, str.getBytes(charset));
    }

    public static RequestBody create(@Nullable final MediaType vVar, final ByteString fVar) {
        return new RequestBody() { // from class: c.ab.1
            @Override // p054c.RequestBody
            @Nullable
            public MediaType contentType() {
                return MediaType.this;
            }

            @Override // p054c.RequestBody
            public long contentLength() throws IOException {
                return fVar.mo187g();
            }

            @Override // p054c.RequestBody
            public void writeTo(BufferedSink dVar) throws IOException {
                dVar.mo244b(fVar);
            }
        };
    }

    public static RequestBody create(@Nullable MediaType vVar, byte[] bArr) {
        return create(vVar, bArr, 0, bArr.length);
    }

    public static RequestBody create(@Nullable final MediaType vVar, final byte[] bArr, final int i, final int i2) {
        if (bArr != null) {
            Util.m21483a(bArr.length, i, i2);
            return new RequestBody() { // from class: c.ab.2
                @Override // p054c.RequestBody
                @Nullable
                public MediaType contentType() {
                    return MediaType.this;
                }

                @Override // p054c.RequestBody
                public long contentLength() {
                    return i2;
                }

                @Override // p054c.RequestBody
                public void writeTo(BufferedSink dVar) throws IOException {
                    dVar.mo241c(bArr, i, i2);
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    public static RequestBody create(@Nullable final MediaType vVar, final File file) {
        if (file != null) {
            return new RequestBody() { // from class: c.ab.3
                @Override // p054c.RequestBody
                @Nullable
                public MediaType contentType() {
                    return MediaType.this;
                }

                @Override // p054c.RequestBody
                public long contentLength() {
                    return file.length();
                }

                @Override // p054c.RequestBody
                public void writeTo(BufferedSink dVar) throws IOException {
                    Source sVar = null;
                    try {
                        sVar = Okio.m258a(file);
                        dVar.mo246a(sVar);
                    } finally {
                        Util.m21479a(sVar);
                    }
                }
            };
        }
        throw new NullPointerException("content == null");
    }
}
