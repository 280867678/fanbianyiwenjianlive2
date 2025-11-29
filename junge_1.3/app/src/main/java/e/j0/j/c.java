package e.j0.j;

import d.j.b.d;
import f.h;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final h f3186d;

    /* renamed from: e  reason: collision with root package name */
    public static final h f3187e;

    /* renamed from: f  reason: collision with root package name */
    public static final h f3188f;

    /* renamed from: g  reason: collision with root package name */
    public static final h f3189g;
    public static final h h;
    public static final h i;

    /* renamed from: a  reason: collision with root package name */
    public final int f3190a;

    /* renamed from: b  reason: collision with root package name */
    public final h f3191b;

    /* renamed from: c  reason: collision with root package name */
    public final h f3192c;

    static {
        h.a aVar = h.f3438f;
        f3186d = aVar.b(":");
        f3187e = aVar.b(":status");
        f3188f = aVar.b(":method");
        f3189g = aVar.b(":path");
        h = aVar.b(":scheme");
        i = aVar.b(":authority");
    }

    public c(h hVar, h hVar2) {
        d.d(hVar, "name");
        d.d(hVar2, "value");
        this.f3191b = hVar;
        this.f3192c = hVar2;
        this.f3190a = hVar.c() + 32 + hVar2.c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(h hVar, String str) {
        this(hVar, h.f3438f.b(str));
        d.d(hVar, "name");
        d.d(str, "value");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "name"
            d.j.b.d.d(r2, r0)
            java.lang.String r0 = "value"
            d.j.b.d.d(r3, r0)
            f.h$a r0 = f.h.f3438f
            f.h r2 = r0.b(r2)
            f.h r3 = r0.b(r3)
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.j.c.<init>(java.lang.String, java.lang.String):void");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return d.a(this.f3191b, cVar.f3191b) && d.a(this.f3192c, cVar.f3192c);
    }

    public int hashCode() {
        h hVar = this.f3191b;
        int i2 = 0;
        int hashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        h hVar2 = this.f3192c;
        if (hVar2 != null) {
            i2 = hVar2.hashCode();
        }
        return hashCode + i2;
    }

    public String toString() {
        return this.f3191b.j() + ": " + this.f3192c.j();
    }
}
