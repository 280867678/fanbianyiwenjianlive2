package com.squareup.okhttp;

import com.squareup.okhttp.internal.Util;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import okio.d;
import okio.l;
import okio.r;

/* loaded from: classes2.dex */
public abstract class RequestBody {
    public static RequestBody create(MediaType mediaType, String str) {
        Charset charset = Util.UTF_8;
        if (mediaType != null && (charset = mediaType.charset()) == null) {
            charset = Util.UTF_8;
            mediaType = MediaType.parse(mediaType + "; charset=utf-8");
        }
        return create(mediaType, str.getBytes(charset));
    }

    public long contentLength() {
        return -1L;
    }

    public abstract MediaType contentType();

    public abstract void writeTo(d dVar) throws IOException;

    public static RequestBody create(final MediaType mediaType, final byte[] bArr) {
        if (bArr != null) {
            return new RequestBody() { // from class: com.squareup.okhttp.RequestBody.1
                @Override // com.squareup.okhttp.RequestBody
                public long contentLength() {
                    return bArr.length;
                }

                @Override // com.squareup.okhttp.RequestBody
                public MediaType contentType() {
                    return MediaType.this;
                }

                @Override // com.squareup.okhttp.RequestBody
                public void writeTo(d dVar) throws IOException {
                    dVar.write(bArr);
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    public static RequestBody create(final MediaType mediaType, final File file) {
        if (file != null) {
            return new RequestBody() { // from class: com.squareup.okhttp.RequestBody.2
                @Override // com.squareup.okhttp.RequestBody
                public long contentLength() {
                    return file.length();
                }

                @Override // com.squareup.okhttp.RequestBody
                public MediaType contentType() {
                    return MediaType.this;
                }

                @Override // com.squareup.okhttp.RequestBody
                public void writeTo(d dVar) throws IOException {
                    r rVar = null;
                    try {
                        rVar = l.c(file);
                        dVar.a(rVar);
                    } finally {
                        Util.closeQuietly(rVar);
                    }
                }
            };
        }
        throw new NullPointerException("content == null");
    }
}
