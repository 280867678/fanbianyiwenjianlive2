package a.b.w.g;

import a.b.a.g0;
import a.b.a.h0;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* compiled from: SortedList.java */
/* loaded from: classes.dex */
public class g<T> {
    public static final int INVALID_POSITION = -1;

    /* renamed from: j  reason: collision with root package name */
    private static final int f829j = 10;

    /* renamed from: k  reason: collision with root package name */
    private static final int f830k = 10;
    private static final int l = 1;
    private static final int m = 2;
    private static final int n = 4;

    /* renamed from: a  reason: collision with root package name */
    T[] f831a;

    /* renamed from: b  reason: collision with root package name */
    private T[] f832b;

    /* renamed from: c  reason: collision with root package name */
    private int f833c;

    /* renamed from: d  reason: collision with root package name */
    private int f834d;

    /* renamed from: e  reason: collision with root package name */
    private int f835e;

    /* renamed from: f  reason: collision with root package name */
    private b f836f;

    /* renamed from: g  reason: collision with root package name */
    private a f837g;

    /* renamed from: h  reason: collision with root package name */
    private int f838h;

    /* renamed from: i  reason: collision with root package name */
    private final Class<T> f839i;

    /* compiled from: SortedList.java */
    /* loaded from: classes.dex */
    public static class a<T2> extends b<T2> {

        /* renamed from: a  reason: collision with root package name */
        final b<T2> f840a;

        /* renamed from: b  reason: collision with root package name */
        private final c f841b;

        public a(b<T2> bVar) {
            this.f840a = bVar;
            this.f841b = new c(this.f840a);
        }

        @Override // a.b.w.g.e
        public void a(int i2, int i3) {
            this.f841b.a(i2, i3);
        }

        @Override // a.b.w.g.e
        public void b(int i2, int i3) {
            this.f841b.b(i2, i3);
        }

        @Override // a.b.w.g.e
        public void c(int i2, int i3) {
            this.f841b.c(i2, i3);
        }

        @Override // a.b.w.g.g.b, java.util.Comparator
        public int compare(T2 t2, T2 t22) {
            return this.f840a.compare(t2, t22);
        }

        @Override // a.b.w.g.g.b
        public void d(int i2, int i3) {
            this.f841b.a(i2, i3, null);
        }

        @Override // a.b.w.g.g.b, a.b.w.g.e
        public void a(int i2, int i3, Object obj) {
            this.f841b.a(i2, i3, obj);
        }

        @Override // a.b.w.g.g.b
        public boolean b(T2 t2, T2 t22) {
            return this.f840a.b(t2, t22);
        }

        @Override // a.b.w.g.g.b
        @h0
        public Object c(T2 t2, T2 t22) {
            return this.f840a.c(t2, t22);
        }

        @Override // a.b.w.g.g.b
        public boolean a(T2 t2, T2 t22) {
            return this.f840a.a(t2, t22);
        }

        public void a() {
            this.f841b.a();
        }
    }

    /* compiled from: SortedList.java */
    /* loaded from: classes.dex */
    public static abstract class b<T2> implements Comparator<T2>, e {
        public void a(int i2, int i3, Object obj) {
            d(i2, i3);
        }

        public abstract boolean a(T2 t2, T2 t22);

        public abstract boolean b(T2 t2, T2 t22);

        @h0
        public Object c(T2 t2, T2 t22) {
            return null;
        }

        @Override // java.util.Comparator
        public abstract int compare(T2 t2, T2 t22);

        public abstract void d(int i2, int i3);
    }

    public g(@g0 Class<T> cls, @g0 b<T> bVar) {
        this(cls, bVar, 10);
    }

    private void c(T[] tArr) {
        if (tArr.length >= 1) {
            int f2 = f(tArr);
            if (this.f838h == 0) {
                this.f831a = tArr;
                this.f838h = f2;
                this.f836f.b(0, f2);
                return;
            }
            a(tArr, f2);
        }
    }

    private void e(@g0 T[] tArr) {
        boolean z = !(this.f836f instanceof a);
        if (z) {
            a();
        }
        this.f833c = 0;
        this.f834d = this.f838h;
        this.f832b = this.f831a;
        this.f835e = 0;
        int f2 = f(tArr);
        this.f831a = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f839i, f2));
        while (true) {
            if (this.f835e >= f2 && this.f833c >= this.f834d) {
                break;
            }
            int i2 = this.f833c;
            int i3 = this.f834d;
            if (i2 >= i3) {
                int i4 = this.f835e;
                int i5 = f2 - i4;
                System.arraycopy(tArr, i4, this.f831a, i4, i5);
                this.f835e += i5;
                this.f838h += i5;
                this.f836f.b(i4, i5);
                break;
            }
            int i6 = this.f835e;
            if (i6 >= f2) {
                int i7 = i3 - i2;
                this.f838h -= i7;
                this.f836f.c(i6, i7);
                break;
            }
            T t = this.f832b[i2];
            T t2 = tArr[i6];
            int compare = this.f836f.compare(t, t2);
            if (compare < 0) {
                e();
            } else if (compare > 0) {
                d((g<T>) t2);
            } else if (!this.f836f.b(t, t2)) {
                e();
                d((g<T>) t2);
            } else {
                T[] tArr2 = this.f831a;
                int i8 = this.f835e;
                tArr2[i8] = t2;
                this.f833c++;
                this.f835e = i8 + 1;
                if (!this.f836f.a(t, t2)) {
                    b bVar = this.f836f;
                    bVar.a(this.f835e - 1, 1, bVar.c(t, t2));
                }
            }
        }
        this.f832b = null;
        if (z) {
            c();
        }
    }

    private int f(@g0 T[] tArr) {
        if (tArr.length == 0) {
            return 0;
        }
        Arrays.sort(tArr, this.f836f);
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 1; i4 < tArr.length; i4++) {
            T t = tArr[i4];
            if (this.f836f.compare(tArr[i3], t) == 0) {
                int a2 = a((g<T>) t, (g<T>[]) tArr, i3, i2);
                if (a2 != -1) {
                    tArr[a2] = t;
                } else {
                    if (i2 != i4) {
                        tArr[i2] = t;
                    }
                    i2++;
                }
            } else {
                if (i2 != i4) {
                    tArr[i2] = t;
                }
                i2++;
                i3 = i2;
            }
        }
        return i2;
    }

    public int a(T t) {
        f();
        return a((g<T>) t, true);
    }

    public void b(@g0 T[] tArr, boolean z) {
        f();
        if (z) {
            e(tArr);
        } else {
            e(d((Object[]) tArr));
        }
    }

    public int d() {
        return this.f838h;
    }

    public g(@g0 Class<T> cls, @g0 b<T> bVar, int i2) {
        this.f839i = cls;
        this.f831a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i2));
        this.f836f = bVar;
        this.f838h = 0;
    }

    private void d(T t) {
        T[] tArr = this.f831a;
        int i2 = this.f835e;
        tArr[i2] = t;
        this.f835e = i2 + 1;
        this.f838h++;
        this.f836f.b(this.f835e - 1, 1);
    }

    public void a(@g0 T[] tArr, boolean z) {
        f();
        if (tArr.length != 0) {
            if (z) {
                c((Object[]) tArr);
            } else {
                c((Object[]) d((Object[]) tArr));
            }
        }
    }

    public void b(@g0 T... tArr) {
        b((Object[]) tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(@g0 Collection<T> collection) {
        b(collection.toArray((Object[]) Array.newInstance((Class<?>) this.f839i, collection.size())), true);
    }

    private T[] d(T[] tArr) {
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f839i, tArr.length));
        System.arraycopy(tArr, 0, tArr2, 0, tArr.length);
        return tArr2;
    }

    private boolean b(T t, boolean z) {
        int a2 = a(t, this.f831a, 0, this.f838h, 2);
        if (a2 == -1) {
            return false;
        }
        a(a2, z);
        return true;
    }

    public void a(@g0 T... tArr) {
        a((Object[]) tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@g0 Collection<T> collection) {
        a(collection.toArray((Object[]) Array.newInstance((Class<?>) this.f839i, collection.size())), true);
    }

    public void c() {
        f();
        b bVar = this.f836f;
        if (bVar instanceof a) {
            ((a) bVar).a();
        }
        b bVar2 = this.f836f;
        a aVar = this.f837g;
        if (bVar2 == aVar) {
            this.f836f = aVar.f840a;
        }
    }

    public void b(int i2) {
        f();
        T a2 = a(i2);
        a(i2, false);
        int a3 = a((g<T>) a2, false);
        if (i2 != a3) {
            this.f836f.a(i2, a3);
        }
    }

    private int a(T t, T[] tArr, int i2, int i3) {
        while (i2 < i3) {
            if (this.f836f.b(tArr[i2], t)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    private void f() {
        if (this.f832b != null) {
            throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
        }
    }

    private void a(T[] tArr, int i2) {
        boolean z = !(this.f836f instanceof a);
        if (z) {
            a();
        }
        this.f832b = this.f831a;
        int i3 = 0;
        this.f833c = 0;
        int i4 = this.f838h;
        this.f834d = i4;
        this.f831a = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f839i, i4 + i2 + 10));
        this.f835e = 0;
        while (true) {
            if (this.f833c >= this.f834d && i3 >= i2) {
                break;
            }
            int i5 = this.f833c;
            int i6 = this.f834d;
            if (i5 == i6) {
                int i7 = i2 - i3;
                System.arraycopy(tArr, i3, this.f831a, this.f835e, i7);
                this.f835e += i7;
                this.f838h += i7;
                this.f836f.b(this.f835e - i7, i7);
                break;
            } else if (i3 == i2) {
                int i8 = i6 - i5;
                System.arraycopy(this.f832b, i5, this.f831a, this.f835e, i8);
                this.f835e += i8;
                break;
            } else {
                T t = this.f832b[i5];
                T t2 = tArr[i3];
                int compare = this.f836f.compare(t, t2);
                if (compare > 0) {
                    T[] tArr2 = this.f831a;
                    int i9 = this.f835e;
                    this.f835e = i9 + 1;
                    tArr2[i9] = t2;
                    this.f838h++;
                    i3++;
                    this.f836f.b(this.f835e - 1, 1);
                } else if (compare != 0 || !this.f836f.b(t, t2)) {
                    T[] tArr3 = this.f831a;
                    int i10 = this.f835e;
                    this.f835e = i10 + 1;
                    tArr3[i10] = t;
                    this.f833c++;
                } else {
                    T[] tArr4 = this.f831a;
                    int i11 = this.f835e;
                    this.f835e = i11 + 1;
                    tArr4[i11] = t2;
                    i3++;
                    this.f833c++;
                    if (!this.f836f.a(t, t2)) {
                        b bVar = this.f836f;
                        bVar.a(this.f835e - 1, 1, bVar.c(t, t2));
                    }
                }
            }
        }
        this.f832b = null;
        if (z) {
            c();
        }
    }

    public boolean c(T t) {
        f();
        return b((g<T>) t, true);
    }

    public int b(T t) {
        if (this.f832b == null) {
            return a(t, this.f831a, 0, this.f838h, 4);
        }
        int a2 = a(t, this.f831a, 0, this.f835e, 4);
        if (a2 != -1) {
            return a2;
        }
        int a3 = a(t, this.f832b, this.f833c, this.f834d, 4);
        if (a3 != -1) {
            return (a3 - this.f833c) + this.f835e;
        }
        return -1;
    }

    public T c(int i2) {
        f();
        T a2 = a(i2);
        a(i2, true);
        return a2;
    }

    private void b(int i2, T t) {
        int i3 = this.f838h;
        if (i2 <= i3) {
            T[] tArr = this.f831a;
            if (i3 == tArr.length) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f839i, tArr.length + 10));
                System.arraycopy(this.f831a, 0, tArr2, 0, i2);
                tArr2[i2] = t;
                System.arraycopy(this.f831a, i2, tArr2, i2 + 1, this.f838h - i2);
                this.f831a = tArr2;
            } else {
                System.arraycopy(tArr, i2, tArr, i2 + 1, i3 - i2);
                this.f831a[i2] = t;
            }
            this.f838h++;
            return;
        }
        throw new IndexOutOfBoundsException("cannot add item to " + i2 + " because size is " + this.f838h);
    }

    public void b() {
        f();
        int i2 = this.f838h;
        if (i2 != 0) {
            Arrays.fill(this.f831a, 0, i2, (Object) null);
            this.f838h = 0;
            this.f836f.c(0, i2);
        }
    }

    private void e() {
        this.f838h--;
        this.f833c++;
        this.f836f.c(this.f835e, 1);
    }

    public void a() {
        f();
        b bVar = this.f836f;
        if (!(bVar instanceof a)) {
            if (this.f837g == null) {
                this.f837g = new a(bVar);
            }
            this.f836f = this.f837g;
        }
    }

    private int a(T t, boolean z) {
        int a2 = a(t, this.f831a, 0, this.f838h, 1);
        if (a2 == -1) {
            a2 = 0;
        } else if (a2 < this.f838h) {
            T t2 = this.f831a[a2];
            if (this.f836f.b(t2, t)) {
                if (this.f836f.a(t2, t)) {
                    this.f831a[a2] = t;
                    return a2;
                }
                this.f831a[a2] = t;
                b bVar = this.f836f;
                bVar.a(a2, 1, bVar.c(t2, t));
                return a2;
            }
        }
        b(a2, (int) t);
        if (z) {
            this.f836f.b(a2, 1);
        }
        return a2;
    }

    private void a(int i2, boolean z) {
        T[] tArr = this.f831a;
        System.arraycopy(tArr, i2 + 1, tArr, i2, (this.f838h - i2) - 1);
        this.f838h--;
        this.f831a[this.f838h] = null;
        if (z) {
            this.f836f.c(i2, 1);
        }
    }

    public void a(int i2, T t) {
        f();
        T a2 = a(i2);
        boolean z = a2 == t || !this.f836f.a(a2, t);
        if (a2 == t || this.f836f.compare(a2, t) != 0) {
            if (z) {
                b bVar = this.f836f;
                bVar.a(i2, 1, bVar.c(a2, t));
            }
            a(i2, false);
            int a3 = a((g<T>) t, false);
            if (i2 != a3) {
                this.f836f.a(i2, a3);
                return;
            }
            return;
        }
        this.f831a[i2] = t;
        if (z) {
            b bVar2 = this.f836f;
            bVar2.a(i2, 1, bVar2.c(a2, t));
        }
    }

    public T a(int i2) throws IndexOutOfBoundsException {
        int i3;
        if (i2 >= this.f838h || i2 < 0) {
            throw new IndexOutOfBoundsException("Asked to get item at " + i2 + " but size is " + this.f838h);
        }
        T[] tArr = this.f832b;
        if (tArr == null || i2 < (i3 = this.f835e)) {
            return this.f831a[i2];
        }
        return tArr[(i2 - i3) + this.f833c];
    }

    private int a(T t, T[] tArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            int i5 = (i2 + i3) / 2;
            T t2 = tArr[i5];
            int compare = this.f836f.compare(t2, t);
            if (compare < 0) {
                i2 = i5 + 1;
            } else if (compare != 0) {
                i3 = i5;
            } else if (this.f836f.b(t2, t)) {
                return i5;
            } else {
                int a2 = a((g<T>) t, i5, i2, i3);
                return (i4 == 1 && a2 == -1) ? i5 : a2;
            }
        }
        if (i4 == 1) {
            return i2;
        }
        return -1;
    }

    private int a(T t, int i2, int i3, int i4) {
        T t2;
        for (int i5 = i2 - 1; i5 >= i3; i5--) {
            T t3 = this.f831a[i5];
            if (this.f836f.compare(t3, t) != 0) {
                break;
            } else if (this.f836f.b(t3, t)) {
                return i5;
            }
        }
        do {
            i2++;
            if (i2 >= i4) {
                return -1;
            }
            t2 = this.f831a[i2];
            if (this.f836f.compare(t2, t) != 0) {
                return -1;
            }
        } while (!this.f836f.b(t2, t));
        return i2;
    }
}
