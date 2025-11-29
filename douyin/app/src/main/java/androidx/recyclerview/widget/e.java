package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.i0;

/* compiled from: AsyncListUtil.java */
/* loaded from: classes.dex */
public class e<T> {
    static final String s = "AsyncListUtil";
    static final boolean t = false;

    /* renamed from: a  reason: collision with root package name */
    final Class<T> f1638a;

    /* renamed from: b  reason: collision with root package name */
    final int f1639b;

    /* renamed from: c  reason: collision with root package name */
    final c<T> f1640c;

    /* renamed from: d  reason: collision with root package name */
    final d f1641d;
    final i0<T> e;
    final h0.b<T> f;
    final h0.a<T> g;
    boolean k;
    final int[] h = new int[2];
    final int[] i = new int[2];
    final int[] j = new int[2];
    private int l = 0;
    int m = 0;
    int n = 0;
    int o = this.n;
    final SparseIntArray p = new SparseIntArray();
    private final h0.b<T> q = new a();
    private final h0.a<T> r = new b();

    /* compiled from: AsyncListUtil.java */
    /* loaded from: classes.dex */
    public static abstract class c<T> {
        @WorkerThread
        public int a() {
            return 10;
        }

        @WorkerThread
        public void a(@NonNull T[] tArr, int i) {
        }

        @WorkerThread
        public abstract void a(@NonNull T[] tArr, int i, int i2);

        @WorkerThread
        public abstract int b();
    }

    /* compiled from: AsyncListUtil.java */
    /* loaded from: classes.dex */
    public static abstract class d {

        /* renamed from: a  reason: collision with root package name */
        public static final int f1647a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f1648b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f1649c = 2;

        @UiThread
        public abstract void a();

        @UiThread
        public abstract void a(int i);

        @UiThread
        public abstract void a(@NonNull int[] iArr);

        @UiThread
        public void a(@NonNull int[] iArr, @NonNull int[] iArr2, int i) {
            int i2 = (iArr[1] - iArr[0]) + 1;
            int i3 = i2 / 2;
            iArr2[0] = iArr[0] - (i == 1 ? i2 : i3);
            int i4 = iArr[1];
            if (i != 2) {
                i2 = i3;
            }
            iArr2[1] = i4 + i2;
        }
    }

    public e(@NonNull Class<T> cls, int i, @NonNull c<T> cVar, @NonNull d dVar) {
        this.f1638a = cls;
        this.f1639b = i;
        this.f1640c = cVar;
        this.f1641d = dVar;
        this.e = new i0<>(this.f1639b);
        v vVar = new v();
        this.f = vVar.a(this.q);
        this.g = vVar.a(this.r);
        c();
    }

    private boolean e() {
        return this.o != this.n;
    }

    void a(String str, Object... objArr) {
        Log.d(s, "[MAIN] " + String.format(str, objArr));
    }

    public void b() {
        if (!e()) {
            d();
            this.k = true;
        }
    }

    public void c() {
        this.p.clear();
        h0.a<T> aVar = this.g;
        int i = this.o + 1;
        this.o = i;
        aVar.a(i);
    }

    void d() {
        this.f1641d.a(this.h);
        int[] iArr = this.h;
        if (iArr[0] <= iArr[1] && iArr[0] >= 0 && iArr[1] < this.m) {
            if (!this.k) {
                this.l = 0;
            } else {
                int i = iArr[0];
                int[] iArr2 = this.i;
                if (i > iArr2[1] || iArr2[0] > iArr[1]) {
                    this.l = 0;
                } else if (iArr[0] < iArr2[0]) {
                    this.l = 1;
                } else if (iArr[0] > iArr2[0]) {
                    this.l = 2;
                }
            }
            int[] iArr3 = this.i;
            int[] iArr4 = this.h;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
            this.f1641d.a(iArr4, this.j, this.l);
            int[] iArr5 = this.j;
            iArr5[0] = Math.min(this.h[0], Math.max(iArr5[0], 0));
            int[] iArr6 = this.j;
            iArr6[1] = Math.max(this.h[1], Math.min(iArr6[1], this.m - 1));
            h0.a<T> aVar = this.g;
            int[] iArr7 = this.h;
            int i2 = iArr7[0];
            int i3 = iArr7[1];
            int[] iArr8 = this.j;
            aVar.a(i2, i3, iArr8[0], iArr8[1], this.l);
        }
    }

    /* compiled from: AsyncListUtil.java */
    /* loaded from: classes.dex */
    class b implements h0.a<T> {

        /* renamed from: a  reason: collision with root package name */
        private i0.a<T> f1643a;

        /* renamed from: b  reason: collision with root package name */
        final SparseBooleanArray f1644b = new SparseBooleanArray();

        /* renamed from: c  reason: collision with root package name */
        private int f1645c;

        /* renamed from: d  reason: collision with root package name */
        private int f1646d;
        private int e;
        private int f;

        b() {
        }

        private void b(i0.a<T> aVar) {
            this.f1644b.put(aVar.f1702b, true);
            e.this.f.a(this.f1645c, aVar);
        }

        private int c(int i) {
            return i - (i % e.this.f1639b);
        }

        private boolean d(int i) {
            return this.f1644b.get(i);
        }

        private void e(int i) {
            this.f1644b.delete(i);
            e.this.f.a(this.f1645c, i);
        }

        @Override // androidx.recyclerview.widget.h0.a
        public void a(int i) {
            this.f1645c = i;
            this.f1644b.clear();
            this.f1646d = e.this.f1640c.b();
            e.this.f.b(this.f1645c, this.f1646d);
        }

        private void b(int i) {
            int a2 = e.this.f1640c.a();
            while (this.f1644b.size() >= a2) {
                int keyAt = this.f1644b.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.f1644b;
                int keyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i2 = this.e - keyAt;
                int i3 = keyAt2 - this.f;
                if (i2 > 0 && (i2 >= i3 || i == 2)) {
                    e(keyAt);
                } else if (i3 <= 0) {
                    return;
                } else {
                    if (i2 < i3 || i == 1) {
                        e(keyAt2);
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.h0.a
        public void a(int i, int i2, int i3, int i4, int i5) {
            if (i <= i2) {
                int c2 = c(i);
                int c3 = c(i2);
                this.e = c(i3);
                this.f = c(i4);
                if (i5 == 1) {
                    a(this.e, c3, i5, true);
                    a(c3 + e.this.f1639b, this.f, i5, false);
                    return;
                }
                a(c2, this.f, i5, false);
                a(this.e, c2 - e.this.f1639b, i5, true);
            }
        }

        private void a(int i, int i2, int i3, boolean z) {
            int i4 = i;
            while (i4 <= i2) {
                e.this.g.a(z ? (i2 + i) - i4 : i4, i3);
                i4 += e.this.f1639b;
            }
        }

        @Override // androidx.recyclerview.widget.h0.a
        public void a(int i, int i2) {
            if (!d(i)) {
                i0.a<T> a2 = a();
                a2.f1702b = i;
                a2.f1703c = Math.min(e.this.f1639b, this.f1646d - a2.f1702b);
                e.this.f1640c.a(a2.f1701a, a2.f1702b, a2.f1703c);
                b(i2);
                b(a2);
            }
        }

        @Override // androidx.recyclerview.widget.h0.a
        public void a(i0.a<T> aVar) {
            e.this.f1640c.a(aVar.f1701a, aVar.f1703c);
            aVar.f1704d = this.f1643a;
            this.f1643a = aVar;
        }

        private i0.a<T> a() {
            i0.a<T> aVar = this.f1643a;
            if (aVar != null) {
                this.f1643a = aVar.f1704d;
                return aVar;
            }
            e eVar = e.this;
            return new i0.a<>(eVar.f1638a, eVar.f1639b);
        }

        private void a(String str, Object... objArr) {
            Log.d(e.s, "[BKGR] " + String.format(str, objArr));
        }
    }

    @Nullable
    public T a(int i) {
        if (i < 0 || i >= this.m) {
            throw new IndexOutOfBoundsException(i + " is not within 0 and " + this.m);
        }
        T b2 = this.e.b(i);
        if (b2 == null && !e()) {
            this.p.put(i, 0);
        }
        return b2;
    }

    public int a() {
        return this.m;
    }

    /* compiled from: AsyncListUtil.java */
    /* loaded from: classes.dex */
    class a implements h0.b<T> {
        a() {
        }

        @Override // androidx.recyclerview.widget.h0.b
        public void a(int i, i0.a<T> aVar) {
            if (!a(i)) {
                e.this.g.a(aVar);
                return;
            }
            i0.a<T> a2 = e.this.e.a(aVar);
            if (a2 != null) {
                Log.e(e.s, "duplicate tile @" + a2.f1702b);
                e.this.g.a(a2);
            }
            int i2 = aVar.f1702b + aVar.f1703c;
            int i3 = 0;
            while (i3 < e.this.p.size()) {
                int keyAt = e.this.p.keyAt(i3);
                if (aVar.f1702b > keyAt || keyAt >= i2) {
                    i3++;
                } else {
                    e.this.p.removeAt(i3);
                    e.this.f1641d.a(keyAt);
                }
            }
        }

        @Override // androidx.recyclerview.widget.h0.b
        public void b(int i, int i2) {
            if (a(i)) {
                e eVar = e.this;
                eVar.m = i2;
                eVar.f1641d.a();
                e eVar2 = e.this;
                eVar2.n = eVar2.o;
                a();
                e eVar3 = e.this;
                eVar3.k = false;
                eVar3.d();
            }
        }

        @Override // androidx.recyclerview.widget.h0.b
        public void a(int i, int i2) {
            if (a(i)) {
                i0.a<T> c2 = e.this.e.c(i2);
                if (c2 == null) {
                    Log.e(e.s, "tile not found @" + i2);
                    return;
                }
                e.this.g.a(c2);
            }
        }

        private void a() {
            for (int i = 0; i < e.this.e.b(); i++) {
                e eVar = e.this;
                eVar.g.a(eVar.e.a(i));
            }
            e.this.e.a();
        }

        private boolean a(int i) {
            return i == e.this.o;
        }
    }
}
