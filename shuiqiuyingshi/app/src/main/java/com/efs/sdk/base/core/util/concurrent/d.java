package com.efs.sdk.base.core.util.concurrent;

import com.efs.sdk.base.core.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class d<T> implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private List<b<T>> f1246a = new ArrayList(5);

    /* renamed from: b  reason: collision with root package name */
    private c<T> f1247b;

    public d(c<T> cVar) {
        this.f1247b = cVar;
    }

    public final void a(List<b<T>> list) {
        this.f1246a.addAll(list);
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public final T a() {
        T t = null;
        try {
            Iterator<b<T>> it = this.f1246a.iterator();
            while (it.hasNext()) {
                it.next();
            }
            t = this.f1247b.a();
            for (b<T> bVar : this.f1246a) {
                bVar.a(this.f1247b, t);
            }
            for (b<T> bVar2 : this.f1246a) {
                bVar2.result(t);
            }
        } catch (Throwable th) {
            Log.w("efs.util.concurrent", th);
            Iterator<b<T>> it2 = this.f1246a.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
        return t;
    }
}
