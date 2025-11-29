package a.b.w.g;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.v0;
import a.b.a.x0;
import a.b.w.g.h;
import a.b.w.g.i;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;

/* compiled from: AsyncListUtil.java */
/* loaded from: classes.dex */
public class b<T> {
    static final String s = "AsyncListUtil";
    static final boolean t = false;

    /* renamed from: a  reason: collision with root package name */
    final Class<T> f746a;

    /* renamed from: b  reason: collision with root package name */
    final int f747b;

    /* renamed from: c  reason: collision with root package name */
    final c<T> f748c;

    /* renamed from: d  reason: collision with root package name */
    final d f749d;

    /* renamed from: e  reason: collision with root package name */
    final i<T> f750e;

    /* renamed from: f  reason: collision with root package name */
    final h.b<T> f751f;

    /* renamed from: g  reason: collision with root package name */
    final h.a<T> f752g;

    /* renamed from: k  reason: collision with root package name */
    boolean f756k;

    /* renamed from: h  reason: collision with root package name */
    final int[] f753h = new int[2];

    /* renamed from: i  reason: collision with root package name */
    final int[] f754i = new int[2];

    /* renamed from: j  reason: collision with root package name */
    final int[] f755j = new int[2];
    private int l = 0;
    int m = 0;
    int n = 0;
    int o = this.n;
    final SparseIntArray p = new SparseIntArray();
    private final h.b<T> q = new a();
    private final h.a<T> r = new C0045b();

    /* compiled from: AsyncListUtil.java */
    /* loaded from: classes.dex */
    public static abstract class c<T> {
        @x0
        public int a() {
            return 10;
        }

        @x0
        public void a(@g0 T[] tArr, int i2) {
        }

        @x0
        public abstract void a(@g0 T[] tArr, int i2, int i3);

        @x0
        public abstract int b();
    }

    /* compiled from: AsyncListUtil.java */
    /* loaded from: classes.dex */
    public static abstract class d {
        public static final int HINT_SCROLL_ASC = 2;
        public static final int HINT_SCROLL_DESC = 1;
        public static final int HINT_SCROLL_NONE = 0;

        @v0
        public abstract void a();

        @v0
        public abstract void a(int i2);

        @v0
        public abstract void a(@g0 int[] iArr);

        @v0
        public void a(@g0 int[] iArr, @g0 int[] iArr2, int i2) {
            int i3 = (iArr[1] - iArr[0]) + 1;
            int i4 = i3 / 2;
            iArr2[0] = iArr[0] - (i2 == 1 ? i3 : i4);
            int i5 = iArr[1];
            if (i2 != 2) {
                i3 = i4;
            }
            iArr2[1] = i5 + i3;
        }
    }

    public b(@g0 Class<T> cls, int i2, @g0 c<T> cVar, @g0 d dVar) {
        this.f746a = cls;
        this.f747b = i2;
        this.f748c = cVar;
        this.f749d = dVar;
        this.f750e = new i<>(this.f747b);
        f fVar = new f();
        this.f751f = fVar.a(this.q);
        this.f752g = fVar.a(this.r);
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
            this.f756k = true;
        }
    }

    public void c() {
        this.p.clear();
        h.a<T> aVar = this.f752g;
        int i2 = this.o + 1;
        this.o = i2;
        aVar.a(i2);
    }

    void d() {
        this.f749d.a(this.f753h);
        int[] iArr = this.f753h;
        if (iArr[0] <= iArr[1] && iArr[0] >= 0 && iArr[1] < this.m) {
            if (!this.f756k) {
                this.l = 0;
            } else {
                int i2 = iArr[0];
                int[] iArr2 = this.f754i;
                if (i2 > iArr2[1] || iArr2[0] > iArr[1]) {
                    this.l = 0;
                } else if (iArr[0] < iArr2[0]) {
                    this.l = 1;
                } else if (iArr[0] > iArr2[0]) {
                    this.l = 2;
                }
            }
            int[] iArr3 = this.f754i;
            int[] iArr4 = this.f753h;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
            this.f749d.a(iArr4, this.f755j, this.l);
            int[] iArr5 = this.f755j;
            iArr5[0] = Math.min(this.f753h[0], Math.max(iArr5[0], 0));
            int[] iArr6 = this.f755j;
            iArr6[1] = Math.max(this.f753h[1], Math.min(iArr6[1], this.m - 1));
            h.a<T> aVar = this.f752g;
            int[] iArr7 = this.f753h;
            int i3 = iArr7[0];
            int i4 = iArr7[1];
            int[] iArr8 = this.f755j;
            aVar.a(i3, i4, iArr8[0], iArr8[1], this.l);
        }
    }

    /* compiled from: AsyncListUtil.java */
    /* renamed from: a.b.w.g.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0045b implements h.a<T> {

        /* renamed from: a  reason: collision with root package name */
        private i.a<T> f758a;

        /* renamed from: b  reason: collision with root package name */
        final SparseBooleanArray f759b = new SparseBooleanArray();

        /* renamed from: c  reason: collision with root package name */
        private int f760c;

        /* renamed from: d  reason: collision with root package name */
        private int f761d;

        /* renamed from: e  reason: collision with root package name */
        private int f762e;

        /* renamed from: f  reason: collision with root package name */
        private int f763f;

        C0045b() {
        }

        private void b(i.a<T> aVar) {
            this.f759b.put(aVar.f846b, true);
            b.this.f751f.a(this.f760c, aVar);
        }

        private int c(int i2) {
            return i2 - (i2 % b.this.f747b);
        }

        private boolean d(int i2) {
            return this.f759b.get(i2);
        }

        private void e(int i2) {
            this.f759b.delete(i2);
            b.this.f751f.a(this.f760c, i2);
        }

        @Override // a.b.w.g.h.a
        public void a(int i2) {
            this.f760c = i2;
            this.f759b.clear();
            this.f761d = b.this.f748c.b();
            b.this.f751f.b(this.f760c, this.f761d);
        }

        private void b(int i2) {
            int a2 = b.this.f748c.a();
            while (this.f759b.size() >= a2) {
                int keyAt = this.f759b.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.f759b;
                int keyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i3 = this.f762e - keyAt;
                int i4 = keyAt2 - this.f763f;
                if (i3 > 0 && (i3 >= i4 || i2 == 2)) {
                    e(keyAt);
                } else if (i4 <= 0) {
                    return;
                } else {
                    if (i3 < i4 || i2 == 1) {
                        e(keyAt2);
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // a.b.w.g.h.a
        public void a(int i2, int i3, int i4, int i5, int i6) {
            if (i2 <= i3) {
                int c2 = c(i2);
                int c3 = c(i3);
                this.f762e = c(i4);
                this.f763f = c(i5);
                if (i6 == 1) {
                    a(this.f762e, c3, i6, true);
                    a(c3 + b.this.f747b, this.f763f, i6, false);
                    return;
                }
                a(c2, this.f763f, i6, false);
                a(this.f762e, c2 - b.this.f747b, i6, true);
            }
        }

        private void a(int i2, int i3, int i4, boolean z) {
            int i5 = i2;
            while (i5 <= i3) {
                b.this.f752g.a(z ? (i3 + i2) - i5 : i5, i4);
                i5 += b.this.f747b;
            }
        }

        @Override // a.b.w.g.h.a
        public void a(int i2, int i3) {
            if (!d(i2)) {
                i.a<T> a2 = a();
                a2.f846b = i2;
                a2.f847c = Math.min(b.this.f747b, this.f761d - a2.f846b);
                b.this.f748c.a(a2.f845a, a2.f846b, a2.f847c);
                b(i3);
                b(a2);
            }
        }

        @Override // a.b.w.g.h.a
        public void a(i.a<T> aVar) {
            b.this.f748c.a(aVar.f845a, aVar.f847c);
            aVar.f848d = this.f758a;
            this.f758a = aVar;
        }

        private i.a<T> a() {
            i.a<T> aVar = this.f758a;
            if (aVar != null) {
                this.f758a = aVar.f848d;
                return aVar;
            }
            b bVar = b.this;
            return new i.a<>(bVar.f746a, bVar.f747b);
        }

        private void a(String str, Object... objArr) {
            Log.d(b.s, "[BKGR] " + String.format(str, objArr));
        }
    }

    @h0
    public T a(int i2) {
        if (i2 < 0 || i2 >= this.m) {
            throw new IndexOutOfBoundsException(i2 + " is not within 0 and " + this.m);
        }
        T b2 = this.f750e.b(i2);
        if (b2 == null && !e()) {
            this.p.put(i2, 0);
        }
        return b2;
    }

    public int a() {
        return this.m;
    }

    /* compiled from: AsyncListUtil.java */
    /* loaded from: classes.dex */
    class a implements h.b<T> {
        a() {
        }

        @Override // a.b.w.g.h.b
        public void a(int i2, i.a<T> aVar) {
            if (!a(i2)) {
                b.this.f752g.a(aVar);
                return;
            }
            i.a<T> a2 = b.this.f750e.a(aVar);
            if (a2 != null) {
                Log.e(b.s, "duplicate tile @" + a2.f846b);
                b.this.f752g.a(a2);
            }
            int i3 = aVar.f846b + aVar.f847c;
            int i4 = 0;
            while (i4 < b.this.p.size()) {
                int keyAt = b.this.p.keyAt(i4);
                if (aVar.f846b > keyAt || keyAt >= i3) {
                    i4++;
                } else {
                    b.this.p.removeAt(i4);
                    b.this.f749d.a(keyAt);
                }
            }
        }

        @Override // a.b.w.g.h.b
        public void b(int i2, int i3) {
            if (a(i2)) {
                b bVar = b.this;
                bVar.m = i3;
                bVar.f749d.a();
                b bVar2 = b.this;
                bVar2.n = bVar2.o;
                a();
                b bVar3 = b.this;
                bVar3.f756k = false;
                bVar3.d();
            }
        }

        @Override // a.b.w.g.h.b
        public void a(int i2, int i3) {
            if (a(i2)) {
                i.a<T> c2 = b.this.f750e.c(i3);
                if (c2 == null) {
                    Log.e(b.s, "tile not found @" + i3);
                    return;
                }
                b.this.f752g.a(c2);
            }
        }

        private void a() {
            for (int i2 = 0; i2 < b.this.f750e.b(); i2++) {
                b bVar = b.this;
                bVar.f752g.a(bVar.f750e.a(i2));
            }
            b.this.f750e.a();
        }

        private boolean a(int i2) {
            return i2 == b.this.o;
        }
    }
}
