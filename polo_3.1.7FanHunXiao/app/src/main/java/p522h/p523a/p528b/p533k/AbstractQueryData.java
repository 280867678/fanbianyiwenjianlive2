package p522h.p523a.p528b.p533k;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p522h.p523a.p528b.AbstractDao;
import p522h.p523a.p528b.p533k.AbstractQuery;

/* renamed from: h.a.b.k.b */
/* loaded from: classes2.dex */
public abstract class AbstractQueryData<T, Q extends AbstractQuery<T>> {

    /* renamed from: a */
    public final String f21060a;

    /* renamed from: b */
    public final AbstractDao<T, ?> f21061b;

    /* renamed from: c */
    public final String[] f21062c;

    /* renamed from: d */
    public final Map<Long, WeakReference<Q>> f21063d = new HashMap();

    public AbstractQueryData(AbstractDao<T, ?> aVar, String str, String[] strArr) {
        this.f21061b = aVar;
        this.f21060a = str;
        this.f21062c = strArr;
    }

    /* renamed from: a */
    public abstract Q mo175a();

    /* renamed from: b */
    public Q m179b() {
        Q q;
        long id = Thread.currentThread().getId();
        synchronized (this.f21063d) {
            WeakReference<Q> weakReference = this.f21063d.get(Long.valueOf(id));
            q = weakReference != null ? weakReference.get() : null;
            if (q == null) {
                m178c();
                q = mo175a();
                this.f21063d.put(Long.valueOf(id), new WeakReference<>(q));
            } else {
                System.arraycopy(this.f21062c, 0, q.f21058d, 0, this.f21062c.length);
            }
        }
        return q;
    }

    /* renamed from: c */
    public void m178c() {
        synchronized (this.f21063d) {
            Iterator<Map.Entry<Long, WeakReference<Q>>> it = this.f21063d.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
    }
}
