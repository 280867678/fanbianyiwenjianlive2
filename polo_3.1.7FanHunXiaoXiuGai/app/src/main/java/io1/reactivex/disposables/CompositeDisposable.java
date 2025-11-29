package io1.reactivex.disposables;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import io1.reactivex.p484b0.p485a.DisposableContainer;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p497i.OpenHashSet;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.y.a */
/* loaded from: classes2.dex */
public final class CompositeDisposable implements Disposable, DisposableContainer {

    /* renamed from: b */
    public OpenHashSet<Disposable> f20861b;

    /* renamed from: c */
    public volatile boolean f20862c;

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
        ObjectHelper.m694a(bVar, "disposable is null");
        if (!this.f20862c) {
            synchronized (this) {
                if (!this.f20862c) {
                    OpenHashSet<Disposable> eVar = this.f20861b;
                    if (eVar == null) {
                        eVar = new OpenHashSet<>();
                        this.f20861b = eVar;
                    }
                    eVar.m612a((OpenHashSet<Disposable>) bVar);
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
        ObjectHelper.m694a(bVar, "disposables is null");
        if (this.f20862c) {
            return false;
        }
        synchronized (this) {
            if (this.f20862c) {
                return false;
            }
            OpenHashSet<Disposable> eVar = this.f20861b;
            if (eVar != null && eVar.m610b(bVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        if (!this.f20862c) {
            synchronized (this) {
                if (!this.f20862c) {
                    this.f20862c = true;
                    OpenHashSet<Disposable> eVar = this.f20861b;
                    this.f20861b = null;
                    m448a(eVar);
                }
            }
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return this.f20862c;
    }

    /* renamed from: a */
    public void m449a() {
        if (!this.f20862c) {
            synchronized (this) {
                if (!this.f20862c) {
                    OpenHashSet<Disposable> eVar = this.f20861b;
                    this.f20861b = null;
                    m448a(eVar);
                }
            }
        }
    }

    /* renamed from: a */
    public void m448a(OpenHashSet<Disposable> eVar) {
        Object[] a;
        if (eVar != null) {
            ArrayList arrayList = null;
            for (Object obj : eVar.m615a()) {
                if (obj instanceof Disposable) {
                    try {
                        ((Disposable) obj).dispose();
                    } catch (Throwable th) {
                        Exceptions.m440b(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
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
