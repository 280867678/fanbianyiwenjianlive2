package b.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: ArraySet.java */
/* loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {
    @Nullable
    private static Object[] A0 = null;
    private static int B0 = 0;
    private static final boolean s0 = false;
    private static final String t0 = "ArraySet";
    private static final int[] u0 = new int[0];
    private static final Object[] v0 = new Object[0];
    private static final int w0 = 4;
    private static final int x0 = 10;
    @Nullable
    private static Object[] y0;
    private static int z0;
    private int[] o0;
    Object[] p0;
    int q0;
    private h<E, E> r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ArraySet.java */
    /* loaded from: classes.dex */
    public class a extends h<E, E> {
        a() {
        }

        @Override // b.b.h
        protected Object a(int i, int i2) {
            return b.this.p0[i];
        }

        @Override // b.b.h
        protected int b(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // b.b.h
        protected int c() {
            return b.this.q0;
        }

        @Override // b.b.h
        protected int a(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // b.b.h
        protected Map<E, E> b() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // b.b.h
        protected void a(E e, E e2) {
            b.this.add(e);
        }

        @Override // b.b.h
        protected E a(int i, E e) {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // b.b.h
        protected void a(int i) {
            b.this.b(i);
        }

        @Override // b.b.h
        protected void a() {
            b.this.clear();
        }
    }

    public b() {
        this(0);
    }

    private int a(Object obj, int i) {
        int i2 = this.q0;
        if (i2 == 0) {
            return -1;
        }
        int a2 = e.a(this.o0, i2, i);
        if (a2 < 0 || obj.equals(this.p0[a2])) {
            return a2;
        }
        int i3 = a2 + 1;
        while (i3 < i2 && this.o0[i3] == i) {
            if (obj.equals(this.p0[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a2 - 1; i4 >= 0 && this.o0[i4] == i; i4--) {
            if (obj.equals(this.p0[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    private int b() {
        int i = this.q0;
        if (i == 0) {
            return -1;
        }
        int a2 = e.a(this.o0, i, 0);
        if (a2 < 0 || this.p0[a2] == null) {
            return a2;
        }
        int i2 = a2 + 1;
        while (i2 < i && this.o0[i2] == 0) {
            if (this.p0[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a2 - 1; i3 >= 0 && this.o0[i3] == 0; i3--) {
            if (this.p0[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private void d(int i) {
        if (i == 8) {
            synchronized (b.class) {
                if (A0 != null) {
                    Object[] objArr = A0;
                    this.p0 = objArr;
                    A0 = (Object[]) objArr[0];
                    this.o0 = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    B0--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (b.class) {
                if (y0 != null) {
                    Object[] objArr2 = y0;
                    this.p0 = objArr2;
                    y0 = (Object[]) objArr2[0];
                    this.o0 = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    z0--;
                    return;
                }
            }
        }
        this.o0 = new int[i];
        this.p0 = new Object[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(@Nullable E e) {
        int i;
        int i2;
        if (e == null) {
            i2 = b();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            i2 = a(e, hashCode);
        }
        if (i2 >= 0) {
            return false;
        }
        int i3 = ~i2;
        int i4 = this.q0;
        if (i4 >= this.o0.length) {
            int i5 = 4;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i5 = 8;
            }
            int[] iArr = this.o0;
            Object[] objArr = this.p0;
            d(i5);
            int[] iArr2 = this.o0;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.p0, 0, objArr.length);
            }
            a(iArr, objArr, this.q0);
        }
        int i6 = this.q0;
        if (i3 < i6) {
            int[] iArr3 = this.o0;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.p0;
            System.arraycopy(objArr2, i3, objArr2, i7, this.q0 - i3);
        }
        this.o0[i3] = i;
        this.p0[i3] = e;
        this.q0++;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@NonNull Collection<? extends E> collection) {
        a(this.q0 + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    @Nullable
    public E c(int i) {
        return (E) this.p0[i];
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.q0;
        if (i != 0) {
            a(this.o0, this.p0, i);
            this.o0 = u0;
            this.p0 = v0;
            this.q0 = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(@Nullable Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.q0; i++) {
                try {
                    if (!set.contains(c(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.o0;
        int i = this.q0;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public int indexOf(@Nullable Object obj) {
        return obj == null ? b() : a(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.q0 <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return a().e().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(@Nullable Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        b(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@NonNull Collection<?> collection) {
        boolean z = false;
        for (int i = this.q0 - 1; i >= 0; i--) {
            if (!collection.contains(this.p0[i])) {
                b(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.q0;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public Object[] toArray() {
        int i = this.q0;
        Object[] objArr = new Object[i];
        System.arraycopy(this.p0, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.q0 * 14);
        sb.append('{');
        for (int i = 0; i < this.q0; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E c2 = c(i);
            if (c2 != this) {
                sb.append(c2);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public b(int i) {
        if (i == 0) {
            this.o0 = u0;
            this.p0 = v0;
        } else {
            d(i);
        }
        this.q0 = 0;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public <T> T[] toArray(@NonNull T[] tArr) {
        if (tArr.length < this.q0) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.q0));
        }
        System.arraycopy(this.p0, 0, tArr, 0, this.q0);
        int length = tArr.length;
        int i = this.q0;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@Nullable b<E> bVar) {
        this();
        if (bVar != 0) {
            a(bVar);
        }
    }

    private static void a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (B0 < 10) {
                    objArr[0] = A0;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    A0 = objArr;
                    B0++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (b.class) {
                if (z0 < 10) {
                    objArr[0] = y0;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    y0 = objArr;
                    z0++;
                }
            }
        }
    }

    public E b(int i) {
        Object[] objArr = this.p0;
        E e = (E) objArr[i];
        int i2 = this.q0;
        if (i2 <= 1) {
            a(this.o0, objArr, i2);
            this.o0 = u0;
            this.p0 = v0;
            this.q0 = 0;
        } else {
            int[] iArr = this.o0;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                this.q0--;
                int i4 = this.q0;
                if (i < i4) {
                    int[] iArr2 = this.o0;
                    int i5 = i + 1;
                    System.arraycopy(iArr2, i5, iArr2, i, i4 - i);
                    Object[] objArr2 = this.p0;
                    System.arraycopy(objArr2, i5, objArr2, i, this.q0 - i);
                }
                this.p0[this.q0] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                int[] iArr3 = this.o0;
                Object[] objArr3 = this.p0;
                d(i3);
                this.q0--;
                if (i > 0) {
                    System.arraycopy(iArr3, 0, this.o0, 0, i);
                    System.arraycopy(objArr3, 0, this.p0, 0, i);
                }
                int i6 = this.q0;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr3, i7, this.o0, i, i6 - i);
                    System.arraycopy(objArr3, i7, this.p0, i, this.q0 - i);
                }
            }
        }
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@Nullable Collection<E> collection) {
        this();
        if (collection != 0) {
            addAll(collection);
        }
    }

    public void a(int i) {
        int[] iArr = this.o0;
        if (iArr.length < i) {
            Object[] objArr = this.p0;
            d(i);
            int i2 = this.q0;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.o0, 0, i2);
                System.arraycopy(objArr, 0, this.p0, 0, this.q0);
            }
            a(iArr, objArr, this.q0);
        }
    }

    public boolean b(@NonNull b<? extends E> bVar) {
        int i = bVar.q0;
        int i2 = this.q0;
        for (int i3 = 0; i3 < i; i3++) {
            remove(bVar.c(i3));
        }
        return i2 != this.q0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@NonNull b<? extends E> bVar) {
        int i = bVar.q0;
        a(this.q0 + i);
        if (this.q0 != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                add(bVar.c(i2));
            }
        } else if (i > 0) {
            System.arraycopy(bVar.o0, 0, this.o0, 0, i);
            System.arraycopy(bVar.p0, 0, this.p0, 0, i);
            this.q0 = i;
        }
    }

    private h<E, E> a() {
        if (this.r0 == null) {
            this.r0 = new a();
        }
        return this.r0;
    }
}
