package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.activity.b */
/* loaded from: classes.dex */
public abstract class AbstractC0046b {

    /* renamed from: a */
    private boolean f107a;

    /* renamed from: b */
    private CopyOnWriteArrayList<AbstractC0045a> f108b = new CopyOnWriteArrayList<>();

    public AbstractC0046b(boolean z) {
        this.f107a = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26484a(AbstractC0045a abstractC0045a) {
        this.f108b.add(abstractC0045a);
    }

    /* renamed from: b */
    public abstract void mo24127b();

    /* renamed from: c */
    public final boolean m26483c() {
        return this.f107a;
    }

    /* renamed from: d */
    public final void m26482d() {
        Iterator<AbstractC0045a> it = this.f108b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m26481e(AbstractC0045a abstractC0045a) {
        this.f108b.remove(abstractC0045a);
    }

    /* renamed from: f */
    public final void m26480f(boolean z) {
        this.f107a = z;
    }
}
