package g.j;

import g.i.b.b;

/* compiled from: Ranges.kt */
/* loaded from: classes2.dex */
public final class j extends h implements g<Integer> {

    /* renamed from: g  reason: collision with root package name */
    public static final a f14618g = new a(null);

    /* renamed from: f  reason: collision with root package name */
    public static final j f14617f = new j(1, 0);

    /* compiled from: Ranges.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final j a() {
            return j.f14617f;
        }

        public /* synthetic */ a(b bVar) {
            this();
        }
    }

    public j(int i2, int i3) {
        super(i2, i3, 1);
    }

    public Integer d() {
        return Integer.valueOf(b());
    }

    public Integer e() {
        return Integer.valueOf(a());
    }

    @Override // g.j.h
    public boolean equals(Object obj) {
        if (obj instanceof j) {
            if (!isEmpty() || !((j) obj).isEmpty()) {
                j jVar = (j) obj;
                if (!(a() == jVar.a() && b() == jVar.b())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // g.j.h
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + b();
    }

    @Override // g.j.h
    public boolean isEmpty() {
        return a() > b();
    }

    @Override // g.j.h
    public String toString() {
        return a() + ".." + b();
    }
}
