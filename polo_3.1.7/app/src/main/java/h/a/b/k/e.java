package h.a.b.k;

import java.util.List;

/* compiled from: Query.java */
/* loaded from: classes2.dex */
public class e<T> extends c<T> {

    /* compiled from: Query.java */
    /* loaded from: classes2.dex */
    public static final class b<T2> extends h.a.b.k.b<T2, e<T2>> {

        /* renamed from: e  reason: collision with root package name */
        public final int f14772e;

        /* renamed from: f  reason: collision with root package name */
        public final int f14773f;

        public b(h.a.b.a<T2, ?> aVar, String str, String[] strArr, int i2, int i3) {
            super(aVar, str, strArr);
            this.f14772e = i2;
            this.f14773f = i3;
        }

        @Override // h.a.b.k.b
        public e<T2> a() {
            return new e<>(this, this.f14763b, this.f14762a, (String[]) this.f14764c.clone(), this.f14772e, this.f14773f);
        }
    }

    public static <T2> e<T2> a(h.a.b.a<T2, ?> aVar, String str, Object[] objArr, int i2, int i3) {
        return new b(aVar, str, h.a.b.k.a.a(objArr), i2, i3).b();
    }

    public List<T> b() {
        a();
        return this.f14758b.a(this.f14757a.c().a(this.f14759c, this.f14760d));
    }

    public e(b<T> bVar, h.a.b.a<T, ?> aVar, String str, String[] strArr, int i2, int i3) {
        super(aVar, str, strArr, i2, i3);
    }
}
