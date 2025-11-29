package e.j.a.a.v0;

import android.support.annotation.NonNull;
import com.flurry.android.Constants;
import e.j.a.a.w0.e;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DataSourceInputStream.java */
/* loaded from: classes.dex */
public final class k extends InputStream {

    /* renamed from: b  reason: collision with root package name */
    public final j f10744b;

    /* renamed from: c  reason: collision with root package name */
    public final l f10745c;

    /* renamed from: g  reason: collision with root package name */
    public long f10749g;

    /* renamed from: e  reason: collision with root package name */
    public boolean f10747e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f10748f = false;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f10746d = new byte[1];

    public k(j jVar, l lVar) {
        this.f10744b = jVar;
        this.f10745c = lVar;
    }

    public final void a() throws IOException {
        if (!this.f10747e) {
            this.f10744b.a(this.f10745c);
            this.f10747e = true;
        }
    }

    public void b() throws IOException {
        a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f10748f) {
            this.f10744b.close();
            this.f10748f = true;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f10746d) == -1) {
            return -1;
        }
        return this.f10746d[0] & Constants.UNKNOWN;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr, int i2, int i3) throws IOException {
        e.b(!this.f10748f);
        a();
        int read = this.f10744b.read(bArr, i2, i3);
        if (read == -1) {
            return -1;
        }
        this.f10749g += read;
        return read;
    }
}
