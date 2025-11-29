package p067e.p170j.p171a.p172a.p217v0;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.AssetDataSource;
import com.google.android.exoplayer2.upstream.ContentDataSource;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.lzy.okgo.cache.CacheEntity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.v0.o */
/* loaded from: classes.dex */
public final class DefaultDataSource implements AbstractC4625j {

    /* renamed from: a */
    public final Context f16331a;

    /* renamed from: b */
    public final List<AbstractC4617a0> f16332b = new ArrayList();

    /* renamed from: c */
    public final AbstractC4625j f16333c;
    @Nullable

    /* renamed from: d */
    public AbstractC4625j f16334d;
    @Nullable

    /* renamed from: e */
    public AbstractC4625j f16335e;
    @Nullable

    /* renamed from: f */
    public AbstractC4625j f16336f;
    @Nullable

    /* renamed from: g */
    public AbstractC4625j f16337g;
    @Nullable

    /* renamed from: h */
    public AbstractC4625j f16338h;
    @Nullable

    /* renamed from: i */
    public AbstractC4625j f16339i;
    @Nullable

    /* renamed from: j */
    public AbstractC4625j f16340j;

    public DefaultDataSource(Context context, AbstractC4625j jVar) {
        this.f16331a = context.getApplicationContext();
        Assertions.m6345a(jVar);
        this.f16333c = jVar;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public void mo6399a(AbstractC4617a0 a0Var) {
        this.f16333c.mo6399a(a0Var);
        this.f16332b.add(a0Var);
        m6434a(this.f16334d, a0Var);
        m6434a(this.f16335e, a0Var);
        m6434a(this.f16336f, a0Var);
        m6434a(this.f16337g, a0Var);
        m6434a(this.f16338h, a0Var);
        m6434a(this.f16339i, a0Var);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        AbstractC4625j jVar = this.f16340j;
        if (jVar == null) {
            return null;
        }
        return jVar.mo6397b();
    }

    /* renamed from: c */
    public final AbstractC4625j m6433c() {
        if (this.f16335e == null) {
            this.f16335e = new AssetDataSource(this.f16331a);
            m6435a(this.f16335e);
        }
        return this.f16335e;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws IOException {
        AbstractC4625j jVar = this.f16340j;
        if (jVar != null) {
            try {
                jVar.close();
            } finally {
                this.f16340j = null;
            }
        }
    }

    /* renamed from: d */
    public final AbstractC4625j m6432d() {
        if (this.f16336f == null) {
            this.f16336f = new ContentDataSource(this.f16331a);
            m6435a(this.f16336f);
        }
        return this.f16336f;
    }

    /* renamed from: e */
    public final AbstractC4625j m6431e() {
        if (this.f16338h == null) {
            this.f16338h = new DataSchemeDataSource();
            m6435a(this.f16338h);
        }
        return this.f16338h;
    }

    /* renamed from: f */
    public final AbstractC4625j m6430f() {
        if (this.f16334d == null) {
            this.f16334d = new FileDataSource();
            m6435a(this.f16334d);
        }
        return this.f16334d;
    }

    /* renamed from: g */
    public final AbstractC4625j m6429g() {
        if (this.f16339i == null) {
            this.f16339i = new RawResourceDataSource(this.f16331a);
            m6435a(this.f16339i);
        }
        return this.f16339i;
    }

    /* renamed from: h */
    public final AbstractC4625j m6428h() {
        if (this.f16337g == null) {
            try {
                this.f16337g = (AbstractC4625j) Class.forName("e.j.a.a.l0.a.a").getConstructor(new Class[0]).newInstance(new Object[0]);
                m6435a(this.f16337g);
            } catch (ClassNotFoundException unused) {
                C4646o.m6182d("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f16337g == null) {
                this.f16337g = this.f16333c;
            }
        }
        return this.f16337g;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws IOException {
        AbstractC4625j jVar = this.f16340j;
        Assertions.m6345a(jVar);
        return jVar.read(bArr, i, i2);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws IOException {
        Assertions.m6341b(this.f16340j == null);
        String scheme = lVar.f16295a.getScheme();
        if (C4643i0.m6239b(lVar.f16295a)) {
            if (lVar.f16295a.getPath().startsWith("/android_asset/")) {
                this.f16340j = m6433c();
            } else {
                this.f16340j = m6430f();
            }
        } else if ("asset".equals(scheme)) {
            this.f16340j = m6433c();
        } else if ("content".equals(scheme)) {
            this.f16340j = m6432d();
        } else if ("rtmp".equals(scheme)) {
            this.f16340j = m6428h();
        } else if (CacheEntity.DATA.equals(scheme)) {
            this.f16340j = m6431e();
        } else if ("rawresource".equals(scheme)) {
            this.f16340j = m6429g();
        } else {
            this.f16340j = this.f16333c;
        }
        return this.f16340j.mo6398a(lVar);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public Map<String, List<String>> mo6400a() {
        AbstractC4625j jVar = this.f16340j;
        return jVar == null ? Collections.emptyMap() : jVar.mo6400a();
    }

    /* renamed from: a */
    public final void m6435a(AbstractC4625j jVar) {
        for (int i = 0; i < this.f16332b.size(); i++) {
            jVar.mo6399a(this.f16332b.get(i));
        }
    }

    /* renamed from: a */
    public final void m6434a(@Nullable AbstractC4625j jVar, AbstractC4617a0 a0Var) {
        if (jVar != null) {
            jVar.mo6399a(a0Var);
        }
    }
}
