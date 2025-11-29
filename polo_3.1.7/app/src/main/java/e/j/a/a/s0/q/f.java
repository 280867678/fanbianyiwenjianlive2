package e.j.a.a.s0.q;

import e.j.a.a.s0.b;
import e.j.a.a.s0.e;
import e.j.a.a.w0.i0;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: TtmlSubtitle.java */
/* loaded from: classes.dex */
public final class f implements e {

    /* renamed from: b  reason: collision with root package name */
    public final b f10531b;

    /* renamed from: c  reason: collision with root package name */
    public final long[] f10532c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, e> f10533d;

    /* renamed from: e  reason: collision with root package name */
    public final Map<String, c> f10534e;

    /* renamed from: f  reason: collision with root package name */
    public final Map<String, String> f10535f;

    public f(b bVar, Map<String, e> map, Map<String, c> map2, Map<String, String> map3) {
        this.f10531b = bVar;
        this.f10534e = map2;
        this.f10535f = map3;
        this.f10533d = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f10532c = bVar.b();
    }

    @Override // e.j.a.a.s0.e
    public int a(long j) {
        int a2 = i0.a(this.f10532c, j, false, false);
        if (a2 < this.f10532c.length) {
            return a2;
        }
        return -1;
    }

    @Override // e.j.a.a.s0.e
    public List<b> b(long j) {
        return this.f10531b.a(j, this.f10533d, this.f10534e, this.f10535f);
    }

    @Override // e.j.a.a.s0.e
    public int a() {
        return this.f10532c.length;
    }

    @Override // e.j.a.a.s0.e
    public long a(int i2) {
        return this.f10532c[i2];
    }
}
