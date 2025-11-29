package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* renamed from: androidx.recyclerview.widget.ai */
/* loaded from: classes.dex */
class TileList<T> {

    /* renamed from: a */
    final int f7671a;

    /* renamed from: b */
    C0983a<T> f7672b;

    /* renamed from: c */
    private final SparseArray<C0983a<T>> f7673c = new SparseArray<>(10);

    public TileList(int i) {
        this.f7671a = i;
    }

    /* renamed from: a */
    public T m36377a(int i) {
        C0983a<T> aVar = this.f7672b;
        if (aVar == null || !aVar.m36372a(i)) {
            int indexOfKey = this.f7673c.indexOfKey(i - (i % this.f7671a));
            if (indexOfKey < 0) {
                return null;
            }
            this.f7672b = this.f7673c.valueAt(indexOfKey);
        }
        return this.f7672b.m36371b(i);
    }

    /* renamed from: a */
    public int m36378a() {
        return this.f7673c.size();
    }

    /* renamed from: b */
    public void m36375b() {
        this.f7673c.clear();
    }

    /* renamed from: b */
    public C0983a<T> m36374b(int i) {
        return this.f7673c.valueAt(i);
    }

    /* renamed from: a */
    public C0983a<T> m36376a(C0983a<T> aVar) {
        int indexOfKey = this.f7673c.indexOfKey(aVar.f7675b);
        if (indexOfKey < 0) {
            this.f7673c.put(aVar.f7675b, aVar);
            return null;
        }
        C0983a<T> valueAt = this.f7673c.valueAt(indexOfKey);
        this.f7673c.setValueAt(indexOfKey, aVar);
        if (this.f7672b == valueAt) {
            this.f7672b = aVar;
        }
        return valueAt;
    }

    /* renamed from: c */
    public C0983a<T> m36373c(int i) {
        C0983a<T> aVar = this.f7673c.get(i);
        if (this.f7672b == aVar) {
            this.f7672b = null;
        }
        this.f7673c.delete(i);
        return aVar;
    }

    /* compiled from: TileList.java */
    /* renamed from: androidx.recyclerview.widget.ai$a */
    /* loaded from: classes.dex */
    public static class C0983a<T> {

        /* renamed from: a */
        public final T[] f7674a;

        /* renamed from: b */
        public int f7675b;

        /* renamed from: c */
        public int f7676c;

        /* renamed from: d */
        C0983a<T> f7677d;

        public C0983a(Class<T> cls, int i) {
            this.f7674a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        }

        /* renamed from: a */
        boolean m36372a(int i) {
            int i2 = this.f7675b;
            return i2 <= i && i < i2 + this.f7676c;
        }

        /* renamed from: b */
        T m36371b(int i) {
            return this.f7674a[i - this.f7675b];
        }
    }
}
