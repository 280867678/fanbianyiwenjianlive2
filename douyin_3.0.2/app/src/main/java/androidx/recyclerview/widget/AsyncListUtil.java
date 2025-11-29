package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;

/* renamed from: androidx.recyclerview.widget.e */
/* loaded from: classes.dex */
public class AsyncListUtil<T> {

    /* renamed from: a */
    static final String f6443a = "AsyncListUtil";

    /* renamed from: b */
    static final boolean f6444b = false;

    /* renamed from: c */
    final Class<T> f6445c;

    /* renamed from: d */
    final int f6446d;

    /* renamed from: e */
    final AbstractC0858a<T> f6447e;

    /* renamed from: f */
    final AbstractC0859b f6448f;

    /* renamed from: g */
    final TileList<T> f6449g;

    /* renamed from: h */
    final ThreadUtil.AbstractC0847b<T> f6450h;

    /* renamed from: i */
    final ThreadUtil.AbstractC0846a<T> f6451i;

    /* renamed from: m */
    boolean f6455m;

    /* renamed from: j */
    final int[] f6452j = new int[2];

    /* renamed from: k */
    final int[] f6453k = new int[2];

    /* renamed from: l */
    final int[] f6454l = new int[2];

    /* renamed from: r */
    private int f6460r = 0;

    /* renamed from: n */
    int f6456n = 0;

    /* renamed from: o */
    int f6457o = 0;

    /* renamed from: p */
    int f6458p = this.f6457o;

    /* renamed from: q */
    final SparseIntArray f6459q = new SparseIntArray();

    /* renamed from: s */
    private final ThreadUtil.AbstractC0847b<T> f6461s = new ThreadUtil.AbstractC0847b<T>() { // from class: androidx.recyclerview.widget.e.1
        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0847b
        /* renamed from: a */
        public void mo32011a(int i, int i2) {
            if (m32256a(i)) {
                AsyncListUtil eVar = AsyncListUtil.this;
                eVar.f6456n = i2;
                eVar.f6448f.m32243a();
                AsyncListUtil eVar2 = AsyncListUtil.this;
                eVar2.f6457o = eVar2.f6458p;
                m32257a();
                AsyncListUtil eVar3 = AsyncListUtil.this;
                eVar3.f6455m = false;
                eVar3.m32259d();
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0847b
        /* renamed from: a */
        public void mo32010a(int i, TileList.C0848a<T> aVar) {
            if (!m32256a(i)) {
                AsyncListUtil.this.f6451i.mo32003a(aVar);
                return;
            }
            TileList.C0848a<T> a = AsyncListUtil.this.f6449g.m32303a(aVar);
            if (a != null) {
                Log.e(AsyncListUtil.f6443a, "duplicate tile @" + a.f6402b);
                AsyncListUtil.this.f6451i.mo32003a(a);
            }
            int i2 = aVar.f6402b + aVar.f6403c;
            int i3 = 0;
            while (i3 < AsyncListUtil.this.f6459q.size()) {
                int keyAt = AsyncListUtil.this.f6459q.keyAt(i3);
                if (aVar.f6402b > keyAt || keyAt >= i2) {
                    i3++;
                } else {
                    AsyncListUtil.this.f6459q.removeAt(i3);
                    AsyncListUtil.this.f6448f.m32242a(keyAt);
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0847b
        /* renamed from: b */
        public void mo32008b(int i, int i2) {
            if (m32256a(i)) {
                TileList.C0848a<T> c = AsyncListUtil.this.f6449g.m32300c(i2);
                if (c == null) {
                    Log.e(AsyncListUtil.f6443a, "tile not found @" + i2);
                    return;
                }
                AsyncListUtil.this.f6451i.mo32003a(c);
            }
        }

        /* renamed from: a */
        private void m32257a() {
            for (int i = 0; i < AsyncListUtil.this.f6449g.m32305a(); i++) {
                AsyncListUtil.this.f6451i.mo32003a(AsyncListUtil.this.f6449g.m32301b(i));
            }
            AsyncListUtil.this.f6449g.m32302b();
        }

        /* renamed from: a */
        private boolean m32256a(int i) {
            return i == AsyncListUtil.this.f6458p;
        }
    };

    /* renamed from: t */
    private final ThreadUtil.AbstractC0846a<T> f6462t = new ThreadUtil.AbstractC0846a<T>() { // from class: androidx.recyclerview.widget.e.2

        /* renamed from: a */
        final SparseBooleanArray f6464a = new SparseBooleanArray();

        /* renamed from: c */
        private TileList.C0848a<T> f6466c;

        /* renamed from: d */
        private int f6467d;

        /* renamed from: e */
        private int f6468e;

        /* renamed from: f */
        private int f6469f;

        /* renamed from: g */
        private int f6470g;

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0846a
        /* renamed from: a */
        public void mo32006a(int i) {
            this.f6467d = i;
            this.f6464a.clear();
            this.f6468e = AsyncListUtil.this.f6447e.m32247a();
            AsyncListUtil.this.f6450h.mo32011a(this.f6467d, this.f6468e);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0846a
        /* renamed from: a */
        public void mo32004a(int i, int i2, int i3, int i4, int i5) {
            if (i <= i2) {
                int b = m32252b(i);
                int b2 = m32252b(i2);
                this.f6469f = m32252b(i3);
                this.f6470g = m32252b(i4);
                if (i5 == 1) {
                    m32254a(this.f6469f, b2, i5, true);
                    m32254a(b2 + AsyncListUtil.this.f6446d, this.f6470g, i5, false);
                    return;
                }
                m32254a(b, this.f6470g, i5, false);
                m32254a(this.f6469f, b - AsyncListUtil.this.f6446d, i5, true);
            }
        }

        /* renamed from: b */
        private int m32252b(int i) {
            return i - (i % AsyncListUtil.this.f6446d);
        }

        /* renamed from: a */
        private void m32254a(int i, int i2, int i3, boolean z) {
            int i4 = i;
            while (i4 <= i2) {
                AsyncListUtil.this.f6451i.mo32005a(z ? (i2 + i) - i4 : i4, i3);
                i4 += AsyncListUtil.this.f6446d;
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0846a
        /* renamed from: a */
        public void mo32005a(int i, int i2) {
            if (!m32250c(i)) {
                TileList.C0848a<T> a = m32255a();
                a.f6402b = i;
                a.f6403c = Math.min(AsyncListUtil.this.f6446d, this.f6468e - a.f6402b);
                AsyncListUtil.this.f6447e.m32245a(a.f6401a, a.f6402b, a.f6403c);
                m32248e(i2);
                m32251b(a);
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0846a
        /* renamed from: a */
        public void mo32003a(TileList.C0848a<T> aVar) {
            AsyncListUtil.this.f6447e.m32246a(aVar.f6401a, aVar.f6403c);
            aVar.f6404d = this.f6466c;
            this.f6466c = aVar;
        }

        /* renamed from: a */
        private TileList.C0848a<T> m32255a() {
            TileList.C0848a<T> aVar = this.f6466c;
            if (aVar == null) {
                return new TileList.C0848a<>(AsyncListUtil.this.f6445c, AsyncListUtil.this.f6446d);
            }
            this.f6466c = aVar.f6404d;
            return aVar;
        }

        /* renamed from: c */
        private boolean m32250c(int i) {
            return this.f6464a.get(i);
        }

        /* renamed from: b */
        private void m32251b(TileList.C0848a<T> aVar) {
            this.f6464a.put(aVar.f6402b, true);
            AsyncListUtil.this.f6450h.mo32010a(this.f6467d, aVar);
        }

        /* renamed from: d */
        private void m32249d(int i) {
            this.f6464a.delete(i);
            AsyncListUtil.this.f6450h.mo32008b(this.f6467d, i);
        }

        /* renamed from: e */
        private void m32248e(int i) {
            int b = AsyncListUtil.this.f6447e.m32244b();
            while (this.f6464a.size() >= b) {
                int keyAt = this.f6464a.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.f6464a;
                int keyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i2 = this.f6469f - keyAt;
                int i3 = keyAt2 - this.f6470g;
                if (i2 > 0 && (i2 >= i3 || i == 2)) {
                    m32249d(keyAt);
                } else if (i3 <= 0) {
                    return;
                } else {
                    if (i2 < i3 || i == 1) {
                        m32249d(keyAt2);
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: a */
        private void m32253a(String str, Object... objArr) {
            Log.d(AsyncListUtil.f6443a, "[BKGR] " + String.format(str, objArr));
        }
    };

    /* compiled from: AsyncListUtil.java */
    /* renamed from: androidx.recyclerview.widget.e$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0858a<T> {
        @WorkerThread
        /* renamed from: a */
        public abstract int m32247a();

        @WorkerThread
        /* renamed from: a */
        public void m32246a(@NonNull T[] tArr, int i) {
        }

        @WorkerThread
        /* renamed from: a */
        public abstract void m32245a(@NonNull T[] tArr, int i, int i2);

        @WorkerThread
        /* renamed from: b */
        public int m32244b() {
            return 10;
        }
    }

    /* renamed from: a */
    void m32262a(String str, Object... objArr) {
        Log.d(f6443a, "[MAIN] " + String.format(str, objArr));
    }

    public AsyncListUtil(@NonNull Class<T> cls, int i, @NonNull AbstractC0858a<T> aVar, @NonNull AbstractC0859b bVar) {
        this.f6445c = cls;
        this.f6446d = i;
        this.f6447e = aVar;
        this.f6448f = bVar;
        this.f6449g = new TileList<>(this.f6446d);
        MessageThreadUtil uVar = new MessageThreadUtil();
        this.f6450h = uVar.mo32012a(this.f6461s);
        this.f6451i = uVar.mo32013a(this.f6462t);
        m32261b();
    }

    /* renamed from: e */
    private boolean m32258e() {
        return this.f6458p != this.f6457o;
    }

    /* renamed from: a */
    public void m32264a() {
        if (!m32258e()) {
            m32259d();
            this.f6455m = true;
        }
    }

    /* renamed from: b */
    public void m32261b() {
        this.f6459q.clear();
        ThreadUtil.AbstractC0846a<T> aVar = this.f6451i;
        int i = this.f6458p + 1;
        this.f6458p = i;
        aVar.mo32006a(i);
    }

    @Nullable
    /* renamed from: a */
    public T m32263a(int i) {
        if (i < 0 || i >= this.f6456n) {
            throw new IndexOutOfBoundsException(i + " is not within 0 and " + this.f6456n);
        }
        T a = this.f6449g.m32304a(i);
        if (a == null && !m32258e()) {
            this.f6459q.put(i, 0);
        }
        return a;
    }

    /* renamed from: c */
    public int m32260c() {
        return this.f6456n;
    }

    /* renamed from: d */
    void m32259d() {
        this.f6448f.m32241a(this.f6452j);
        int[] iArr = this.f6452j;
        if (iArr[0] <= iArr[1] && iArr[0] >= 0 && iArr[1] < this.f6456n) {
            if (!this.f6455m) {
                this.f6460r = 0;
            } else {
                int i = iArr[0];
                int[] iArr2 = this.f6453k;
                if (i > iArr2[1] || iArr2[0] > iArr[1]) {
                    this.f6460r = 0;
                } else if (iArr[0] < iArr2[0]) {
                    this.f6460r = 1;
                } else if (iArr[0] > iArr2[0]) {
                    this.f6460r = 2;
                }
            }
            int[] iArr3 = this.f6453k;
            int[] iArr4 = this.f6452j;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
            this.f6448f.m32240a(iArr4, this.f6454l, this.f6460r);
            int[] iArr5 = this.f6454l;
            iArr5[0] = Math.min(this.f6452j[0], Math.max(iArr5[0], 0));
            int[] iArr6 = this.f6454l;
            iArr6[1] = Math.max(this.f6452j[1], Math.min(iArr6[1], this.f6456n - 1));
            ThreadUtil.AbstractC0846a<T> aVar = this.f6451i;
            int[] iArr7 = this.f6452j;
            int i2 = iArr7[0];
            int i3 = iArr7[1];
            int[] iArr8 = this.f6454l;
            aVar.mo32004a(i2, i3, iArr8[0], iArr8[1], this.f6460r);
        }
    }

    /* compiled from: AsyncListUtil.java */
    /* renamed from: androidx.recyclerview.widget.e$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0859b {

        /* renamed from: a */
        public static final int f6471a = 0;

        /* renamed from: b */
        public static final int f6472b = 1;

        /* renamed from: c */
        public static final int f6473c = 2;

        @UiThread
        /* renamed from: a */
        public abstract void m32243a();

        @UiThread
        /* renamed from: a */
        public abstract void m32242a(int i);

        @UiThread
        /* renamed from: a */
        public abstract void m32241a(@NonNull int[] iArr);

        @UiThread
        /* renamed from: a */
        public void m32240a(@NonNull int[] iArr, @NonNull int[] iArr2, int i) {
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
}
