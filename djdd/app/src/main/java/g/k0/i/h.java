package g.k0.i;

import g.f0;
import g.x;
import h.e;
import javax.annotation.Nullable;

/* compiled from: RealResponseBody.java */
/* loaded from: classes.dex */
public final class h extends f0 {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f12025b;

    /* renamed from: c  reason: collision with root package name */
    private final long f12026c;

    /* renamed from: d  reason: collision with root package name */
    private final e f12027d;

    public h(@Nullable String str, long j2, e eVar) {
        this.f12025b = str;
        this.f12026c = j2;
        this.f12027d = eVar;
    }

    @Override // g.f0
    public long C() {
        return this.f12026c;
    }

    @Override // g.f0
    public x D() {
        String str = this.f12025b;
        if (str != null) {
            return x.b(str);
        }
        return null;
    }

    @Override // g.f0
    public e E() {
        return this.f12027d;
    }
}
