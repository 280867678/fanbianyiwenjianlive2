package e.j.a.a.v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import e.j.a.a.w0.e;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: StatsDataSource.java */
/* loaded from: classes.dex */
public final class y implements j {

    /* renamed from: a  reason: collision with root package name */
    public final j f10810a;

    /* renamed from: b  reason: collision with root package name */
    public long f10811b;

    /* renamed from: c  reason: collision with root package name */
    public Uri f10812c = Uri.EMPTY;

    /* renamed from: d  reason: collision with root package name */
    public Map<String, List<String>> f10813d = Collections.emptyMap();

    public y(j jVar) {
        e.a(jVar);
        this.f10810a = jVar;
    }

    @Override // e.j.a.a.v0.j
    public void a(a0 a0Var) {
        this.f10810a.a(a0Var);
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        return this.f10810a.b();
    }

    public long c() {
        return this.f10811b;
    }

    @Override // e.j.a.a.v0.j
    public void close() throws IOException {
        this.f10810a.close();
    }

    public Uri d() {
        return this.f10812c;
    }

    public Map<String, List<String>> e() {
        return this.f10813d;
    }

    public void f() {
        this.f10811b = 0L;
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int read = this.f10810a.read(bArr, i2, i3);
        if (read != -1) {
            this.f10811b += read;
        }
        return read;
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws IOException {
        this.f10812c = lVar.f10750a;
        this.f10813d = Collections.emptyMap();
        long a2 = this.f10810a.a(lVar);
        Uri b2 = b();
        e.a(b2);
        this.f10812c = b2;
        this.f10813d = a();
        return a2;
    }

    @Override // e.j.a.a.v0.j
    public Map<String, List<String>> a() {
        return this.f10810a.a();
    }
}
