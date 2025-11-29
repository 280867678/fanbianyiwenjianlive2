package p465j.p466a.p467a.p470j;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p465j.p466a.p467a.AbstractC7588a;
import p465j.p466a.p467a.p470j.AbstractC7605a;

/* renamed from: j.a.a.j.b */
/* loaded from: classes2.dex */
abstract class AbstractC7606b<T, Q extends AbstractC7605a<T>> {

    /* renamed from: a */
    final String f27533a;

    /* renamed from: b */
    final AbstractC7588a<T, ?> f27534b;

    /* renamed from: c */
    final String[] f27535c;

    /* renamed from: d */
    final Map<Long, WeakReference<Q>> f27536d = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC7606b(AbstractC7588a<T, ?> abstractC7588a, String str, String[] strArr) {
        this.f27534b = abstractC7588a;
        this.f27533a = str;
        this.f27535c = strArr;
    }

    /* renamed from: a */
    protected abstract Q mo26223a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Q mo26224b() {
        Q q;
        long id = Thread.currentThread().getId();
        synchronized (this.f27536d) {
            WeakReference<Q> weakReference = this.f27536d.get(Long.valueOf(id));
            q = weakReference != null ? weakReference.get() : null;
            if (q == null) {
                mo26225c();
                q = mo26223a();
                this.f27536d.put(Long.valueOf(id), new WeakReference<>(q));
            } else {
                String[] strArr = this.f27535c;
                System.arraycopy(strArr, 0, q.f27531d, 0, strArr.length);
            }
        }
        return q;
    }

    /* renamed from: c */
    void mo26225c() {
        synchronized (this.f27536d) {
            Iterator<Map.Entry<Long, WeakReference<Q>>> it = this.f27536d.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
    }
}
