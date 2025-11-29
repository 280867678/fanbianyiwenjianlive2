package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* compiled from: SortedList.java */
/* loaded from: classes.dex */
public class e0<T> {
    public static final int j = -1;
    private static final int k = 10;
    private static final int l = 10;
    private static final int m = 1;
    private static final int n = 2;
    private static final int o = 4;

    /* renamed from: a  reason: collision with root package name */
    T[] f1650a;

    /* renamed from: b  reason: collision with root package name */
    private T[] f1651b;

    /* renamed from: c  reason: collision with root package name */
    private int f1652c;

    /* renamed from: d  reason: collision with root package name */
    private int f1653d;
    private int e;
    private b f;
    private a g;
    private int h;
    private final Class<T> i;

    /* compiled from: SortedList.java */
    /* loaded from: classes.dex */
    public static class a<T2> extends b<T2> {
        final b<T2> o0;
        private final f p0;

        public a(b<T2> bVar) {
            this.o0 = bVar;
            this.p0 = new f(this.o0);
        }

        @Override // androidx.recyclerview.widget.t
        public void a(int i, int i2) {
            this.p0.a(i, i2);
        }

        @Override // androidx.recyclerview.widget.t
        public void b(int i, int i2) {
            this.p0.b(i, i2);
        }

        @Override // androidx.recyclerview.widget.t
        public void c(int i, int i2) {
            this.p0.c(i, i2);
        }

        @Override // androidx.recyclerview.widget.e0.b, java.util.Comparator
        public int compare(T2 t2, T2 t22) {
            return this.o0.compare(t2, t22);
        }

        @Override // androidx.recyclerview.widget.e0.b
        public void d(int i, int i2) {
            this.p0.a(i, i2, null);
        }

        @Override // androidx.recyclerview.widget.e0.b, androidx.recyclerview.widget.t
        public void a(int i, int i2, Object obj) {
            this.p0.a(i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.e0.b
        public boolean b(T2 t2, T2 t22) {
            return this.o0.b(t2, t22);
        }

        @Override // androidx.recyclerview.widget.e0.b
        @Nullable
        public Object c(T2 t2, T2 t22) {
            return this.o0.c(t2, t22);
        }

        @Override // androidx.recyclerview.widget.e0.b
        public boolean a(T2 t2, T2 t22) {
            return this.o0.a(t2, t22);
        }

        public void a() {
            this.p0.a();
        }
    }

    /* compiled from: SortedList.java */
    /* loaded from: classes.dex */
    public static abstract class b<T2> implements Comparator<T2>, t {
        public void a(int i, int i2, Object obj) {
            d(i, i2);
        }

        public abstract boolean a(T2 t2, T2 t22);

        public abstract boolean b(T2 t2, T2 t22);

        @Nullable
        public Object c(T2 t2, T2 t22) {
            return null;
        }

        @Override // java.util.Comparator
        public abstract int compare(T2 t2, T2 t22);

        public abstract void d(int i, int i2);
    }

    public e0(@NonNull Class<T> cls, @NonNull b<T> bVar) {
        this(cls, bVar, 10);
    }

    private void c(T[] tArr) {
        if (tArr.length >= 1) {
            int f = f(tArr);
            if (this.h == 0) {
                this.f1650a = tArr;
                this.h = f;
                this.f.b(0, f);
                return;
            }
            a(tArr, f);
        }
    }

    private void e(@NonNull T[] tArr) {
        boolean z = !(this.f instanceof a);
        if (z) {
            a();
        }
        this.f1652c = 0;
        this.f1653d = this.h;
        this.f1651b = this.f1650a;
        this.e = 0;
        int f = f(tArr);
        this.f1650a = (T[]) ((Object[]) Array.newInstance((Class<?>) this.i, f));
        while (true) {
            if (this.e >= f && this.f1652c >= this.f1653d) {
                break;
            }
            int i = this.f1652c;
            int i2 = this.f1653d;
            if (i >= i2) {
                int i3 = this.e;
                int i4 = f - i3;
                System.arraycopy(tArr, i3, this.f1650a, i3, i4);
                this.e += i4;
                this.h += i4;
                this.f.b(i3, i4);
                break;
            }
            int i5 = this.e;
            if (i5 >= f) {
                int i6 = i2 - i;
                this.h -= i6;
                this.f.c(i5, i6);
                break;
            }
            T t = this.f1651b[i];
            T t2 = tArr[i5];
            int compare = this.f.compare(t, t2);
            if (compare < 0) {
                e();
            } else if (compare > 0) {
                d((e0<T>) t2);
            } else if (!this.f.b(t, t2)) {
                e();
                d((e0<T>) t2);
            } else {
                T[] tArr2 = this.f1650a;
                int i7 = this.e;
                tArr2[i7] = t2;
                this.f1652c++;
                this.e = i7 + 1;
                if (!this.f.a(t, t2)) {
                    b bVar = this.f;
                    bVar.a(this.e - 1, 1, bVar.c(t, t2));
                }
            }
        }
        this.f1651b = null;
        if (z) {
            c();
        }
    }

    private int f(@NonNull T[] tArr) {
        if (tArr.length == 0) {
            return 0;
        }
        Arrays.sort(tArr, this.f);
        int i = 1;
        int i2 = 0;
        for (int i3 = 1; i3 < tArr.length; i3++) {
            T t = tArr[i3];
            if (this.f.compare(tArr[i2], t) == 0) {
                int a2 = a((e0<T>) t, (e0<T>[]) tArr, i2, i);
                if (a2 != -1) {
                    tArr[a2] = t;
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

    public int a(T t) {
        f();
        return a((e0<T>) t, true);
    }

    public void b(@NonNull T[] tArr, boolean z) {
        f();
        if (z) {
            e(tArr);
        } else {
            e(d((Object[]) tArr));
        }
    }

    public int d() {
        return this.h;
    }

    public e0(@NonNull Class<T> cls, @NonNull b<T> bVar, int i) {
        this.i = cls;
        this.f1650a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        this.f = bVar;
        this.h = 0;
    }

    private void d(T t) {
        T[] tArr = this.f1650a;
        int i = this.e;
        tArr[i] = t;
        this.e = i + 1;
        this.h++;
        this.f.b(this.e - 1, 1);
    }

    public void a(@NonNull T[] tArr, boolean z) {
        f();
        if (tArr.length != 0) {
            if (z) {
                c((Object[]) tArr);
            } else {
                c((Object[]) d((Object[]) tArr));
            }
        }
    }

    public void b(@NonNull T... tArr) {
        b((Object[]) tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(@NonNull Collection<T> collection) {
        b(collection.toArray((Object[]) Array.newInstance((Class<?>) this.i, collection.size())), true);
    }

    private T[] d(T[] tArr) {
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.i, tArr.length));
        System.arraycopy(tArr, 0, tArr2, 0, tArr.length);
        return tArr2;
    }

    private boolean b(T t, boolean z) {
        int a2 = a(t, this.f1650a, 0, this.h, 2);
        if (a2 == -1) {
            return false;
        }
        a(a2, z);
        return true;
    }

    public void a(@NonNull T... tArr) {
        a((Object[]) tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@NonNull Collection<T> collection) {
        a(collection.toArray((Object[]) Array.newInstance((Class<?>) this.i, collection.size())), true);
    }

    public void c() {
        f();
        b bVar = this.f;
        if (bVar instanceof a) {
            ((a) bVar).a();
        }
        b bVar2 = this.f;
        a aVar = this.g;
        if (bVar2 == aVar) {
            this.f = aVar.o0;
        }
    }

    public void b(int i) {
        f();
        T a2 = a(i);
        a(i, false);
        int a3 = a((e0<T>) a2, false);
        if (i != a3) {
            this.f.a(i, a3);
        }
    }

    private int a(T t, T[] tArr, int i, int i2) {
        while (i < i2) {
            if (this.f.b(tArr[i], t)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private void f() {
        if (this.f1651b != null) {
            throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
        }
    }

    private void a(T[] tArr, int i) {
        boolean z = !(this.f instanceof a);
        if (z) {
            a();
        }
        this.f1651b = this.f1650a;
        int i2 = 0;
        this.f1652c = 0;
        int i3 = this.h;
        this.f1653d = i3;
        this.f1650a = (T[]) ((Object[]) Array.newInstance((Class<?>) this.i, i3 + i + 10));
        this.e = 0;
        while (true) {
            if (this.f1652c >= this.f1653d && i2 >= i) {
                break;
            }
            int i4 = this.f1652c;
            int i5 = this.f1653d;
            if (i4 == i5) {
                int i6 = i - i2;
                System.arraycopy(tArr, i2, this.f1650a, this.e, i6);
                this.e += i6;
                this.h += i6;
                this.f.b(this.e - i6, i6);
                break;
            } else if (i2 == i) {
                int i7 = i5 - i4;
                System.arraycopy(this.f1651b, i4, this.f1650a, this.e, i7);
                this.e += i7;
                break;
            } else {
                T t = this.f1651b[i4];
                T t2 = tArr[i2];
                int compare = this.f.compare(t, t2);
                if (compare > 0) {
                    T[] tArr2 = this.f1650a;
                    int i8 = this.e;
                    this.e = i8 + 1;
                    tArr2[i8] = t2;
                    this.h++;
                    i2++;
                    this.f.b(this.e - 1, 1);
                } else if (compare != 0 || !this.f.b(t, t2)) {
                    T[] tArr3 = this.f1650a;
                    int i9 = this.e;
                    this.e = i9 + 1;
                    tArr3[i9] = t;
                    this.f1652c++;
                } else {
                    T[] tArr4 = this.f1650a;
                    int i10 = this.e;
                    this.e = i10 + 1;
                    tArr4[i10] = t2;
                    i2++;
                    this.f1652c++;
                    if (!this.f.a(t, t2)) {
                        b bVar = this.f;
                        bVar.a(this.e - 1, 1, bVar.c(t, t2));
                    }
                }
            }
        }
        this.f1651b = null;
        if (z) {
            c();
        }
    }

    public boolean c(T t) {
        f();
        return b((e0<T>) t, true);
    }

    public int b(T t) {
        if (this.f1651b == null) {
            return a(t, this.f1650a, 0, this.h, 4);
        }
        int a2 = a(t, this.f1650a, 0, this.e, 4);
        if (a2 != -1) {
            return a2;
        }
        int a3 = a(t, this.f1651b, this.f1652c, this.f1653d, 4);
        if (a3 != -1) {
            return (a3 - this.f1652c) + this.e;
        }
        return -1;
    }

    public T c(int i) {
        f();
        T a2 = a(i);
        a(i, true);
        return a2;
    }

    private void b(int i, T t) {
        int i2 = this.h;
        if (i <= i2) {
            T[] tArr = this.f1650a;
            if (i2 == tArr.length) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.i, tArr.length + 10));
                System.arraycopy(this.f1650a, 0, tArr2, 0, i);
                tArr2[i] = t;
                System.arraycopy(this.f1650a, i, tArr2, i + 1, this.h - i);
                this.f1650a = tArr2;
            } else {
                System.arraycopy(tArr, i, tArr, i + 1, i2 - i);
                this.f1650a[i] = t;
            }
            this.h++;
            return;
        }
        throw new IndexOutOfBoundsException("cannot add item to " + i + " because size is " + this.h);
    }

    public void b() {
        f();
        int i = this.h;
        if (i != 0) {
            Arrays.fill(this.f1650a, 0, i, (Object) null);
            this.h = 0;
            this.f.c(0, i);
        }
    }

    private void e() {
        this.h--;
        this.f1652c++;
        this.f.c(this.e, 1);
    }

    public void a() {
        f();
        b bVar = this.f;
        if (!(bVar instanceof a)) {
            if (this.g == null) {
                this.g = new a(bVar);
            }
            this.f = this.g;
        }
    }

    private int a(T t, boolean z) {
        int a2 = a(t, this.f1650a, 0, this.h, 1);
        if (a2 == -1) {
            a2 = 0;
        } else if (a2 < this.h) {
            T t2 = this.f1650a[a2];
            if (this.f.b(t2, t)) {
                if (this.f.a(t2, t)) {
                    this.f1650a[a2] = t;
                    return a2;
                }
                this.f1650a[a2] = t;
                b bVar = this.f;
                bVar.a(a2, 1, bVar.c(t2, t));
                return a2;
            }
        }
        b(a2, (int) t);
        if (z) {
            this.f.b(a2, 1);
        }
        return a2;
    }

    private void a(int i, boolean z) {
        T[] tArr = this.f1650a;
        System.arraycopy(tArr, i + 1, tArr, i, (this.h - i) - 1);
        this.h--;
        this.f1650a[this.h] = null;
        if (z) {
            this.f.c(i, 1);
        }
    }

    public void a(int i, T t) {
        f();
        T a2 = a(i);
        boolean z = a2 == t || !this.f.a(a2, t);
        if (a2 == t || this.f.compare(a2, t) != 0) {
            if (z) {
                b bVar = this.f;
                bVar.a(i, 1, bVar.c(a2, t));
            }
            a(i, false);
            int a3 = a((e0<T>) t, false);
            if (i != a3) {
                this.f.a(i, a3);
                return;
            }
            return;
        }
        this.f1650a[i] = t;
        if (z) {
            b bVar2 = this.f;
            bVar2.a(i, 1, bVar2.c(a2, t));
        }
    }

    public T a(int i) throws IndexOutOfBoundsException {
        int i2;
        if (i >= this.h || i < 0) {
            throw new IndexOutOfBoundsException("Asked to get item at " + i + " but size is " + this.h);
        }
        T[] tArr = this.f1651b;
        if (tArr == null || i < (i2 = this.e)) {
            return this.f1650a[i];
        }
        return tArr[(i - i2) + this.f1652c];
    }

    private int a(T t, T[] tArr, int i, int i2, int i3) {
        while (i < i2) {
            int i4 = (i + i2) / 2;
            T t2 = tArr[i4];
            int compare = this.f.compare(t2, t);
            if (compare < 0) {
                i = i4 + 1;
            } else if (compare != 0) {
                i2 = i4;
            } else if (this.f.b(t2, t)) {
                return i4;
            } else {
                int a2 = a((e0<T>) t, i4, i, i2);
                return (i3 == 1 && a2 == -1) ? i4 : a2;
            }
        }
        if (i3 == 1) {
            return i;
        }
        return -1;
    }

    private int a(T t, int i, int i2, int i3) {
        T t2;
        for (int i4 = i - 1; i4 >= i2; i4--) {
            T t3 = this.f1650a[i4];
            if (this.f.compare(t3, t) != 0) {
                break;
            } else if (this.f.b(t3, t)) {
                return i4;
            }
        }
        do {
            i++;
            if (i >= i3) {
                return -1;
            }
            t2 = this.f1650a[i];
            if (this.f.compare(t2, t) != 0) {
                return -1;
            }
        } while (!this.f.b(t2, t));
        return i;
    }
}
