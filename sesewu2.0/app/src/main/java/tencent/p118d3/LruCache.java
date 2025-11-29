package tencent.p118d3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: tencent.d3.g */
/* loaded from: classes.dex */
public class LruCache<T, Y> {

    /* renamed from: a */
    public final Map<T, C1478a<Y>> f7203a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    public long f7204b;

    /* renamed from: c */
    public long f7205c;

    /* compiled from: LruCache.java */
    /* renamed from: tencent.d3.g$a */
    /* loaded from: classes.dex */
    public static final class C1478a<Y> {

        /* renamed from: a */
        public final Y f7206a;

        /* renamed from: b */
        public final int f7207b;

        public C1478a(Y y, int i) {
            this.f7206a = y;
            this.f7207b = i;
        }
    }

    public LruCache(long j) {
        this.f7204b = j;
    }

    /* renamed from: a */
    public synchronized Y m9261a(T t) {
        C1478a<Y> aVar;
        aVar = this.f7203a.get(t);
        return aVar != null ? aVar.f7206a : null;
    }

    /* renamed from: b */
    public int mo7252b(Y y) {
        return 1;
    }

    /* renamed from: c */
    public void mo6889c(T t, Y y) {
    }

    /* renamed from: d */
    public synchronized Y m9260d(T t, Y y) {
        int b = mo7252b(y);
        long j = b;
        Y y2 = null;
        if (j >= this.f7204b) {
            mo6889c(t, y);
            return null;
        }
        if (y != null) {
            this.f7205c += j;
        }
        C1478a<Y> put = this.f7203a.put(t, y == null ? null : new C1478a<>(y, b));
        if (put != null) {
            this.f7205c -= put.f7207b;
            if (!put.f7206a.equals(y)) {
                mo6889c(t, put.f7206a);
            }
        }
        m9259e(this.f7204b);
        if (put != null) {
            y2 = put.f7206a;
        }
        return y2;
    }

    /* renamed from: e */
    public synchronized void m9259e(long j) {
        while (this.f7205c > j) {
            Iterator<Map.Entry<T, C1478a<Y>>> it = this.f7203a.entrySet().iterator();
            Map.Entry<T, C1478a<Y>> next = it.next();
            C1478a<Y> value = next.getValue();
            this.f7205c -= value.f7207b;
            T key = next.getKey();
            it.remove();
            mo6889c(key, value.f7206a);
        }
    }
}
