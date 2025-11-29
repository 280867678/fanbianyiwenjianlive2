package p063c.p118i.p182b.p184b;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.m0 */
/* loaded from: classes.dex */
public final class C2706m0<E> extends AbstractC2732u<E> {

    /* renamed from: c */
    static final C2706m0<Object> f12096c = new C2706m0<>(new Object[0], 0, null, 0, 0);

    /* renamed from: d */
    final transient Object[] f12097d;

    /* renamed from: e */
    final transient Object[] f12098e;

    /* renamed from: f */
    private final transient int f12099f;

    /* renamed from: g */
    private final transient int f12100g;

    /* renamed from: h */
    private final transient int f12101h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2706m0(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f12097d = objArr;
        this.f12098e = objArr2;
        this.f12099f = i2;
        this.f12100g = i;
        this.f12101h = i3;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: c */
    int mo9682c(Object[] objArr, int i) {
        System.arraycopy(this.f12097d, 0, objArr, i, this.f12101h);
        return i + this.f12101h;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.f12098e;
        if (obj == null || objArr == null) {
            return false;
        }
        int m13302c = C2707n.m13302c(obj);
        while (true) {
            int i = m13302c & this.f12099f;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            m13302c = i + 1;
        }
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: d */
    Object[] mo9683d() {
        return this.f12097d;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: e */
    int mo9684e() {
        return this.f12101h;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: f */
    int mo9685f() {
        return 0;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: g */
    boolean mo9686g() {
        return false;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2732u, p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public AbstractC2726s0<E> iterator() {
        return mo9710b().iterator();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2732u, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f12100g;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2732u
    /* renamed from: l */
    AbstractC2716q<E> mo9705l() {
        return AbstractC2716q.m13324j(this.f12097d, this.f12101h);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2732u
    /* renamed from: m */
    boolean mo9715m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f12101h;
    }
}
