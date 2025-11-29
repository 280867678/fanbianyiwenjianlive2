package p063c.p118i.p182b.p184b;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.o */
/* loaded from: classes.dex */
public abstract class AbstractC2727o<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: a */
    private static final Object[] f12109a = new Object[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.o$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2728a<E> extends AbstractC2729b<E> {

        /* renamed from: a */
        Object[] f12110a;

        /* renamed from: b */
        int f12111b = 0;

        /* renamed from: c */
        boolean f12112c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC2728a(int i) {
            C2699h.m16288b(i, "initialCapacity");
            this.f12110a = new Object[i];
        }

        /* renamed from: c */
        private void m16216c(int i) {
            Object[] objArr = this.f12110a;
            if (objArr.length < i) {
                this.f12110a = Arrays.copyOf(objArr, AbstractC2729b.m16215a(objArr.length, i));
            } else if (!this.f12112c) {
                return;
            } else {
                this.f12110a = (Object[]) objArr.clone();
            }
            this.f12112c = false;
        }

        @CanIgnoreReturnValue
        /* renamed from: b */
        public AbstractC2728a<E> m16217b(E e) {
            C2645g.m16386i(e);
            m16216c(this.f12111b + 1);
            Object[] objArr = this.f12110a;
            int i = this.f12111b;
            this.f12111b = i + 1;
            objArr[i] = e;
            return this;
        }
    }

    /* renamed from: c.i.b.b.o$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2729b<E> {
        AbstractC2729b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static int m16215a(int i, int i2) {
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
    public AbstractC2734q<E> mo16145b() {
        return isEmpty() ? AbstractC2734q.m16199p() : AbstractC2734q.m16206i(toArray());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: c */
    public int mo16147c(Object[] objArr, int i) {
        AbstractC2744s0<E> it = iterator();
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
    public Object[] mo16191d() {
        return null;
    }

    /* renamed from: e */
    int mo16190e() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int mo16189f() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public abstract boolean mo16187g();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public abstract AbstractC2744s0<E> iterator();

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
        return toArray(f12109a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final <T> T[] toArray(T[] tArr) {
        C2645g.m16386i(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] mo16191d = mo16191d();
            if (mo16191d != null) {
                return (T[]) C2712j0.m16242a(mo16191d, mo16189f(), mo16190e(), tArr);
            }
            tArr = (T[]) C2700h0.m16283d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo16147c(tArr, 0);
        return tArr;
    }
}
