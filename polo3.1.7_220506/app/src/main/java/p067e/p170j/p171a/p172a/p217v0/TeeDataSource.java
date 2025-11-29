package p067e.p170j.p171a.p172a.p217v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.v0.z */
/* loaded from: classes.dex */
public final class TeeDataSource implements AbstractC4625j {

    /* renamed from: a */
    public final AbstractC4625j f16377a;

    /* renamed from: b */
    public final DataSink f16378b;

    /* renamed from: c */
    public boolean f16379c;

    /* renamed from: d */
    public long f16380d;

    public TeeDataSource(AbstractC4625j jVar, DataSink hVar) {
        Assertions.m6345a(jVar);
        this.f16377a = jVar;
        Assertions.m6345a(hVar);
        this.f16378b = hVar;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public void mo6399a(AbstractC4617a0 a0Var) {
        this.f16377a.mo6399a(a0Var);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        return this.f16377a.mo6397b();
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws IOException {
        try {
            this.f16377a.close();
        } finally {
            if (this.f16379c) {
                this.f16379c = false;
                this.f16378b.close();
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f16380d == 0) {
            return -1;
        }
        int read = this.f16377a.read(bArr, i, i2);
        if (read > 0) {
            this.f16378b.write(bArr, i, read);
            long j = this.f16380d;
            if (j != -1) {
                this.f16380d = j - read;
            }
        }
        return read;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws IOException {
        this.f16380d = this.f16377a.mo6398a(lVar);
        long j = this.f16380d;
        if (j == 0) {
            return 0L;
        }
        if (lVar.f16300f == -1 && j != -1) {
            lVar = lVar.m6459a(0L, j);
        }
        this.f16379c = true;
        this.f16378b.mo6467a(lVar);
        return this.f16380d;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public Map<String, List<String>> mo6400a() {
        return this.f16377a.mo6400a();
    }
}
