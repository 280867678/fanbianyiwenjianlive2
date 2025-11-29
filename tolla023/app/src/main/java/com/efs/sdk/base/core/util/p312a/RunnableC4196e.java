package com.efs.sdk.base.core.util.p312a;

import com.efs.sdk.base.core.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.efs.sdk.base.core.util.a.e */
/* loaded from: classes.dex */
public class RunnableC4196e<T> implements Runnable {

    /* renamed from: a */
    private List<AbstractC4193b<T>> f15470a = new ArrayList(5);

    /* renamed from: b */
    private AbstractC4194c<T> f15471b;

    public RunnableC4196e(AbstractC4194c<T> abstractC4194c) {
        this.f15471b = abstractC4194c;
    }

    /* renamed from: a */
    public final T m13460a() {
        T t = null;
        try {
            Iterator<AbstractC4193b<T>> it = this.f15470a.iterator();
            while (it.hasNext()) {
                it.next();
            }
            t = this.f15471b.mo13440a();
            for (AbstractC4193b<T> abstractC4193b : this.f15470a) {
                abstractC4193b.mo13462a(this.f15471b, t);
            }
            for (AbstractC4193b<T> abstractC4193b2 : this.f15470a) {
                abstractC4193b2.result(t);
            }
        } catch (Throwable th) {
            Log.m13472w("efs.util.concurrent", th);
            Iterator<AbstractC4193b<T>> it2 = this.f15470a.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
        return t;
    }

    /* renamed from: a */
    public final void m13459a(List<AbstractC4193b<T>> list) {
        this.f15470a.addAll(list);
    }

    @Override // java.lang.Runnable
    public void run() {
        m13460a();
    }
}
