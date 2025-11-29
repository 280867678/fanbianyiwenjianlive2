package com.efs.sdk.base.core.util.p308a;

import com.efs.sdk.base.core.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.efs.sdk.base.core.util.a.e */
/* loaded from: classes.dex */
public class RunnableC4102e<T> implements Runnable {

    /* renamed from: a */
    private List<AbstractC4099b<T>> f15286a = new ArrayList(5);

    /* renamed from: b */
    private AbstractC4100c<T> f15287b;

    public RunnableC4102e(AbstractC4100c<T> abstractC4100c) {
        this.f15287b = abstractC4100c;
    }

    /* renamed from: a */
    public final T mo14516a() {
        T t = null;
        try {
            Iterator<AbstractC4099b<T>> it = this.f15286a.iterator();
            while (it.hasNext()) {
                it.next();
            }
            t = this.f15287b.mo14515a();
            for (AbstractC4099b<T> abstractC4099b : this.f15286a) {
                abstractC4099b.mo14410a(this.f15287b, t);
            }
            for (AbstractC4099b<T> abstractC4099b2 : this.f15286a) {
                abstractC4099b2.result(t);
            }
        } catch (Throwable th) {
            Log.m17874w("efs.util.concurrent", th);
            Iterator<AbstractC4099b<T>> it2 = this.f15286a.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
        return t;
    }

    /* renamed from: a */
    public final void mo14517a(List<AbstractC4099b<T>> list) {
        this.f15286a.addAll(list);
    }

    @Override // java.lang.Runnable
    public void run() {
        mo14516a();
    }
}
