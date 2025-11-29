package e.j0.h;

import d.j.b.d;
import e.g0;
import e.z;
import f.g;

/* loaded from: classes.dex */
public final class h extends g0 {

    /* renamed from: c  reason: collision with root package name */
    public final String f3149c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3150d;

    /* renamed from: e  reason: collision with root package name */
    public final g f3151e;

    public h(String str, long j, g gVar) {
        d.d(gVar, "source");
        this.f3149c = str;
        this.f3150d = j;
        this.f3151e = gVar;
    }

    @Override // e.g0
    public z A() {
        String str = this.f3149c;
        if (str == null) {
            return null;
        }
        z zVar = z.f3422e;
        d.d(str, "$this$toMediaTypeOrNull");
        try {
            return z.a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // e.g0
    public g B() {
        return this.f3151e;
    }

    @Override // e.g0
    public long z() {
        return this.f3150d;
    }
}
