package io1.reactivex.p484b0.p485a;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.b0.a.b */
/* loaded from: classes2.dex */
public final class ListCompositeDisposable implements Disposable, DisposableContainer {

    /* renamed from: b */
    public List<Disposable> f20524b;

    /* renamed from: c */
    public volatile boolean f20525c;

    @Override // p481f.p482a.p484b0.p485a.DisposableContainer
    /* renamed from: a */
    public boolean mo447a(Disposable bVar) {
        if (!mo445c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // p481f.p482a.p484b0.p485a.DisposableContainer
    /* renamed from: b */
    public boolean mo446b(Disposable bVar) {
        ObjectHelper.m694a(bVar, "d is null");
        if (!this.f20525c) {
            synchronized (this) {
                if (!this.f20525c) {
                    List list = this.f20524b;
                    if (list == null) {
                        list = new LinkedList();
                        this.f20524b = list;
                    }
                    list.add(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // p481f.p482a.p484b0.p485a.DisposableContainer
    /* renamed from: c */
    public boolean mo445c(Disposable bVar) {
        ObjectHelper.m694a(bVar, "Disposable item is null");
        if (this.f20525c) {
            return false;
        }
        synchronized (this) {
            if (this.f20525c) {
                return false;
            }
            List<Disposable> list = this.f20524b;
            if (list != null && list.remove(bVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        if (!this.f20525c) {
            synchronized (this) {
                if (!this.f20525c) {
                    this.f20525c = true;
                    List<Disposable> list = this.f20524b;
                    this.f20524b = null;
                    m714a(list);
                }
            }
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return this.f20525c;
    }

    /* renamed from: a */
    public void m714a(List<Disposable> list) {
        if (list != null) {
            ArrayList arrayList = null;
            for (Disposable bVar : list) {
                try {
                    bVar.dispose();
                } catch (Throwable th) {
                    Exceptions.m440b(th);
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
                throw ExceptionHelper.m102b((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }
}
