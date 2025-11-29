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
    static final String f7727a = "AsyncListUtil";

    /* renamed from: b */
    static final boolean f7728b = false;

    /* renamed from: c */
    final Class<T> f7729c;

    /* renamed from: d */
    final int f7730d;

    /* renamed from: e */
    final AbstractC0999a<T> f7731e;

    /* renamed from: f */
    final AbstractC1000b f7732f;

    /* renamed from: g */
    final TileList<T> f7733g;

    /* renamed from: h */
    final ThreadUtil.AbstractC0982b<T> f7734h;

    /* renamed from: i */
    final ThreadUtil.AbstractC0981a<T> f7735i;

    /* renamed from: m */
    boolean f7739m;

    /* renamed from: j */
    final int[] f7736j = new int[2];

    /* renamed from: k */
    final int[] f7737k = new int[2];

    /* renamed from: l */
    final int[] f7738l = new int[2];

    /* renamed from: r */
    private int f7744r = 0;

    /* renamed from: n */
    int f7740n = 0;

    /* renamed from: o */
    int f7741o = 0;

    /* renamed from: p */
    int f7742p = this.f7741o;

    /* renamed from: q */
    final SparseIntArray f7743q = new SparseIntArray();

    /* renamed from: s */
    private final ThreadUtil.AbstractC0982b<T> f7745s = new ThreadUtil.AbstractC0982b<T>() { // from class: androidx.recyclerview.widget.e.1
        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0982b
        /* renamed from: a */
        public void mo36060a(int i, int i2) {
            if (m36317a(i)) {
                AsyncListUtil eVar = AsyncListUtil.this;
                eVar.f7740n = i2;
                eVar.f7732f.m36304a();
                AsyncListUtil eVar2 = AsyncListUtil.this;
                eVar2.f7741o = eVar2.f7742p;
                m36318a();
                AsyncListUtil eVar3 = AsyncListUtil.this;
                eVar3.f7739m = false;
                eVar3.m36320d();
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0982b
        /* renamed from: a */
        public void mo36059a(int i, TileList.C0983a<T> aVar) {
            if (!m36317a(i)) {
                AsyncListUtil.this.f7735i.mo36052a(aVar);
                return;
            }
            TileList.C0983a<T> a = AsyncListUtil.this.f7733g.m36376a(aVar);
            if (a != null) {
                Log.e(AsyncListUtil.f7727a, "duplicate tile @" + a.f7675b);
                AsyncListUtil.this.f7735i.mo36052a(a);
            }
            int i2 = aVar.f7675b + aVar.f7676c;
            int i3 = 0;
            while (i3 < AsyncListUtil.this.f7743q.size()) {
                int keyAt = AsyncListUtil.this.f7743q.keyAt(i3);
                if (aVar.f7675b > keyAt || keyAt >= i2) {
                    i3++;
                } else {
                    AsyncListUtil.this.f7743q.removeAt(i3);
                    AsyncListUtil.this.f7732f.m36303a(keyAt);
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0982b
        /* renamed from: b */
        public void mo36057b(int i, int i2) {
            if (m36317a(i)) {
                TileList.C0983a<T> c = AsyncListUtil.this.f7733g.m36373c(i2);
                if (c == null) {
                    Log.e(AsyncListUtil.f7727a, "tile not found @" + i2);
                    return;
                }
                AsyncListUtil.this.f7735i.mo36052a(c);
            }
        }

        /* renamed from: a */
        private void m36318a() {
            for (int i = 0; i < AsyncListUtil.this.f7733g.m36378a(); i++) {
                AsyncListUtil.this.f7735i.mo36052a(AsyncListUtil.this.f7733g.m36374b(i));
            }
            AsyncListUtil.this.f7733g.m36375b();
        }

        /* renamed from: a */
        private boolean m36317a(int i) {
            return i == AsyncListUtil.this.f7742p;
        }
    };

    /* renamed from: t */
    private final ThreadUtil.AbstractC0981a<T> f7746t = new ThreadUtil.AbstractC0981a<T>() { // from class: androidx.recyclerview.widget.e.2

        /* renamed from: a */
        final SparseBooleanArray f7748a = new SparseBooleanArray();

        /* renamed from: c */
        private TileList.C0983a<T> f7750c;

        /* renamed from: d */
        private int f7751d;

        /* renamed from: e */
        private int f7752e;

        /* renamed from: f */
        private int f7753f;

        /* renamed from: g */
        private int f7754g;

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0981a
        /* renamed from: a */
        public void mo36055a(int i) {
            this.f7751d = i;
            this.f7748a.clear();
            this.f7752e = AsyncListUtil.this.f7731e.m36308a();
            AsyncListUtil.this.f7734h.mo36060a(this.f7751d, this.f7752e);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0981a
        /* renamed from: a */
        public void mo36053a(int i, int i2, int i3, int i4, int i5) {
            if (i <= i2) {
                int b = m36313b(i);
                int b2 = m36313b(i2);
                this.f7753f = m36313b(i3);
                this.f7754g = m36313b(i4);
                if (i5 == 1) {
                    m36315a(this.f7753f, b2, i5, true);
                    m36315a(b2 + AsyncListUtil.this.f7730d, this.f7754g, i5, false);
                    return;
                }
                m36315a(b, this.f7754g, i5, false);
                m36315a(this.f7753f, b - AsyncListUtil.this.f7730d, i5, true);
            }
        }

        /* renamed from: b */
        private int m36313b(int i) {
            return i - (i % AsyncListUtil.this.f7730d);
        }

        /* renamed from: a */
        private void m36315a(int i, int i2, int i3, boolean z) {
            int i4 = i;
            while (i4 <= i2) {
                AsyncListUtil.this.f7735i.mo36054a(z ? (i2 + i) - i4 : i4, i3);
                i4 += AsyncListUtil.this.f7730d;
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0981a
        /* renamed from: a */
        public void mo36054a(int i, int i2) {
            if (!m36311c(i)) {
                TileList.C0983a<T> a = m36316a();
                a.f7675b = i;
                a.f7676c = Math.min(AsyncListUtil.this.f7730d, this.f7752e - a.f7675b);
                AsyncListUtil.this.f7731e.m36306a(a.f7674a, a.f7675b, a.f7676c);
                m36309e(i2);
                m36312b(a);
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0981a
        /* renamed from: a */
        public void mo36052a(TileList.C0983a<T> aVar) {
            AsyncListUtil.this.f7731e.m36307a(aVar.f7674a, aVar.f7676c);
            aVar.f7677d = this.f7750c;
            this.f7750c = aVar;
        }

        /* renamed from: a */
        private TileList.C0983a<T> m36316a() {
            TileList.C0983a<T> aVar = this.f7750c;
            if (aVar == null) {
                return new TileList.C0983a<>(AsyncListUtil.this.f7729c, AsyncListUtil.this.f7730d);
            }
            this.f7750c = aVar.f7677d;
            return aVar;
        }

        /* renamed from: c */
        private boolean m36311c(int i) {
            return this.f7748a.get(i);
        }

        /* renamed from: b */
        private void m36312b(TileList.C0983a<T> aVar) {
            this.f7748a.put(aVar.f7675b, true);
            AsyncListUtil.this.f7734h.mo36059a(this.f7751d, aVar);
        }

        /* renamed from: d */
        private void m36310d(int i) {
            this.f7748a.delete(i);
            AsyncListUtil.this.f7734h.mo36057b(this.f7751d, i);
        }

        /* renamed from: e */
        private void m36309e(int i) {
            int b = AsyncListUtil.this.f7731e.m36305b();
            while (this.f7748a.size() >= b) {
                int keyAt = this.f7748a.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.f7748a;
                int keyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i2 = this.f7753f - keyAt;
                int i3 = keyAt2 - this.f7754g;
                if (i2 > 0 && (i2 >= i3 || i == 2)) {
                    m36310d(keyAt);
                } else if (i3 <= 0) {
                    return;
                } else {
                    if (i2 < i3 || i == 1) {
                        m36310d(keyAt2);
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: a */
        private void m36314a(String str, Object... objArr) {
            Log.d(AsyncListUtil.f7727a, "[BKGR] " + String.format(str, objArr));
        }
    };

    /* compiled from: AsyncListUtil.java */
    /* renamed from: androidx.recyclerview.widget.e$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0999a<T> {
        @WorkerThread
        /* renamed from: a */
        public abstract int m36308a();

        @WorkerThread
        /* renamed from: a */
        public void m36307a(@NonNull T[] tArr, int i) {
        }

        @WorkerThread
        /* renamed from: a */
        public abstract void m36306a(@NonNull T[] tArr, int i, int i2);

        @WorkerThread
        /* renamed from: b */
        public int m36305b() {
            return 10;
        }
    }

    /* renamed from: a */
    void m36323a(String str, Object... objArr) {
        Log.d(f7727a, "[MAIN] " + String.format(str, objArr));
    }

    public AsyncListUtil(@NonNull Class<T> cls, int i, @NonNull AbstractC0999a<T> aVar, @NonNull AbstractC1000b bVar) {
        this.f7729c = cls;
        this.f7730d = i;
        this.f7731e = aVar;
        this.f7732f = bVar;
        this.f7733g = new TileList<>(this.f7730d);
        MessageThreadUtil vVar = new MessageThreadUtil();
        this.f7734h = vVar.mo36061a(this.f7745s);
        this.f7735i = vVar.mo36062a(this.f7746t);
        m36322b();
    }

    /* renamed from: e */
    private boolean m36319e() {
        return this.f7742p != this.f7741o;
    }

    /* renamed from: a */
    public void m36325a() {
        if (!m36319e()) {
            m36320d();
            this.f7739m = true;
        }
    }

    /* renamed from: b */
    public void m36322b() {
        this.f7743q.clear();
        ThreadUtil.AbstractC0981a<T> aVar = this.f7735i;
        int i = this.f7742p + 1;
        this.f7742p = i;
        aVar.mo36055a(i);
    }

    @Nullable
    /* renamed from: a */
    public T m36324a(int i) {
        if (i < 0 || i >= this.f7740n) {
            throw new IndexOutOfBoundsException(i + " is not within 0 and " + this.f7740n);
        }
        T a = this.f7733g.m36377a(i);
        if (a == null && !m36319e()) {
            this.f7743q.put(i, 0);
        }
        return a;
    }

    /* renamed from: c */
    public int m36321c() {
        return this.f7740n;
    }

    /* renamed from: d */
    void m36320d() {
        this.f7732f.m36302a(this.f7736j);
        int[] iArr = this.f7736j;
        if (iArr[0] <= iArr[1] && iArr[0] >= 0 && iArr[1] < this.f7740n) {
            if (!this.f7739m) {
                this.f7744r = 0;
            } else {
                int i = iArr[0];
                int[] iArr2 = this.f7737k;
                if (i > iArr2[1] || iArr2[0] > iArr[1]) {
                    this.f7744r = 0;
                } else if (iArr[0] < iArr2[0]) {
                    this.f7744r = 1;
                } else if (iArr[0] > iArr2[0]) {
                    this.f7744r = 2;
                }
            }
            int[] iArr3 = this.f7737k;
            int[] iArr4 = this.f7736j;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
            this.f7732f.m36301a(iArr4, this.f7738l, this.f7744r);
            int[] iArr5 = this.f7738l;
            iArr5[0] = Math.min(this.f7736j[0], Math.max(iArr5[0], 0));
            int[] iArr6 = this.f7738l;
            iArr6[1] = Math.max(this.f7736j[1], Math.min(iArr6[1], this.f7740n - 1));
            ThreadUtil.AbstractC0981a<T> aVar = this.f7735i;
            int[] iArr7 = this.f7736j;
            int i2 = iArr7[0];
            int i3 = iArr7[1];
            int[] iArr8 = this.f7738l;
            aVar.mo36053a(i2, i3, iArr8[0], iArr8[1], this.f7744r);
        }
    }

    /* compiled from: AsyncListUtil.java */
    /* renamed from: androidx.recyclerview.widget.e$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1000b {

        /* renamed from: a */
        public static final int f7755a = 0;

        /* renamed from: b */
        public static final int f7756b = 1;

        /* renamed from: c */
        public static final int f7757c = 2;

        @UiThread
        /* renamed from: a */
        public abstract void m36304a();

        @UiThread
        /* renamed from: a */
        public abstract void m36303a(int i);

        @UiThread
        /* renamed from: a */
        public abstract void m36302a(@NonNull int[] iArr);

        @UiThread
        /* renamed from: a */
        public void m36301a(@NonNull int[] iArr, @NonNull int[] iArr2, int i) {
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
