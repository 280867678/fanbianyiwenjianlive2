package p067e.p170j.p171a.p172a.p217v0;

import android.support.annotation.NonNull;
import com.flurry.android.Constants;
import java.io.IOException;
import java.io.InputStream;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.v0.k */
/* loaded from: classes.dex */
public final class DataSourceInputStream extends InputStream {

    /* renamed from: b */
    public final AbstractC4625j f16289b;

    /* renamed from: c */
    public final DataSpec f16290c;

    /* renamed from: g */
    public long f16294g;

    /* renamed from: e */
    public boolean f16292e = false;

    /* renamed from: f */
    public boolean f16293f = false;

    /* renamed from: d */
    public final byte[] f16291d = new byte[1];

    public DataSourceInputStream(AbstractC4625j jVar, DataSpec lVar) {
        this.f16289b = jVar;
        this.f16290c = lVar;
    }

    /* renamed from: a */
    public final void m6464a() throws IOException {
        if (!this.f16292e) {
            this.f16289b.mo6398a(this.f16290c);
            this.f16292e = true;
        }
    }

    /* renamed from: b */
    public void m6463b() throws IOException {
        m6464a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f16293f) {
            this.f16289b.close();
            this.f16293f = true;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f16291d) == -1) {
            return -1;
        }
        return this.f16291d[0] & Constants.UNKNOWN;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        Assertions.m6341b(!this.f16293f);
        m6464a();
        int read = this.f16289b.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        this.f16294g += read;
        return read;
    }
}
