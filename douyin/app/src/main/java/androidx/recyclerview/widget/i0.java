package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* compiled from: TileList.java */
/* loaded from: classes.dex */
class i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final int f1698a;

    /* renamed from: b  reason: collision with root package name */
    private final SparseArray<a<T>> f1699b = new SparseArray<>(10);

    /* renamed from: c  reason: collision with root package name */
    a<T> f1700c;

    /* compiled from: TileList.java */
    /* loaded from: classes.dex */
    public static class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final T[] f1701a;

        /* renamed from: b  reason: collision with root package name */
        public int f1702b;

        /* renamed from: c  reason: collision with root package name */
        public int f1703c;

        /* renamed from: d  reason: collision with root package name */
        a<T> f1704d;

        public a(Class<T> cls, int i) {
            this.f1701a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        }

        boolean a(int i) {
            int i2 = this.f1702b;
            return i2 <= i && i < i2 + this.f1703c;
        }

        T b(int i) {
            return this.f1701a[i - this.f1702b];
        }
    }

    public i0(int i) {
        this.f1698a = i;
    }

    public void a() {
        this.f1699b.clear();
    }

    public T b(int i) {
        a<T> aVar = this.f1700c;
        if (aVar == null || !aVar.a(i)) {
            int indexOfKey = this.f1699b.indexOfKey(i - (i % this.f1698a));
            if (indexOfKey < 0) {
                return null;
            }
            this.f1700c = this.f1699b.valueAt(indexOfKey);
        }
        return this.f1700c.b(i);
    }

    public a<T> c(int i) {
        a<T> aVar = this.f1699b.get(i);
        if (this.f1700c == aVar) {
            this.f1700c = null;
        }
        this.f1699b.delete(i);
        return aVar;
    }

    public a<T> a(int i) {
        return this.f1699b.valueAt(i);
    }

    public a<T> a(a<T> aVar) {
        int indexOfKey = this.f1699b.indexOfKey(aVar.f1702b);
        if (indexOfKey < 0) {
            this.f1699b.put(aVar.f1702b, aVar);
            return null;
        }
        a<T> valueAt = this.f1699b.valueAt(indexOfKey);
        this.f1699b.setValueAt(indexOfKey, aVar);
        if (this.f1700c == valueAt) {
            this.f1700c = aVar;
        }
        return valueAt;
    }

    public int b() {
        return this.f1699b.size();
    }
}
