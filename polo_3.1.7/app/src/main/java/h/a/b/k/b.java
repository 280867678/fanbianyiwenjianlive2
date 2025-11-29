package h.a.b.k;

import h.a.b.k.a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: AbstractQueryData.java */
/* loaded from: classes2.dex */
public abstract class b<T, Q extends a<T>> {

    /* renamed from: a  reason: collision with root package name */
    public final String f14762a;

    /* renamed from: b  reason: collision with root package name */
    public final h.a.b.a<T, ?> f14763b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f14764c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<Long, WeakReference<Q>> f14765d = new HashMap();

    public b(h.a.b.a<T, ?> aVar, String str, String[] strArr) {
        this.f14763b = aVar;
        this.f14762a = str;
        this.f14764c = strArr;
    }

    public abstract Q a();

    public Q b() {
        Q q;
        long id = Thread.currentThread().getId();
        synchronized (this.f14765d) {
            WeakReference<Q> weakReference = this.f14765d.get(Long.valueOf(id));
            q = weakReference != null ? weakReference.get() : null;
            if (q == null) {
                c();
                q = a();
                this.f14765d.put(Long.valueOf(id), new WeakReference<>(q));
            } else {
                System.arraycopy(this.f14764c, 0, q.f14760d, 0, this.f14764c.length);
            }
        }
        return q;
    }

    public void c() {
        synchronized (this.f14765d) {
            Iterator<Map.Entry<Long, WeakReference<Q>>> it = this.f14765d.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
    }
}
