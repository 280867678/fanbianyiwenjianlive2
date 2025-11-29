package p063c.p118i.p182b.p184b;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.m0 */
/* loaded from: classes.dex */
public final class C2724m0<E> extends AbstractC2750u<E> {

    /* renamed from: c */
    static final C2724m0<Object> f12102c = new C2724m0<>(new Object[0], 0, null, 0, 0);

    /* renamed from: d */
    final transient Object[] f12103d;

    /* renamed from: e */
    final transient Object[] f12104e;

    /* renamed from: f */
    private final transient int f12105f;

    /* renamed from: g */
    private final transient int f12106g;

    /* renamed from: h */
    private final transient int f12107h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2724m0(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f12103d = objArr;
        this.f12104e = objArr2;
        this.f12105f = i2;
        this.f12106g = i;
        this.f12107h = i3;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: c */
    int mo16147c(Object[] objArr, int i) {
        System.arraycopy(this.f12103d, 0, objArr, i, this.f12107h);
        return i + this.f12107h;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.f12104e;
        if (obj == null || objArr == null) {
            return false;
        }
        int m16219c = C2725n.m16219c(obj);
        while (true) {
            int i = m16219c & this.f12105f;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            m16219c = i + 1;
        }
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: d */
    Object[] mo16191d() {
        return this.f12103d;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: e */
    int mo16190e() {
        return this.f12107h;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: f */
    int mo16189f() {
        return 0;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: g */
    boolean mo16187g() {
        return false;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2750u, p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public AbstractC2744s0<E> iterator() {
        return mo16145b().iterator();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2750u, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f12106g;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2750u
    /* renamed from: l */
    AbstractC2734q<E> mo16141l() {
        return AbstractC2734q.m16205j(this.f12103d, this.f12107h);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2750u
    /* renamed from: m */
    boolean mo16140m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f12107h;
    }
}
