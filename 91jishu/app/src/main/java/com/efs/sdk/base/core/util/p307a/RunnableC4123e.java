package com.efs.sdk.base.core.util.p307a;

import com.efs.sdk.base.core.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.efs.sdk.base.core.util.a.e */
/* loaded from: classes.dex */
public class RunnableC4123e<T> implements Runnable {

    /* renamed from: a */
    private List<AbstractC4120b<T>> f15297a = new ArrayList(5);

    /* renamed from: b */
    private AbstractC4121c<T> f15298b;

    public RunnableC4123e(AbstractC4121c<T> abstractC4121c) {
        this.f15298b = abstractC4121c;
    }

    /* renamed from: a */
    public final T m12549a() {
        T t = null;
        try {
            Iterator<AbstractC4120b<T>> it = this.f15297a.iterator();
            while (it.hasNext()) {
                it.next();
            }
            t = this.f15298b.mo12529a();
            for (AbstractC4120b<T> abstractC4120b : this.f15297a) {
                abstractC4120b.mo12551a(this.f15298b, t);
            }
            for (AbstractC4120b<T> abstractC4120b2 : this.f15297a) {
                abstractC4120b2.result(t);
            }
        } catch (Throwable th) {
            Log.m12561w("efs.util.concurrent", th);
            Iterator<AbstractC4120b<T>> it2 = this.f15297a.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
        return t;
    }

    /* renamed from: a */
    public final void m12548a(List<AbstractC4120b<T>> list) {
        this.f15297a.addAll(list);
    }

    @Override // java.lang.Runnable
    public void run() {
        m12549a();
    }
}
