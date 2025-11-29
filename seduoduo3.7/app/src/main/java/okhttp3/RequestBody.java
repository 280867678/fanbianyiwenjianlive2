package okhttp3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* loaded from: classes3.dex */
public abstract class RequestBody {
    /* renamed from: a */
    public static RequestBody m3144a(MediaType mediaType, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (mediaType != null && (charset = mediaType.m3233a()) == null) {
            charset = StandardCharsets.UTF_8;
            mediaType = MediaType.m3229b(mediaType + "; charset=utf-8");
        }
        return m3142a(mediaType, str.getBytes(charset));
    }

    /* renamed from: a */
    public long mo189a() throws IOException {
        return -1L;
    }

    /* renamed from: a */
    public abstract void mo188a(BufferedSink bufferedSink) throws IOException;

    /* renamed from: b */
    public abstract MediaType mo187b();

    /* renamed from: c */
    public boolean m3140c() {
        return false;
    }

    /* renamed from: d */
    public boolean m3139d() {
        return false;
    }

    /* renamed from: a */
    public static RequestBody m3143a(final MediaType mediaType, final ByteString byteString) {
        return new RequestBody() { // from class: okhttp3.RequestBody.1
            @Override // okhttp3.RequestBody
            /* renamed from: a */
            public long mo189a() throws IOException {
                return byteString.mo2435h();
            }

            @Override // okhttp3.RequestBody
            /* renamed from: b */
            public MediaType mo187b() {
                return MediaType.this;
            }

            @Override // okhttp3.RequestBody
            /* renamed from: a */
            public void mo188a(BufferedSink bufferedSink) throws IOException {
                bufferedSink.mo2485a(byteString);
            }
        };
    }

    /* renamed from: a */
    public static RequestBody m3142a(MediaType mediaType, byte[] bArr) {
        return m3141a(mediaType, bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static RequestBody m3141a(final MediaType mediaType, final byte[] bArr, final int i, final int i2) {
        if (bArr != null) {
            Util.m3072a(bArr.length, i, i2);
            return new RequestBody() { // from class: okhttp3.RequestBody.2
                @Override // okhttp3.RequestBody
                /* renamed from: a */
                public long mo189a() {
                    return i2;
                }

                @Override // okhttp3.RequestBody
                /* renamed from: b */
                public MediaType mo187b() {
                    return MediaType.this;
                }

                @Override // okhttp3.RequestBody
                /* renamed from: a */
                public void mo188a(BufferedSink bufferedSink) throws IOException {
                    bufferedSink.write(bArr, i, i2);
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    /* renamed from: a */
    public static RequestBody m3145a(final MediaType mediaType, final File file) {
        if (file != null) {
            return new RequestBody() { // from class: okhttp3.RequestBody.3
                @Override // okhttp3.RequestBody
                /* renamed from: a */
                public long mo189a() {
                    return file.length();
                }

                @Override // okhttp3.RequestBody
                /* renamed from: b */
                public MediaType mo187b() {
                    return MediaType.this;
                }

                @Override // okhttp3.RequestBody
                /* renamed from: a */
                public void mo188a(BufferedSink bufferedSink) throws IOException {
                    Source c = Okio.m2495c(file);
                    try {
                        bufferedSink.mo2484a(c);
                        if (c != null) {
                            c.close();
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            if (c != null) {
                                if (th != null) {
                                    try {
                                        c.close();
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                    }
                                } else {
                                    c.close();
                                }
                            }
                            throw th2;
                        }
                    }
                }
            };
        }
        throw new NullPointerException("file == null");
    }
}
