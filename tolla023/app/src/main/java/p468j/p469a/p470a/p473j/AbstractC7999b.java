package p468j.p469a.p470a.p473j;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p468j.p469a.p470a.AbstractC7981a;
import p468j.p469a.p470a.p473j.AbstractC7998a;

/* renamed from: j.a.a.j.b */
/* loaded from: classes2.dex */
abstract class AbstractC7999b<T, Q extends AbstractC7998a<T>> {

    /* renamed from: a */
    final String f31254a;

    /* renamed from: b */
    final AbstractC7981a<T, ?> f31255b;

    /* renamed from: c */
    final String[] f31256c;

    /* renamed from: d */
    final Map<Long, WeakReference<Q>> f31257d = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC7999b(AbstractC7981a<T, ?> abstractC7981a, String str, String[] strArr) {
        this.f31255b = abstractC7981a;
        this.f31254a = str;
        this.f31256c = strArr;
    }

    /* renamed from: a */
    protected abstract Q mo429a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Q m437b() {
        Q q;
        long id = Thread.currentThread().getId();
        synchronized (this.f31257d) {
            WeakReference<Q> weakReference = this.f31257d.get(Long.valueOf(id));
            q = weakReference != null ? weakReference.get() : null;
            if (q == null) {
                m436c();
                q = mo429a();
                this.f31257d.put(Long.valueOf(id), new WeakReference<>(q));
            } else {
                String[] strArr = this.f31256c;
                System.arraycopy(strArr, 0, q.f31252d, 0, strArr.length);
            }
        }
        return q;
    }

    /* renamed from: c */
    void m436c() {
        synchronized (this.f31257d) {
            Iterator<Map.Entry<Long, WeakReference<Q>>> it = this.f31257d.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
    }
}
