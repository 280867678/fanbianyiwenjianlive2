package p063c.p120j.p184b.p186b;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.o */
/* loaded from: classes.dex */
public abstract class AbstractC2751o<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: a */
    private static final Object[] f12137a = new Object[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.b.b.o$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2752a<E> extends AbstractC2753b<E> {

        /* renamed from: a */
        Object[] f12138a;

        /* renamed from: b */
        int f12139b = 0;

        /* renamed from: c */
        boolean f12140c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC2752a(int i) {
            C2723h.m17295b(i, "initialCapacity");
            this.f12138a = new Object[i];
        }

        /* renamed from: c */
        private void m17223c(int i) {
            Object[] objArr = this.f12138a;
            if (objArr.length < i) {
                this.f12138a = Arrays.copyOf(objArr, AbstractC2753b.m17222a(objArr.length, i));
            } else if (!this.f12140c) {
                return;
            } else {
                this.f12138a = (Object[]) objArr.clone();
            }
            this.f12140c = false;
        }

        @CanIgnoreReturnValue
        /* renamed from: b */
        public AbstractC2752a<E> m17224b(E e) {
            C2669g.m17393i(e);
            m17223c(this.f12139b + 1);
            Object[] objArr = this.f12138a;
            int i = this.f12139b;
            this.f12139b = i + 1;
            objArr[i] = e;
            return this;
        }
    }

    /* renamed from: c.j.b.b.o$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2753b<E> {
        AbstractC2753b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static int m17222a(int i, int i2) {
            if (i2 >= 0) {
                int i3 = i + (i >> 1) + 1;
                if (i3 < i2) {
                    i3 = Integer.highestOneBit(i2 - 1) << 1;
                }
                return i3 < 0 ? SubsamplingScaleImageView.TILE_SIZE_AUTO : i3;
            }
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public AbstractC2758q<E> mo17152b() {
        return isEmpty() ? AbstractC2758q.m17206p() : AbstractC2758q.m17213i(toArray());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: c */
    public int mo17154c(Object[] objArr, int i) {
        AbstractC2768s0<E> it = iterator();
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(@NullableDecl Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Object[] mo17198d() {
        return null;
    }

    /* renamed from: e */
    int mo17197e() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int mo17196f() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public abstract boolean mo17194g();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public abstract AbstractC2768s0<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f12137a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final <T> T[] toArray(T[] tArr) {
        C2669g.m17393i(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] mo17198d = mo17198d();
            if (mo17198d != null) {
                return (T[]) C2736j0.m17249a(mo17198d, mo17196f(), mo17197e(), tArr);
            }
            tArr = (T[]) C2724h0.m17290d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo17154c(tArr, 0);
        return tArr;
    }
}
