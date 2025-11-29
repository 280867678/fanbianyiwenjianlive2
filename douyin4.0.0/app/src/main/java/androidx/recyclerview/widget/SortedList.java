package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* renamed from: androidx.recyclerview.widget.ae */
/* loaded from: classes.dex */
public class SortedList<T> {

    /* renamed from: a */
    public static final int f7646a = -1;

    /* renamed from: c */
    private static final int f7647c = 10;

    /* renamed from: d */
    private static final int f7648d = 10;

    /* renamed from: e */
    private static final int f7649e = 1;

    /* renamed from: f */
    private static final int f7650f = 2;

    /* renamed from: g */
    private static final int f7651g = 4;

    /* renamed from: b */
    T[] f7652b;

    /* renamed from: h */
    private T[] f7653h;

    /* renamed from: i */
    private int f7654i;

    /* renamed from: j */
    private int f7655j;

    /* renamed from: k */
    private int f7656k;

    /* renamed from: l */
    private AbstractC0973b f7657l;

    /* renamed from: m */
    private C0972a f7658m;

    /* renamed from: n */
    private int f7659n;

    /* renamed from: o */
    private final Class<T> f7660o;

    public SortedList(@NonNull Class<T> cls, @NonNull AbstractC0973b<T> bVar) {
        this(cls, bVar, 10);
    }

    public SortedList(@NonNull Class<T> cls, @NonNull AbstractC0973b<T> bVar, int i) {
        this.f7660o = cls;
        this.f7652b = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        this.f7657l = bVar;
        this.f7659n = 0;
    }

    /* renamed from: a */
    public int m36418a() {
        return this.f7659n;
    }

    /* renamed from: a */
    public int m36414a(T t) {
        m36388f();
        return m36412a((SortedList<T>) t, true);
    }

    /* renamed from: a */
    public void m36406a(@NonNull T[] tArr, boolean z) {
        m36388f();
        if (tArr.length != 0) {
            if (z) {
                m36394c((Object[]) tArr);
            } else {
                m36394c((Object[]) m36387f(tArr));
            }
        }
    }

    /* renamed from: a */
    public void m36408a(@NonNull T... tArr) {
        m36406a((Object[]) tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m36409a(@NonNull Collection<T> collection) {
        m36406a(collection.toArray((Object[]) Array.newInstance((Class<?>) this.f7660o, collection.size())), true);
    }

    /* renamed from: b */
    public void m36398b(@NonNull T[] tArr, boolean z) {
        m36388f();
        if (z) {
            m36391d((Object[]) tArr);
        } else {
            m36391d((Object[]) m36387f(tArr));
        }
    }

    /* renamed from: b */
    public void m36399b(@NonNull T... tArr) {
        m36398b((Object[]) tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m36400b(@NonNull Collection<T> collection) {
        m36398b(collection.toArray((Object[]) Array.newInstance((Class<?>) this.f7660o, collection.size())), true);
    }

    /* renamed from: c */
    private void m36394c(T[] tArr) {
        if (tArr.length >= 1) {
            int e = m36389e(tArr);
            if (this.f7659n == 0) {
                this.f7652b = tArr;
                this.f7659n = e;
                this.f7657l.mo27026a(0, e);
                return;
            }
            m36407a(tArr, e);
        }
    }

    /* renamed from: d */
    private void m36391d(@NonNull T[] tArr) {
        boolean z = !(this.f7657l instanceof C0972a);
        if (z) {
            m36405b();
        }
        this.f7654i = 0;
        this.f7655j = this.f7659n;
        this.f7653h = this.f7652b;
        this.f7656k = 0;
        int e = m36389e(tArr);
        this.f7652b = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f7660o, e));
        while (true) {
            if (this.f7656k >= e && this.f7654i >= this.f7655j) {
                break;
            }
            int i = this.f7654i;
            int i2 = this.f7655j;
            if (i >= i2) {
                int i3 = this.f7656k;
                int i4 = e - i3;
                System.arraycopy(tArr, i3, this.f7652b, i3, i4);
                this.f7656k += i4;
                this.f7659n += i4;
                this.f7657l.mo27026a(i3, i4);
                break;
            }
            int i5 = this.f7656k;
            if (i5 >= e) {
                int i6 = i2 - i;
                this.f7659n -= i6;
                this.f7657l.mo27024b(i5, i6);
                break;
            }
            T t = this.f7653h[i];
            T t2 = tArr[i5];
            int compare = this.f7657l.compare(t, t2);
            if (compare < 0) {
                m36390e();
            } else if (compare > 0) {
                m36392d((SortedList<T>) t2);
            } else if (!this.f7657l.mo36384b(t, t2)) {
                m36390e();
                m36392d((SortedList<T>) t2);
            } else {
                T[] tArr2 = this.f7652b;
                int i7 = this.f7656k;
                tArr2[i7] = t2;
                this.f7654i++;
                this.f7656k = i7 + 1;
                if (!this.f7657l.mo36385a(t, t2)) {
                    AbstractC0973b bVar = this.f7657l;
                    bVar.mo27025a(this.f7656k - 1, 1, bVar.mo36383c(t, t2));
                }
            }
        }
        this.f7653h = null;
        if (z) {
            m36397c();
        }
    }

    /* renamed from: d */
    private void m36392d(T t) {
        T[] tArr = this.f7652b;
        int i = this.f7656k;
        tArr[i] = t;
        this.f7656k = i + 1;
        this.f7659n++;
        this.f7657l.mo27026a(this.f7656k - 1, 1);
    }

    /* renamed from: e */
    private void m36390e() {
        this.f7659n--;
        this.f7654i++;
        this.f7657l.mo27024b(this.f7656k, 1);
    }

    /* renamed from: e */
    private int m36389e(@NonNull T[] tArr) {
        if (tArr.length == 0) {
            return 0;
        }
        Arrays.sort(tArr, this.f7657l);
        int i = 1;
        int i2 = 0;
        for (int i3 = 1; i3 < tArr.length; i3++) {
            T t = tArr[i3];
            if (this.f7657l.compare(tArr[i2], t) == 0) {
                int a = m36411a((SortedList<T>) t, (SortedList<T>[]) tArr, i2, i);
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
    private int m36411a(T t, T[] tArr, int i, int i2) {
        while (i < i2) {
            if (this.f7657l.mo36384b(tArr[i], t)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: a */
    private void m36407a(T[] tArr, int i) {
        int i2 = 0;
        boolean z = !(this.f7657l instanceof C0972a);
        if (z) {
            m36405b();
        }
        this.f7653h = this.f7652b;
        this.f7654i = 0;
        int i3 = this.f7659n;
        this.f7655j = i3;
        this.f7652b = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f7660o, i3 + i + 10));
        this.f7656k = 0;
        while (true) {
            if (this.f7654i >= this.f7655j && i2 >= i) {
                break;
            }
            int i4 = this.f7654i;
            int i5 = this.f7655j;
            if (i4 == i5) {
                int i6 = i - i2;
                System.arraycopy(tArr, i2, this.f7652b, this.f7656k, i6);
                this.f7656k += i6;
                this.f7659n += i6;
                this.f7657l.mo27026a(this.f7656k - i6, i6);
                break;
            } else if (i2 == i) {
                int i7 = i5 - i4;
                System.arraycopy(this.f7653h, i4, this.f7652b, this.f7656k, i7);
                this.f7656k += i7;
                break;
            } else {
                T t = this.f7653h[i4];
                T t2 = tArr[i2];
                int compare = this.f7657l.compare(t, t2);
                if (compare > 0) {
                    T[] tArr2 = this.f7652b;
                    int i8 = this.f7656k;
                    this.f7656k = i8 + 1;
                    tArr2[i8] = t2;
                    this.f7659n++;
                    i2++;
                    this.f7657l.mo27026a(this.f7656k - 1, 1);
                } else if (compare != 0 || !this.f7657l.mo36384b(t, t2)) {
                    T[] tArr3 = this.f7652b;
                    int i9 = this.f7656k;
                    this.f7656k = i9 + 1;
                    tArr3[i9] = t;
                    this.f7654i++;
                } else {
                    T[] tArr4 = this.f7652b;
                    int i10 = this.f7656k;
                    this.f7656k = i10 + 1;
                    tArr4[i10] = t2;
                    i2++;
                    this.f7654i++;
                    if (!this.f7657l.mo36385a(t, t2)) {
                        AbstractC0973b bVar = this.f7657l;
                        bVar.mo27025a(this.f7656k - 1, 1, bVar.mo36383c(t, t2));
                    }
                }
            }
        }
        this.f7653h = null;
        if (z) {
            m36397c();
        }
    }

    /* renamed from: f */
    private void m36388f() {
        if (this.f7653h != null) {
            throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
        }
    }

    /* renamed from: b */
    public void m36405b() {
        m36388f();
        AbstractC0973b bVar = this.f7657l;
        if (!(bVar instanceof C0972a)) {
            if (this.f7658m == null) {
                this.f7658m = new C0972a(bVar);
            }
            this.f7657l = this.f7658m;
        }
    }

    /* renamed from: c */
    public void m36397c() {
        m36388f();
        AbstractC0973b bVar = this.f7657l;
        if (bVar instanceof C0972a) {
            ((C0972a) bVar).m36386a();
        }
        AbstractC0973b bVar2 = this.f7657l;
        C0972a aVar = this.f7658m;
        if (bVar2 == aVar) {
            this.f7657l = aVar.f7661a;
        }
    }

    /* renamed from: a */
    private int m36412a(T t, boolean z) {
        int a = m36410a(t, this.f7652b, 0, this.f7659n, 1);
        if (a == -1) {
            a = 0;
        } else if (a < this.f7659n) {
            T t2 = this.f7652b[a];
            if (this.f7657l.mo36384b(t2, t)) {
                if (this.f7657l.mo36385a(t2, t)) {
                    this.f7652b[a] = t;
                    return a;
                }
                this.f7652b[a] = t;
                AbstractC0973b bVar = this.f7657l;
                bVar.mo27025a(a, 1, bVar.mo36383c(t2, t));
                return a;
            }
        }
        m36403b(a, (int) t);
        if (z) {
            this.f7657l.mo27026a(a, 1);
        }
        return a;
    }

    /* renamed from: b */
    public boolean m36402b(T t) {
        m36388f();
        return m36401b((SortedList<T>) t, true);
    }

    /* renamed from: a */
    public T m36417a(int i) {
        m36388f();
        T c = m36396c(i);
        m36415a(i, true);
        return c;
    }

    /* renamed from: b */
    private boolean m36401b(T t, boolean z) {
        int a = m36410a(t, this.f7652b, 0, this.f7659n, 2);
        if (a == -1) {
            return false;
        }
        m36415a(a, z);
        return true;
    }

    /* renamed from: a */
    private void m36415a(int i, boolean z) {
        T[] tArr = this.f7652b;
        System.arraycopy(tArr, i + 1, tArr, i, (this.f7659n - i) - 1);
        this.f7659n--;
        this.f7652b[this.f7659n] = null;
        if (z) {
            this.f7657l.mo27024b(i, 1);
        }
    }

    /* renamed from: a */
    public void m36416a(int i, T t) {
        m36388f();
        T c = m36396c(i);
        boolean z = c == t || !this.f7657l.mo36385a(c, t);
        if (c == t || this.f7657l.compare(c, t) != 0) {
            if (z) {
                AbstractC0973b bVar = this.f7657l;
                bVar.mo27025a(i, 1, bVar.mo36383c(c, t));
            }
            m36415a(i, false);
            int a = m36412a((SortedList<T>) t, false);
            if (i != a) {
                this.f7657l.mo27023c(i, a);
                return;
            }
            return;
        }
        this.f7652b[i] = t;
        if (z) {
            AbstractC0973b bVar2 = this.f7657l;
            bVar2.mo27025a(i, 1, bVar2.mo36383c(c, t));
        }
    }

    /* renamed from: b */
    public void m36404b(int i) {
        m36388f();
        T c = m36396c(i);
        m36415a(i, false);
        int a = m36412a((SortedList<T>) c, false);
        if (i != a) {
            this.f7657l.mo27023c(i, a);
        }
    }

    /* renamed from: c */
    public T m36396c(int i) throws IndexOutOfBoundsException {
        int i2;
        if (i >= this.f7659n || i < 0) {
            throw new IndexOutOfBoundsException("Asked to get item at " + i + " but size is " + this.f7659n);
        }
        T[] tArr = this.f7653h;
        if (tArr == null || i < (i2 = this.f7656k)) {
            return this.f7652b[i];
        }
        return tArr[(i - i2) + this.f7654i];
    }

    /* renamed from: c */
    public int m36395c(T t) {
        if (this.f7653h == null) {
            return m36410a(t, this.f7652b, 0, this.f7659n, 4);
        }
        int a = m36410a(t, this.f7652b, 0, this.f7656k, 4);
        if (a != -1) {
            return a;
        }
        int a2 = m36410a(t, this.f7653h, this.f7654i, this.f7655j, 4);
        if (a2 != -1) {
            return (a2 - this.f7654i) + this.f7656k;
        }
        return -1;
    }

    /* renamed from: a */
    private int m36410a(T t, T[] tArr, int i, int i2, int i3) {
        while (i < i2) {
            int i4 = (i + i2) / 2;
            T t2 = tArr[i4];
            int compare = this.f7657l.compare(t2, t);
            if (compare < 0) {
                i = i4 + 1;
            } else if (compare != 0) {
                i2 = i4;
            } else if (this.f7657l.mo36384b(t2, t)) {
                return i4;
            } else {
                int a = m36413a((SortedList<T>) t, i4, i, i2);
                return (i3 == 1 && a == -1) ? i4 : a;
            }
        }
        if (i3 == 1) {
            return i;
        }
        return -1;
    }

    /* renamed from: a */
    private int m36413a(T t, int i, int i2, int i3) {
        T t2;
        for (int i4 = i - 1; i4 >= i2; i4--) {
            T t3 = this.f7652b[i4];
            if (this.f7657l.compare(t3, t) != 0) {
                break;
            } else if (this.f7657l.mo36384b(t3, t)) {
                return i4;
            }
        }
        do {
            i++;
            if (i >= i3) {
                return -1;
            }
            t2 = this.f7652b[i];
            if (this.f7657l.compare(t2, t) != 0) {
                return -1;
            }
        } while (!this.f7657l.mo36384b(t2, t));
        return i;
    }

    /* renamed from: b */
    private void m36403b(int i, T t) {
        int i2 = this.f7659n;
        if (i <= i2) {
            T[] tArr = this.f7652b;
            if (i2 == tArr.length) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f7660o, tArr.length + 10));
                System.arraycopy(this.f7652b, 0, tArr2, 0, i);
                tArr2[i] = t;
                System.arraycopy(this.f7652b, i, tArr2, i + 1, this.f7659n - i);
                this.f7652b = tArr2;
            } else {
                System.arraycopy(tArr, i, tArr, i + 1, i2 - i);
                this.f7652b[i] = t;
            }
            this.f7659n++;
            return;
        }
        throw new IndexOutOfBoundsException("cannot add item to " + i + " because size is " + this.f7659n);
    }

    /* renamed from: f */
    private T[] m36387f(T[] tArr) {
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f7660o, tArr.length));
        System.arraycopy(tArr, 0, tArr2, 0, tArr.length);
        return tArr2;
    }

    /* renamed from: d */
    public void m36393d() {
        m36388f();
        int i = this.f7659n;
        if (i != 0) {
            Arrays.fill(this.f7652b, 0, i, (Object) null);
            this.f7659n = 0;
            this.f7657l.mo27024b(0, i);
        }
    }

    /* compiled from: SortedList.java */
    /* renamed from: androidx.recyclerview.widget.ae$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0973b<T2> implements ListUpdateCallback, Comparator<T2> {
        /* renamed from: a */
        public abstract boolean mo36385a(T2 t2, T2 t22);

        /* renamed from: b */
        public abstract boolean mo36384b(T2 t2, T2 t22);

        @Nullable
        /* renamed from: c */
        public Object mo36383c(T2 t2, T2 t22) {
            return null;
        }

        public abstract int compare(T2 t2, T2 t22);

        /* renamed from: d */
        public abstract void mo36382d(int i, int i2);

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: a */
        public void mo27025a(int i, int i2, Object obj) {
            mo36382d(i, i2);
        }
    }

    /* compiled from: SortedList.java */
    /* renamed from: androidx.recyclerview.widget.ae$a */
    /* loaded from: classes.dex */
    public static class C0972a<T2> extends AbstractC0973b<T2> {

        /* renamed from: a */
        final AbstractC0973b<T2> f7661a;

        /* renamed from: b */
        private final BatchingListUpdateCallback f7662b;

        public C0972a(AbstractC0973b<T2> bVar) {
            this.f7661a = bVar;
            this.f7662b = new BatchingListUpdateCallback(this.f7661a);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0973b, java.util.Comparator
        public int compare(T2 t2, T2 t22) {
            return this.f7661a.compare(t2, t22);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: a */
        public void mo27026a(int i, int i2) {
            this.f7662b.mo27026a(i, i2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: b */
        public void mo27024b(int i, int i2) {
            this.f7662b.mo27024b(i, i2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: c */
        public void mo27023c(int i, int i2) {
            this.f7662b.mo27023c(i, i2);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0973b
        /* renamed from: d */
        public void mo36382d(int i, int i2) {
            this.f7662b.mo27025a(i, i2, null);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0973b, androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: a */
        public void mo27025a(int i, int i2, Object obj) {
            this.f7662b.mo27025a(i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0973b
        /* renamed from: a */
        public boolean mo36385a(T2 t2, T2 t22) {
            return this.f7661a.mo36385a(t2, t22);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0973b
        /* renamed from: b */
        public boolean mo36384b(T2 t2, T2 t22) {
            return this.f7661a.mo36384b(t2, t22);
        }

        @Override // androidx.recyclerview.widget.SortedList.AbstractC0973b
        @Nullable
        /* renamed from: c */
        public Object mo36383c(T2 t2, T2 t22) {
            return this.f7661a.mo36383c(t2, t22);
        }

        /* renamed from: a */
        public void m36386a() {
            this.f7662b.m36300a();
        }
    }
}
