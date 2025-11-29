package okhttp3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.internal.C20026c;
import okio.AbstractC20177d;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20188o;

/* renamed from: okhttp3.ac */
/* loaded from: classes3.dex */
public abstract class AbstractC19973ac {
    public long contentLength() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract C20160x contentType();

    public abstract void writeTo(AbstractC20177d dVar) throws IOException;

    public static AbstractC19973ac create(@Nullable C20160x xVar, String str) {
        Charset charset = C20026c.f61678e;
        if (xVar != null && (charset = xVar.m7621c()) == null) {
            charset = C20026c.f61678e;
            xVar = C20160x.m7622b(xVar + "; charset=utf-8");
        }
        return create(xVar, str.getBytes(charset));
    }

    public static AbstractC19973ac create(@Nullable final C20160x xVar, final ByteString byteString) {
        return new AbstractC19973ac() { // from class: okhttp3.ac.1
            @Override // okhttp3.AbstractC19973ac
            @Nullable
            public C20160x contentType() {
                return C20160x.this;
            }

            @Override // okhttp3.AbstractC19973ac
            public long contentLength() throws IOException {
                return byteString.size();
            }

            @Override // okhttp3.AbstractC19973ac
            public void writeTo(AbstractC20177d dVar) throws IOException {
                dVar.mo7376g(byteString);
            }
        };
    }

    public static AbstractC19973ac create(@Nullable C20160x xVar, byte[] bArr) {
        return create(xVar, bArr, 0, bArr.length);
    }

    public static AbstractC19973ac create(@Nullable final C20160x xVar, final byte[] bArr, final int i, final int i2) {
        if (bArr != null) {
            C20026c.m8337a(bArr.length, i, i2);
            return new AbstractC19973ac() { // from class: okhttp3.ac.2
                @Override // okhttp3.AbstractC19973ac
                @Nullable
                public C20160x contentType() {
                    return C20160x.this;
                }

                @Override // okhttp3.AbstractC19973ac
                public long contentLength() {
                    return i2;
                }

                @Override // okhttp3.AbstractC19973ac
                public void writeTo(AbstractC20177d dVar) throws IOException {
                    dVar.mo7379c(bArr, i, i2);
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    public static AbstractC19973ac create(@Nullable final C20160x xVar, final File file) {
        if (file != null) {
            return new AbstractC19973ac() { // from class: okhttp3.ac.3
                @Override // okhttp3.AbstractC19973ac
                @Nullable
                public C20160x contentType() {
                    return C20160x.this;
                }

                @Override // okhttp3.AbstractC19973ac
                public long contentLength() {
                    return file.length();
                }

                @Override // okhttp3.AbstractC19973ac
                public void writeTo(AbstractC20177d dVar) throws IOException {
                    AbstractC20204w wVar = null;
                    try {
                        wVar = C20188o.m7410a(file);
                        dVar.mo7386a(wVar);
                    } finally {
                        C20026c.m8336a(wVar);
                    }
                }
            };
        }
        throw new NullPointerException("file == null");
    }
}
