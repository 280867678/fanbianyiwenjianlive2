package p063c.p118i.p182b.p184b;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.b.o */
/* loaded from: classes.dex */
public abstract class AbstractC2709o<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: a */
    private static final Object[] f12103a = new Object[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.o$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2710a<E> extends AbstractC2711b<E> {

        /* renamed from: a */
        Object[] f12104a;

        /* renamed from: b */
        int f12105b = 0;

        /* renamed from: c */
        boolean f12106c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC2710a(int i) {
            C2681h.m13190b(i, "initialCapacity");
            this.f12104a = new Object[i];
        }

        /* renamed from: c */
        private void m13312c(int i) {
            Object[] objArr = this.f12104a;
            if (objArr.length < i) {
                this.f12104a = Arrays.copyOf(objArr, AbstractC2711b.m13314a(objArr.length, i));
            } else if (!this.f12106c) {
                return;
            } else {
                this.f12104a = (Object[]) objArr.clone();
            }
            this.f12106c = false;
        }

        @CanIgnoreReturnValue
        /* renamed from: b */
        public AbstractC2710a<E> mo9727b(E e) {
            C2627g.m13062i(e);
            m13312c(this.f12105b + 1);
            Object[] objArr = this.f12104a;
            int i = this.f12105b;
            this.f12105b = i + 1;
            objArr[i] = e;
            return this;
        }
    }

    /* renamed from: c.i.b.b.o$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2711b<E> {
        AbstractC2711b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static int m13314a(int i, int i2) {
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
    public AbstractC2716q<E> mo9710b() {
        return isEmpty() ? AbstractC2716q.m13328p() : AbstractC2716q.m13323i(toArray());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: c */
    public int mo9682c(Object[] objArr, int i) {
        AbstractC2726s0<E> it = iterator();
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
    public Object[] mo9683d() {
        return null;
    }

    /* renamed from: e */
    int mo9684e() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int mo9685f() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public abstract boolean mo9686g();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public abstract AbstractC2726s0<E> iterator();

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
        return toArray(f12103a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final <T> T[] toArray(T[] tArr) {
        C2627g.m13062i(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] mo9683d = mo9683d();
            if (mo9683d != null) {
                return (T[]) C2694j0.m13240a(mo9683d, mo9685f(), mo9684e(), tArr);
            }
            tArr = (T[]) C2682h0.m13195d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo9682c(tArr, 0);
        return tArr;
    }
}
