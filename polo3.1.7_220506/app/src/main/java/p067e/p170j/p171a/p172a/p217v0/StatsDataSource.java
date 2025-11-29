package p067e.p170j.p171a.p172a.p217v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.v0.y */
/* loaded from: classes.dex */
public final class StatsDataSource implements AbstractC4625j {

    /* renamed from: a */
    public final AbstractC4625j f16373a;

    /* renamed from: b */
    public long f16374b;

    /* renamed from: c */
    public Uri f16375c = Uri.EMPTY;

    /* renamed from: d */
    public Map<String, List<String>> f16376d = Collections.emptyMap();

    public StatsDataSource(AbstractC4625j jVar) {
        Assertions.m6345a(jVar);
        this.f16373a = jVar;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public void mo6399a(AbstractC4617a0 a0Var) {
        this.f16373a.mo6399a(a0Var);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        return this.f16373a.mo6397b();
    }

    /* renamed from: c */
    public long m6404c() {
        return this.f16374b;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws IOException {
        this.f16373a.close();
    }

    /* renamed from: d */
    public Uri m6403d() {
        return this.f16375c;
    }

    /* renamed from: e */
    public Map<String, List<String>> m6402e() {
        return this.f16376d;
    }

    /* renamed from: f */
    public void m6401f() {
        this.f16374b = 0L;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = this.f16373a.read(bArr, i, i2);
        if (read != -1) {
            this.f16374b += read;
        }
        return read;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws IOException {
        this.f16375c = lVar.f16295a;
        this.f16376d = Collections.emptyMap();
        long a = this.f16373a.mo6398a(lVar);
        Uri b = mo6397b();
        Assertions.m6345a(b);
        this.f16375c = b;
        this.f16376d = mo6400a();
        return a;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public Map<String, List<String>> mo6400a() {
        return this.f16373a.mo6400a();
    }
}
