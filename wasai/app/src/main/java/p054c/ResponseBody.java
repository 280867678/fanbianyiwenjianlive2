package p054c;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import p054c.p055a.Util;
import p462d.Buffer;
import p462d.BufferedSource;

/* renamed from: c.ad */
/* loaded from: classes.dex */
public abstract class ResponseBody implements Closeable {
    @Nullable
    /* renamed from: a */
    public abstract MediaType mo21140a();

    /* renamed from: b */
    public abstract long mo21139b();

    /* renamed from: d */
    public abstract BufferedSource mo21138d();

    /* renamed from: c */
    public final InputStream m21144c() {
        return mo21138d().mo219e();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    public final byte[] m21143e() throws IOException {
        long b = mo21139b();
        if (b <= 2147483647L) {
            BufferedSource d = mo21138d();
            try {
                byte[] s = d.mo207s();
                Util.m21479a(d);
                if (b == -1 || b == s.length) {
                    return s;
                }
                throw new IOException("Content-Length (" + b + ") and stream length (" + s.length + ") disagree");
            } catch (Throwable th) {
                Util.m21479a(d);
                throw th;
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + b);
        }
    }

    /* renamed from: f */
    public final String m21142f() throws IOException {
        BufferedSource d = mo21138d();
        try {
            return d.mo226a(Util.m21481a(d, m21141g()));
        } finally {
            Util.m21479a(d);
        }
    }

    /* renamed from: g */
    private Charset m21141g() {
        MediaType a = mo21140a();
        return a != null ? a.m20968a(Util.f4520e) : Util.f4520e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.m21479a(mo21138d());
    }

    /* renamed from: a */
    public static ResponseBody m21145a(@Nullable MediaType vVar, byte[] bArr) {
        return m21146a(vVar, bArr.length, new Buffer().mo242c(bArr));
    }

    /* renamed from: a */
    public static ResponseBody m21146a(@Nullable final MediaType vVar, final long j, final BufferedSource eVar) {
        if (eVar != null) {
            return new ResponseBody() { // from class: c.ad.1
                @Override // p054c.ResponseBody
                @Nullable
                /* renamed from: a */
                public MediaType mo21140a() {
                    return MediaType.this;
                }

                @Override // p054c.ResponseBody
                /* renamed from: b */
                public long mo21139b() {
                    return j;
                }

                @Override // p054c.ResponseBody
                /* renamed from: d */
                public BufferedSource mo21138d() {
                    return eVar;
                }
            };
        }
        throw new NullPointerException("source == null");
    }
}
