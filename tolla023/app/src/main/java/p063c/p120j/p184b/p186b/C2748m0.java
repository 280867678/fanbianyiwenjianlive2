package p063c.p120j.p184b.p186b;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.m0 */
/* loaded from: classes.dex */
public final class C2748m0<E> extends AbstractC2774u<E> {

    /* renamed from: c */
    static final C2748m0<Object> f12130c = new C2748m0<>(new Object[0], 0, null, 0, 0);

    /* renamed from: d */
    final transient Object[] f12131d;

    /* renamed from: e */
    final transient Object[] f12132e;

    /* renamed from: f */
    private final transient int f12133f;

    /* renamed from: g */
    private final transient int f12134g;

    /* renamed from: h */
    private final transient int f12135h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2748m0(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f12131d = objArr;
        this.f12132e = objArr2;
        this.f12133f = i2;
        this.f12134g = i;
        this.f12135h = i3;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: c */
    int mo17154c(Object[] objArr, int i) {
        System.arraycopy(this.f12131d, 0, objArr, i, this.f12135h);
        return i + this.f12135h;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.f12132e;
        if (obj == null || objArr == null) {
            return false;
        }
        int m17226c = C2749n.m17226c(obj);
        while (true) {
            int i = m17226c & this.f12133f;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            m17226c = i + 1;
        }
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: d */
    Object[] mo17198d() {
        return this.f12131d;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: e */
    int mo17197e() {
        return this.f12135h;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: f */
    int mo17196f() {
        return 0;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: g */
    boolean mo17194g() {
        return false;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2774u, p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public AbstractC2768s0<E> iterator() {
        return mo17152b().iterator();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2774u, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f12134g;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2774u
    /* renamed from: l */
    AbstractC2758q<E> mo17148l() {
        return AbstractC2758q.m17212j(this.f12131d, this.f12135h);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2774u
    /* renamed from: m */
    boolean mo17147m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f12135h;
    }
}
