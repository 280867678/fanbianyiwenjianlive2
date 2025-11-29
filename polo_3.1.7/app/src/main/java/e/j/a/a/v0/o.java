package e.j.a.a.v0;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.AssetDataSource;
import com.google.android.exoplayer2.upstream.ContentDataSource;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.lzy.okgo.cache.CacheEntity;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: DefaultDataSource.java */
/* loaded from: classes.dex */
public final class o implements j {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10781a;

    /* renamed from: b  reason: collision with root package name */
    public final List<a0> f10782b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final j f10783c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public j f10784d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public j f10785e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public j f10786f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public j f10787g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public j f10788h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public j f10789i;
    @Nullable
    public j j;

    public o(Context context, j jVar) {
        this.f10781a = context.getApplicationContext();
        e.a(jVar);
        this.f10783c = jVar;
    }

    @Override // e.j.a.a.v0.j
    public void a(a0 a0Var) {
        this.f10783c.a(a0Var);
        this.f10782b.add(a0Var);
        a(this.f10784d, a0Var);
        a(this.f10785e, a0Var);
        a(this.f10786f, a0Var);
        a(this.f10787g, a0Var);
        a(this.f10788h, a0Var);
        a(this.f10789i, a0Var);
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        j jVar = this.j;
        if (jVar == null) {
            return null;
        }
        return jVar.b();
    }

    public final j c() {
        if (this.f10785e == null) {
            this.f10785e = new AssetDataSource(this.f10781a);
            a(this.f10785e);
        }
        return this.f10785e;
    }

    @Override // e.j.a.a.v0.j
    public void close() throws IOException {
        j jVar = this.j;
        if (jVar != null) {
            try {
                jVar.close();
            } finally {
                this.j = null;
            }
        }
    }

    public final j d() {
        if (this.f10786f == null) {
            this.f10786f = new ContentDataSource(this.f10781a);
            a(this.f10786f);
        }
        return this.f10786f;
    }

    public final j e() {
        if (this.f10788h == null) {
            this.f10788h = new g();
            a(this.f10788h);
        }
        return this.f10788h;
    }

    public final j f() {
        if (this.f10784d == null) {
            this.f10784d = new FileDataSource();
            a(this.f10784d);
        }
        return this.f10784d;
    }

    public final j g() {
        if (this.f10789i == null) {
            this.f10789i = new RawResourceDataSource(this.f10781a);
            a(this.f10789i);
        }
        return this.f10789i;
    }

    public final j h() {
        if (this.f10787g == null) {
            try {
                this.f10787g = (j) Class.forName("e.j.a.a.l0.a.a").getConstructor(new Class[0]).newInstance(new Object[0]);
                a(this.f10787g);
            } catch (ClassNotFoundException unused) {
                e.j.a.a.w0.o.d("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating RTMP extension", e2);
            }
            if (this.f10787g == null) {
                this.f10787g = this.f10783c;
            }
        }
        return this.f10787g;
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        j jVar = this.j;
        e.a(jVar);
        return jVar.read(bArr, i2, i3);
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws IOException {
        e.b(this.j == null);
        String scheme = lVar.f10750a.getScheme();
        if (i0.b(lVar.f10750a)) {
            if (lVar.f10750a.getPath().startsWith("/android_asset/")) {
                this.j = c();
            } else {
                this.j = f();
            }
        } else if ("asset".equals(scheme)) {
            this.j = c();
        } else if ("content".equals(scheme)) {
            this.j = d();
        } else if ("rtmp".equals(scheme)) {
            this.j = h();
        } else if (CacheEntity.DATA.equals(scheme)) {
            this.j = e();
        } else if ("rawresource".equals(scheme)) {
            this.j = g();
        } else {
            this.j = this.f10783c;
        }
        return this.j.a(lVar);
    }

    @Override // e.j.a.a.v0.j
    public Map<String, List<String>> a() {
        j jVar = this.j;
        return jVar == null ? Collections.emptyMap() : jVar.a();
    }

    public final void a(j jVar) {
        for (int i2 = 0; i2 < this.f10782b.size(); i2++) {
            jVar.a(this.f10782b.get(i2));
        }
    }

    public final void a(@Nullable j jVar, a0 a0Var) {
        if (jVar != null) {
            jVar.a(a0Var);
        }
    }
}
