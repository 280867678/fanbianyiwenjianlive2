package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* renamed from: androidx.recyclerview.widget.ac */
/* loaded from: classes.dex */
public class SortedList<T> {

    /* renamed from: a */
    public static final int f6380a = -1;

    /* renamed from: c */
    private static final int f6381c = 10;

    /* renamed from: d */
    private static final int f6382d = 10;

    /* renamed from: e */
    private static final int f6383e = 1;

    /* renamed from: f */
    private static final int f6384f = 2;

    /* renamed from: g */
    private static final int f6385g = 4;

    /* renamed from: b */
    T[] f6386b;

    /* renamed from: h */
    private T[] f6387h;

    /* renamed from: i */
    private int f6388i;

    /* renamed from: j */
    private int f6389j;

    /* renamed from: k */
    private int f6390k;

    /* renamed from: l */
    private AbstractC0845b f6391l;

    /* renamed from: m */
    private C0844a f6392m;

    /* renamed from: n */
    private int f6393n;

    /* renamed from: o */
    private final Class<T> f6394o;

    public SortedList(@NonNull Class<T> cls, @NonNull AbstractC0845b<T> bVar) {
        this(cls, bVar, 10);
    }

    public SortedList(@NonNull Class<T> cls, @NonNull AbstractC0845b<T> bVar, int i) {
        this.f6394o = cls;
        this.f6386b = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        this.f6391l = bVar;
        this.f6393n = 0;
    }

    /* renamed from: a */
    public int m32342a() {
        return this.f6393n;
    }

    /* renamed from: a */
    public int m32338a(T t) {
        m32312f();
        return m32336a((SortedList<T>) t, true);
    }

    /* renamed from: a */
    public void m32330a(@NonNull T[] tArr, boolean z) {
        m32312f();
        if (tArr.length != 0) {
            if (z) {
                m32318c((Object[]) tArr);
            } else {
                m32318c((Object[]) m32311f(tArr));
            }
        }
    }

    /* renamed from: a */
    public void m32332a(@NonNull T... tArr) {
        m32330a((Object[]) tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m32333a(@NonNull Collection<T> collection) {
        m32330a(collection.toArray((Object[]) Array.newInstance((Class<?>) this.f6394o, collection.size())), true);
    }

    /* renamed from: b */
    public void m32322b(@NonNull T[] tArr, boolean z) {
        m32312f();
        if (z) {
            m32315d((Object[]) tArr);
        } else {
            m32315d((Object[]) m32311f(tArr));
        }
    }

    /* renamed from: b */
    public void m32323b(@NonNull T... tArr) {
        m32322b((Object[]) tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m32324b(@NonNull Collection<T> collection) {
        m32322b(collection.toArray((Object[]) Array.newInstance((Class<?>) this.f6394o, collection.size())), true);
    }

    /* renamed from: c */
    private void m32318c(T[] tArr) {
        if (tArr.length >= 1) {
            int e = m32313e(tArr);
            if (this.f6393n == 0) {
                this.f6386b = tArr;
                this.f6393n = e;
                this.f6391l.mo32017a(0, e);
                return;
            }
            m32331a(tArr, e);
        }
    }

    /* renamed from: d */
    private void m32315d(@NonNull T[] tArr) {
        boolean z = !(this.f6391l instanceof C0844a);
        if (z) {
            m32329b();
        }
        this.f6388i = 0;
        this.f6389j = this.f6393n;
        this.f6387h = this.f6386b;
        this.f6390k = 0;
        int e = m32313e(tArr);
        this.f6386b = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f6394o, e));
        while (true) {
            if (this.f6390k >= e && this.f6388i >= this.f6389j) {
                break;
            }
            int i = this.f6388i;
            int i2 = this.f6389j;
            if (i >= i2) {
                int i3 = this.f6390k;
                int i4 = e - i3;
                System.arraycopy(tArr, i3, this.f6386b, i3, i4);
                this.f6390k += i4;
                this.f6393n += i4;
                this.f6391l.mo32017a(i3, i4);
                break;
            }
            int i5 = this.f6390k;
            if (i5 >= e) {
                int i6 = i2 - i;
                this.f6393n -= i6;
                this.f6391l.mo32015b(i5, i6);
                break;
            }
            T t = this.f6387h[i];
            T t2 = tArr[i5];
            int compare = this.f6391l.compare(t, t2);
            if (compare < 0) {
                m32314e();
            } else if (compare > 0) {
                m32316d((SortedList<T>) t2);
            } else if (!this.f6391l.mo32308b(t, t2)) {
                m32314e();
                m32316d((SortedList<T>) t2);
            } else {
                T[] tArr2 = this.f6386b;
                int i7 = this.f6390k;
                tArr2[i7] = t2;
                this.f6388i++;
                this.f6390k = i7 + 1;
                if (!this.f6391l.mo32309a(t, t2)) {
                    AbstractC0845b bVar = this.f6391l;
                    bVar.mo32016a(this.f6390k - 1, 1, bVar.mo32307c(t, t2));
                }
            }
        }
        this.f6387h = null;
        if (z) {
            m32321c();
        }
    }

    /* renamed from: d */
    private void m32316d(T t) {
        T[] tArr = this.f6386b;
        int i = this.f6390k;
        tArr[i] = t;
        this.f6390k = i + 1;
        this.f6393n++;
        this.f6391l.mo32017a(this.f6390k - 1, 1);
    }

    /* renamed from: e */
    private void m32314e() {
        this.f6393n--;
        this.f6388i++;
        this.f6391l.mo32015b(this.f6390k, 1);
    }

    /* renamed from: e */
    private int m32313e(@NonNull T[] tArr) {
        if (tArr.length == 0) {
            return 0;
        }
        Arrays.sort(tArr, this.f6391l);
        int i = 1;
        int i2 = 0;
        for (int i3 = 1; i3 < tArr.length; i3++) {
            T t = tArr[i3];
            if (this.f6391l.compare(tArr[i2], t) == 0) {
                int a = m32335a((SortedList<T>) t, (SortedList<T>[]) tArr, i2, i);
                if (a != -1) {
                    tArr[a] = t;
                } else {
                    if (i != i3) {
                        tArr[i] = t;
                    }
                    i++;
                }
            } else {
                if (i != i3) {
                    tArr[i] = t;
                }
                i++;
                i2 = i;
            }
        }
        return i;
    }

    /* renamed from: a */
    private int m32335a(T t, T[] tArr, int i, int i2) {
        while (i < i2) {
            if (this.f6391l.mo32308b(tArr[i], t)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: a */
    private void m32331a(T[] tArr, int i) {
        int i2 = 0;
        boolean z = !(this.f6391l instanceof C0844a);
        if (z) {
            m32329b();
        }
        this.f6387h = this.f6386b;
        this.f6388i = 0;
        int i3 = this.f6393n;
        this.f6389j = i3;
        this.f6386b = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f6394o, i3 + i + 10));
        this.f6390k = 0;
        while (true) {
            if (this.f6388i >= this.f6389j && i2 >= i) {
                break;
            }
            int i4 = this.f6388i;
            int i5 = this.f6389j;
            if (i4 == i5) {
                int i6 = i - i2;
                System.arraycopy(tArr, i2, this.f6386b, this.f6390k, i6);
                this.f6390k += i6;
                this.f6393n += i6;
                this.f6391l.mo32017a(this.f6390k - i6, i6);
                break;
            } else if (i2 == i) {
                int i7 = i5 - i4;
                System.arraycopy(this.f6387h, i4, this.f6386b, this.f6390k, i7);
                this.f6390k += i7;
                break;
            } else {
                T t = this.f6387h[i4];
                T t2 = tArr[i2];
                int compare = this.f6391l.compare(t, t2);
                if (compare > 0) {
                    T[] tArr2 = this.f6386b;
                    int i8 = this.f6390k;
                    this.f6390k = i8 + 1;
                    tArr2[i8] = t2;
                    this.f6393n++;
                    i2++;
                    this.f6391l.mo32017a(this.f6390k - 1, 1);
                } else if (compare != 0 || !this.f6391l.mo32308b(t, t2)) {
                    T[] tArr3 = this.f6386b;
                    int i9 = this.f6390k;
                    this.f6390k = i9 + 1;
                    tArr3[i9] = t;
                    this.f6388i++;
                } else {
                    T[] tArr4 = this.f6386b;
                    int i10 = this.f6390k;
                    this.f6390k = i10 + 1;
                    tArr4[i10] = t2;
                    i2++;
                    this.f6388i++;
                    if (!this.f6391l.mo32309a(t, t2)) {
                        AbstractC0845b bVar = this.f6391l;
                        bVar.mo32016a(this.f6390k - 1, 1, bVar.mo32307c(t, t2));
                    }
                }
            }
        }
        this.f6387h = null;
        if (z) {
            m32321c();
        }
    }

    /* renamed from: f */
    private void m32312f() {
        if (this.f6387h != null) {
            throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
        }
    }

    /* renamed from: b */
    public void m32329b() {
        m32312f();
        AbstractC0845b bVar = this.f6391l;
        if (!(bVar instanceof C0844a)) {
            if (this.f6392m == null) {
                this.f6392m = new C0844a(bVar);
            }
            this.f6391l = this.f6392m;
        }
    }

    /* renamed from: c */
    public void m32321c() {
        m32312f();
        AbstractC0845b bVar = this.f6391l;
        if (bVar instanceof C0844a) {
            ((C0844a) bVar).m32310a();
        }
        AbstractC0845b bVar2 = this.f6391l;
        C0844a aVar = this.f6392m;
        if (bVar2 == aVar) {
            this.f6391l = aVar.f6395a;
        }
    }

    /* renamed from: a */
    private int m32336a(T t, boolean z) {
        int a = m32334a(t, this.f6386b, 0, this.f6393n, 1);
        if (a == -1) {
            a = 0;
        } else if (a < this.f6393n) {
            T t2 = this.f6386b[a];
            if (this.f6391l.mo32308b(t2, t)) {
                if (this.f6391l.mo32309a(t2, t)) {
                    this.f6386b[a] = t;
                    return a;
                }
                this.f6386b[a] = t;
                AbstractC0845b bVar = this.f6391l;
                bVar.mo32016a(a, 1, bVar.mo32307c(t2, t));
                return a;
            }
        }
        m32327b(a, (int) t);
        if (z) {
            this.f6391l.mo32017a(a, 1);
        }
        return a;
    }

    /* renamed from: b */
    public boolean m32326b(T t) {
        m32312f();
        return m32325b((SortedList<T>) t, true);
    }

    /* renamed from: a */
    public T m32341a(int i) {
        m32312f();
        T c = m32320c(i);
        m32339a(i, true);
        return c;
    }

    /* renamed from: b */
    private boolean m32325b(T t, boolean z) {
        int a = m32334a(t, this.f6386b, 0, this.f6393n, 2);
        if (a == -1) {
            return false;
        }
        m32339a(a, z);
        return true;
    }

    /* renamed from: a */
    private void m32339a(int i, boolean z) {
        T[] tArr = this.f6386b;
        System.arraycopy(tArr, i + 1, tArr, i, (this.f6393n - i) - 1);
        this.f6393n--;
        this.f6386b[this.f6393n] = null;
        if (z) {
            this.f6391l.mo32015b(i, 1);
        }
    }

    /* renamed from: a */
    public void m32340a(int i, T t) {
        m32312f();
        T c = m32320c(i);
        boolean z = c == t || !this.f6391l.mo32309a(c, t);
        if (c == t || this.f6391l.compare(c, t) != 0) {
            if (z) {
                AbstractC0845b bVar = this.f6391l;
                bVar.mo32016a(i, 1, bVar.mo32307c(c, t));
            }
            m32339a(i, false);
            int a = m32336a((SortedList<T>) t, false);
            if (i != a) {
                this.f6391l.mo32014c(i, a);
                return;
            }
            return;
        }
        this.f6386b[i] = t;
        if (z) {
            AbstractC0845b bVar2 = this.f6391l;
            bVar2.mo32016a(i, 1, bVar2.mo32307c(c, t));
        }
    }

    /* renamed from: b */
    public void m32328b(int i) {
        m32312f();
        T c = m32320c(i);
        m32339a(i, false);
        int a = m32336a((SortedList<T>) c, false);
        if (i != a) {
            this.f6391l.mo32014c(i, a);
        }
    }

    /* renamed from: c */
    public T m32320c(int i) throws IndexOutOfBoundsException {
        int i2;
        if (i >= this.f6393n || i < 0) {
            throw new IndexOutOfBoundsException("Asked to get item at " + i + " but size is " + this.f6393n);
        }
        T[] tArr = this.f6387h;
        if (tArr == null || i < (i2 = this.f6390k)) {
            return this.f6386b[i];
        }
        return tArr[(i - i2) + this.f6388i];
    }

    /* renamed from: c */
    public int m32319c(T t) {
        if (this.f6387h == null) {
            return m32334a(t, this.f6386b, 0, this.f6393n, 4);
        }
        int a = m32334a(t, this.f6386b, 0, this.f6390k, 4);
        if (a != -1) {
            return a;
        }
        int a2 = m32334a(t, this.f6387h, this.f6388i, this.f6389j, 4);
        if (a2 != -1) {
            return (a2 - this.f6388i) + this.f6390k;
        }
        return -1;
    }

    /* renamed from: a */
    private int m32334a(T t, T[] tArr, int i, int i2, int i3) {
        while (i < i2) {
            int i4 = (i + i2) / 2;
            T t2 = tArr[i4];
            int compare = this.f6391l.compare(t2, t);
            if (compare < 0) {
                i = i4 + 1;
            } else if (compare != 0) {
                i2 = i4;
            } else if (this.f6391l.mo32308b(t2, t)) {
                return i4;
            } else {
                int a = m32337a((SortedList<T>) t, i4, i, i2);
                return (i3 == 1 && a == -1) ? i4 : a;
            }
        }
        if (i3 == 1) {
            return i;
        }
        return -1;
    }

    /* renamed from: a */
    private int m32337a(T t, int i, int i2, int i3) {
        T t2;
        for (int i4 = i - 1; i4 >= i2; i4--) {
            T t3 = this.f6386b[i4];
            if (this.f6391l.compare(t3, t) != 0) {
                break;
            } else if (this.f6391l.mo32308b(t3, t)) {
                return i4;
            }
        }
        do {
            i++;
            if (i >= i3) {
                return -1;
            }
            t2 = this.f6386b[i];
            if (this.f6391l.compare(t2, t) != 0) {
                return -1;
            }
        } while (!this.f6391l.mo32308b(t2, t));
        return i;
    }

    /* renamed from: b */
    private void m32327b(int i, T t) {
        int i2 = this.f6393n;
        if (i <= i2) {
            T[] tArr = this.f6386b;
            if (i2 == tArr.length) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f6394o, tArr.length + 10));
                System.arraycopy(this.f6386b, 0, tArr2, 0, i);
                tArr2[i] = t;
                System.arraycopy(this.f6386b, i, tArr2, i + 1, this.f6393n - i);
                this.f6386b = tArr2;
            } else {
                System.arraycopy(tArr, i, tArr, i + 1, i2 - i);
                this.f6386b[i] = t;
            }
            this.f6393n++;
            return;
        }
        throw new IndexOutOfBoundsException("cannot add item to " + i + " because size is " + this.f6393n);
    }

    /* renamed from: f */
    private T[] m32311f(T[] tArr) {
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f6394o, tArr.length));
        System.arraycopy(tArr, 0, tArr2, 0, tArr.length);
        return tArr2;
    }

    /* renamed from: d */
    public void m32317d() {
        m32312f();
        int i = this.f6393n;
        if (i != 0) {
            Arrays.fill(this.f6386b, 0, i, (Object) null);
            this.f6393n = 0;
            this.f6391l.mo32015b(0, i);
        }
    }

    /* compiled from: SortedList.java */
    /* renamed from: androidx.recyclerview.widget.ac$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0845b<T2> implements ListUpdateCallback, Comparator<T2> {
        /* renamed from: a */
        public abstract boolean mo32309a(T2 t2, T2 t22);

        /* renamed from: b */
        public abstract boolean mo32308b(T2 t2, T2 t22);

        @Nullable
        /* renamed from: c */
        public Object mo32307c(T2 t2, T2 t22) {
            return null;
        }

        public abstract int compare(T2 t2, T2 t22);

        /* renamed from: d */
        public abstract void mo32306d(int i, int i2);

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: a */
        public void mo32016a(int i, int i2, Object obj) {
            mo32306d(i, i2);
        }
    }

    /* compiled from: SortedList.java */
    /* renamed from: androidx.recyclerview.widget.ac$a */
    /* loaded from: classes.dex */
    public static class C0844a<T2> extends AbstractC0845b<T2> {

        /* renamed from: a */
        final AbstractC0845b<T2> f6395a;

        /* renamed from: b */
        private final BatchingListUpdateCallback f6396b;

        public C0844a(AbstractC0845b<T2> bVar) {
            this.f6395a = bVar;
            this.f6396b = new BatchingListUpdateCallback(this.f6395a);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0845b, java.util.Comparator
        public int compare(T2 t2, T2 t22) {
            return this.f6395a.compare(t2, t22);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: a */
        public void mo32017a(int i, int i2) {
            this.f6396b.mo32017a(i, i2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: b */
        public void mo32015b(int i, int i2) {
            this.f6396b.mo32015b(i, i2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: c */
        public void mo32014c(int i, int i2) {
            this.f6396b.mo32014c(i, i2);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0845b
        /* renamed from: d */
        public void mo32306d(int i, int i2) {
            this.f6396b.mo32016a(i, i2, null);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0845b, androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: a */
        public void mo32016a(int i, int i2, Object obj) {
            this.f6396b.mo32016a(i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0845b
        /* renamed from: a */
        public boolean mo32309a(T2 t2, T2 t22) {
            return this.f6395a.mo32309a(t2, t22);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0845b
        /* renamed from: b */
        public boolean mo32308b(T2 t2, T2 t22) {
            return this.f6395a.mo32308b(t2, t22);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0845b
        @Nullable
        /* renamed from: c */
        public Object mo32307c(T2 t2, T2 t22) {
            return this.f6395a.mo32307c(t2, t22);
        }

        /* renamed from: a */
        public void m32310a() {
            this.f6396b.m32239a();
        }
    }
}
