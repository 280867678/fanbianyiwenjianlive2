package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* renamed from: androidx.recyclerview.widget.af */
/* loaded from: classes.dex */
class TileList<T> {

    /* renamed from: a */
    final int f6398a;

    /* renamed from: b */
    C0848a<T> f6399b;

    /* renamed from: c */
    private final SparseArray<C0848a<T>> f6400c = new SparseArray<>(10);

    public TileList(int i) {
        this.f6398a = i;
    }

    /* renamed from: a */
    public T m32304a(int i) {
        C0848a<T> aVar = this.f6399b;
        if (aVar == null || !aVar.m32299a(i)) {
            int indexOfKey = this.f6400c.indexOfKey(i - (i % this.f6398a));
            if (indexOfKey < 0) {
                return null;
            }
            this.f6399b = this.f6400c.valueAt(indexOfKey);
        }
        return this.f6399b.m32298b(i);
    }

    /* renamed from: a */
    public int m32305a() {
        return this.f6400c.size();
    }

    /* renamed from: b */
    public void m32302b() {
        this.f6400c.clear();
    }

    /* renamed from: b */
    public C0848a<T> m32301b(int i) {
        return this.f6400c.valueAt(i);
    }

    /* renamed from: a */
    public C0848a<T> m32303a(C0848a<T> aVar) {
        int indexOfKey = this.f6400c.indexOfKey(aVar.f6402b);
        if (indexOfKey < 0) {
            this.f6400c.put(aVar.f6402b, aVar);
            return null;
        }
        C0848a<T> valueAt = this.f6400c.valueAt(indexOfKey);
        this.f6400c.setValueAt(indexOfKey, aVar);
        if (this.f6399b == valueAt) {
            this.f6399b = aVar;
        }
        return valueAt;
    }

    /* renamed from: c */
    public C0848a<T> m32300c(int i) {
        C0848a<T> aVar = this.f6400c.get(i);
        if (this.f6399b == aVar) {
            this.f6399b = null;
        }
        this.f6400c.delete(i);
        return aVar;
    }

    /* compiled from: TileList.java */
    /* renamed from: androidx.recyclerview.widget.af$a */
    /* loaded from: classes.dex */
    public static class C0848a<T> {

        /* renamed from: a */
        public final T[] f6401a;

        /* renamed from: b */
        public int f6402b;

        /* renamed from: c */
        public int f6403c;

        /* renamed from: d */
        C0848a<T> f6404d;

        public C0848a(Class<T> cls, int i) {
            this.f6401a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        }

        /* renamed from: a */
        boolean m32299a(int i) {
            int i2 = this.f6402b;
            return i2 <= i && i < i2 + this.f6403c;
        }

        /* renamed from: b */
        T m32298b(int i) {
            return this.f6401a[i - this.f6402b];
        }
    }
}
