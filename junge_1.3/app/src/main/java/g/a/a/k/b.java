package g.a.a.k;

import g.a.a.k.a;
import g.a.a.k.e;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class b<T, Q extends a<T>> {

    /* renamed from: a  reason: collision with root package name */
    public final String f3534a;

    /* renamed from: b  reason: collision with root package name */
    public final g.a.a.a<T, ?> f3535b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f3536c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<Long, WeakReference<Q>> f3537d = new HashMap();

    public b(g.a.a.a<T, ?> aVar, String str, String[] strArr) {
        this.f3535b = aVar;
        this.f3534a = str;
        this.f3536c = strArr;
    }

    public Q a() {
        Q q;
        long id = Thread.currentThread().getId();
        synchronized (this.f3537d) {
            WeakReference<Q> weakReference = this.f3537d.get(Long.valueOf(id));
            q = weakReference != null ? weakReference.get() : null;
            if (q == null) {
                b();
                e.b bVar = (e.b) this;
                q = new e(bVar, bVar.f3535b, bVar.f3534a, (String[]) bVar.f3536c.clone(), bVar.f3539e, bVar.f3540f, null);
                this.f3537d.put(Long.valueOf(id), new WeakReference<>(q));
            } else {
                String[] strArr = this.f3536c;
                System.arraycopy(strArr, 0, q.f3532d, 0, strArr.length);
            }
        }
        return q;
    }

    public void b() {
        synchronized (this.f3537d) {
            Iterator<Map.Entry<Long, WeakReference<Q>>> it = this.f3537d.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
    }
}
