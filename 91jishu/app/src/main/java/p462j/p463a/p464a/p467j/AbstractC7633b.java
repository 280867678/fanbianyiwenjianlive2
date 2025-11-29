package p462j.p463a.p464a.p467j;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p462j.p463a.p464a.AbstractC7615a;
import p462j.p463a.p464a.p467j.AbstractC7632a;

/* renamed from: j.a.a.j.b */
/* loaded from: classes2.dex */
abstract class AbstractC7633b<T, Q extends AbstractC7632a<T>> {

    /* renamed from: a */
    final String f30382a;

    /* renamed from: b */
    final AbstractC7615a<T, ?> f30383b;

    /* renamed from: c */
    final String[] f30384c;

    /* renamed from: d */
    final Map<Long, WeakReference<Q>> f30385d = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC7633b(AbstractC7615a<T, ?> abstractC7615a, String str, String[] strArr) {
        this.f30383b = abstractC7615a;
        this.f30382a = str;
        this.f30384c = strArr;
    }

    /* renamed from: a */
    protected abstract Q mo397a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Q m405b() {
        Q q;
        long id = Thread.currentThread().getId();
        synchronized (this.f30385d) {
            WeakReference<Q> weakReference = this.f30385d.get(Long.valueOf(id));
            q = weakReference != null ? weakReference.get() : null;
            if (q == null) {
                m404c();
                q = mo397a();
                this.f30385d.put(Long.valueOf(id), new WeakReference<>(q));
            } else {
                String[] strArr = this.f30384c;
                System.arraycopy(strArr, 0, q.f30380d, 0, strArr.length);
            }
        }
        return q;
    }

    /* renamed from: c */
    void m404c() {
        synchronized (this.f30385d) {
            Iterator<Map.Entry<Long, WeakReference<Q>>> it = this.f30385d.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
    }
}
