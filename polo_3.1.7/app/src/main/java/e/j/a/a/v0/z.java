package e.j.a.a.v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import e.j.a.a.w0.e;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: TeeDataSource.java */
/* loaded from: classes.dex */
public final class z implements j {

    /* renamed from: a  reason: collision with root package name */
    public final j f10814a;

    /* renamed from: b  reason: collision with root package name */
    public final h f10815b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f10816c;

    /* renamed from: d  reason: collision with root package name */
    public long f10817d;

    public z(j jVar, h hVar) {
        e.a(jVar);
        this.f10814a = jVar;
        e.a(hVar);
        this.f10815b = hVar;
    }

    @Override // e.j.a.a.v0.j
    public void a(a0 a0Var) {
        this.f10814a.a(a0Var);
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        return this.f10814a.b();
    }

    @Override // e.j.a.a.v0.j
    public void close() throws IOException {
        try {
            this.f10814a.close();
        } finally {
            if (this.f10816c) {
                this.f10816c = false;
                this.f10815b.close();
            }
        }
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        if (this.f10817d == 0) {
            return -1;
        }
        int read = this.f10814a.read(bArr, i2, i3);
        if (read > 0) {
            this.f10815b.write(bArr, i2, read);
            long j = this.f10817d;
            if (j != -1) {
                this.f10817d = j - read;
            }
        }
        return read;
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws IOException {
        this.f10817d = this.f10814a.a(lVar);
        long j = this.f10817d;
        if (j == 0) {
            return 0L;
        }
        if (lVar.f10755f == -1 && j != -1) {
            lVar = lVar.a(0L, j);
        }
        this.f10816c = true;
        this.f10815b.a(lVar);
        return this.f10817d;
    }

    @Override // e.j.a.a.v0.j
    public Map<String, List<String>> a() {
        return this.f10814a.a();
    }
}
