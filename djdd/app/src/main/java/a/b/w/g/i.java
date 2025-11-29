package a.b.w.g;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* compiled from: TileList.java */
/* loaded from: classes.dex */
class i<T> {

    /* renamed from: a  reason: collision with root package name */
    final int f842a;

    /* renamed from: b  reason: collision with root package name */
    private final SparseArray<a<T>> f843b = new SparseArray<>(10);

    /* renamed from: c  reason: collision with root package name */
    a<T> f844c;

    /* compiled from: TileList.java */
    /* loaded from: classes.dex */
    public static class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final T[] f845a;

        /* renamed from: b  reason: collision with root package name */
        public int f846b;

        /* renamed from: c  reason: collision with root package name */
        public int f847c;

        /* renamed from: d  reason: collision with root package name */
        a<T> f848d;

        public a(Class<T> cls, int i2) {
            this.f845a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i2));
        }

        boolean a(int i2) {
            int i3 = this.f846b;
            return i3 <= i2 && i2 < i3 + this.f847c;
        }

        T b(int i2) {
            return this.f845a[i2 - this.f846b];
        }
    }

    public i(int i2) {
        this.f842a = i2;
    }

    public void a() {
        this.f843b.clear();
    }

    public T b(int i2) {
        a<T> aVar = this.f844c;
        if (aVar == null || !aVar.a(i2)) {
            int indexOfKey = this.f843b.indexOfKey(i2 - (i2 % this.f842a));
            if (indexOfKey < 0) {
                return null;
            }
            this.f844c = this.f843b.valueAt(indexOfKey);
        }
        return this.f844c.b(i2);
    }

    public a<T> c(int i2) {
        a<T> aVar = this.f843b.get(i2);
        if (this.f844c == aVar) {
            this.f844c = null;
        }
        this.f843b.delete(i2);
        return aVar;
    }

    public a<T> a(int i2) {
        return this.f843b.valueAt(i2);
    }

    public a<T> a(a<T> aVar) {
        int indexOfKey = this.f843b.indexOfKey(aVar.f846b);
        if (indexOfKey < 0) {
            this.f843b.put(aVar.f846b, aVar);
            return null;
        }
        a<T> valueAt = this.f843b.valueAt(indexOfKey);
        this.f843b.setValueAt(indexOfKey, aVar);
        if (this.f844c == valueAt) {
            this.f844c = aVar;
        }
        return valueAt;
    }

    public int b() {
        return this.f843b.size();
    }
}
