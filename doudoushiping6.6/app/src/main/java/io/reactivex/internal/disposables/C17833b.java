package io.reactivex.internal.disposables;

import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* renamed from: io.reactivex.internal.disposables.b */
/* loaded from: classes3.dex */
public final class C17833b implements AbstractC17789b, AbstractC17832a {

    /* renamed from: a */
    List<AbstractC17789b> f56462a;

    /* renamed from: b */
    volatile boolean f56463b;

    public C17833b() {
    }

    public C17833b(AbstractC17789b... bVarArr) {
        C17871a.m16931a(bVarArr, "resources is null");
        this.f56462a = new LinkedList();
        for (AbstractC17789b bVar : bVarArr) {
            C17871a.m16931a(bVar, "Disposable item is null");
            this.f56462a.add(bVar);
        }
    }

    public C17833b(Iterable<? extends AbstractC17789b> iterable) {
        C17871a.m16931a(iterable, "resources is null");
        this.f56462a = new LinkedList();
        for (AbstractC17789b bVar : iterable) {
            C17871a.m16931a(bVar, "Disposable item is null");
            this.f56462a.add(bVar);
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        if (!this.f56463b) {
            synchronized (this) {
                if (!this.f56463b) {
                    this.f56463b = true;
                    List<AbstractC17789b> list = this.f56462a;
                    this.f56462a = null;
                    m16996a(list);
                }
            }
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.f56463b;
    }

    @Override // io.reactivex.internal.disposables.AbstractC17832a
    /* renamed from: a */
    public boolean mo16997a(AbstractC17789b bVar) {
        C17871a.m16931a(bVar, "d is null");
        if (!this.f56463b) {
            synchronized (this) {
                if (!this.f56463b) {
                    List list = this.f56462a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f56462a = list;
                    }
                    list.add(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    /* renamed from: a */
    public boolean m16995a(AbstractC17789b... bVarArr) {
        C17871a.m16931a(bVarArr, "ds is null");
        if (!this.f56463b) {
            synchronized (this) {
                if (!this.f56463b) {
                    List list = this.f56462a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f56462a = list;
                    }
                    for (AbstractC17789b bVar : bVarArr) {
                        C17871a.m16931a(bVar, "d is null");
                        list.add(bVar);
                    }
                    return true;
                }
            }
        }
        for (AbstractC17789b bVar2 : bVarArr) {
            bVar2.dispose();
        }
        return false;
    }

    @Override // io.reactivex.internal.disposables.AbstractC17832a
    /* renamed from: b */
    public boolean mo16994b(AbstractC17789b bVar) {
        if (!mo16993c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // io.reactivex.internal.disposables.AbstractC17832a
    /* renamed from: c */
    public boolean mo16993c(AbstractC17789b bVar) {
        C17871a.m16931a(bVar, "Disposable item is null");
        if (this.f56463b) {
            return false;
        }
        synchronized (this) {
            if (this.f56463b) {
                return false;
            }
            List<AbstractC17789b> list = this.f56462a;
            if (list != null && list.remove(bVar)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: a */
    public void m16998a() {
        if (!this.f56463b) {
            synchronized (this) {
                if (!this.f56463b) {
                    List<AbstractC17789b> list = this.f56462a;
                    this.f56462a = null;
                    m16996a(list);
                }
            }
        }
    }

    /* renamed from: a */
    void m16996a(List<AbstractC17789b> list) {
        if (list != null) {
            ArrayList arrayList = null;
            for (AbstractC17789b bVar : list) {
                try {
                    bVar.dispose();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() == 1) {
                throw ExceptionHelper.m16589a((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }
}
