package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public class TileList<T> {

    /* renamed from: a */
    public final SparseArray<Tile<T>> f5499a;

    /* renamed from: b */
    public Tile<T> f5500b;

    /* loaded from: classes.dex */
    public static class Tile<T> {

        /* renamed from: a */
        public final T[] f5501a;

        /* renamed from: b */
        public int f5502b;

        /* renamed from: c */
        public int f5503c;

        /* renamed from: d */
        public Tile<T> f5504d;

        public Tile(Class<T> cls, int i) {
            this.f5501a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        }
    }

    /* renamed from: a */
    public void m36990a() {
        this.f5499a.clear();
    }

    /* renamed from: b */
    public int m36987b() {
        return this.f5499a.size();
    }

    /* renamed from: a */
    public Tile<T> m36989a(int i) {
        return this.f5499a.valueAt(i);
    }

    /* renamed from: b */
    public Tile<T> m36986b(int i) {
        Tile<T> tile = this.f5499a.get(i);
        if (this.f5500b == tile) {
            this.f5500b = null;
        }
        this.f5499a.delete(i);
        return tile;
    }

    /* renamed from: a */
    public Tile<T> m36988a(Tile<T> tile) {
        int indexOfKey = this.f5499a.indexOfKey(tile.f5502b);
        if (indexOfKey < 0) {
            this.f5499a.put(tile.f5502b, tile);
            return null;
        }
        Tile<T> valueAt = this.f5499a.valueAt(indexOfKey);
        this.f5499a.setValueAt(indexOfKey, tile);
        if (this.f5500b == valueAt) {
            this.f5500b = tile;
        }
        return valueAt;
    }
}
