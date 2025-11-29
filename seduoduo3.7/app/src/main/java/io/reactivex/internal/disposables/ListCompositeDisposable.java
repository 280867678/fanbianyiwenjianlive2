package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class ListCompositeDisposable implements Disposable, DisposableContainer {

    /* renamed from: a */
    public List<Disposable> f35570a;

    /* renamed from: b */
    public volatile boolean f35571b;

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        if (!this.f35571b) {
            synchronized (this) {
                if (!this.f35571b) {
                    this.f35571b = true;
                    List<Disposable> list = this.f35570a;
                    this.f35570a = null;
                    m5603a(list);
                }
            }
        }
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    /* renamed from: b */
    public boolean mo5602b(Disposable disposable) {
        ObjectHelper.m5573a(disposable, "d is null");
        if (!this.f35571b) {
            synchronized (this) {
                if (!this.f35571b) {
                    List list = this.f35570a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f35570a = list;
                    }
                    list.add(disposable);
                    return true;
                }
            }
        }
        disposable.mo124a();
        return false;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    /* renamed from: c */
    public boolean mo5601c(Disposable disposable) {
        ObjectHelper.m5573a(disposable, "Disposable item is null");
        if (this.f35571b) {
            return false;
        }
        synchronized (this) {
            if (this.f35571b) {
                return false;
            }
            List<Disposable> list = this.f35570a;
            if (list != null && list.remove(disposable)) {
                return true;
            }
            return false;
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f35571b;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    /* renamed from: a */
    public boolean mo5604a(Disposable disposable) {
        if (!mo5601c(disposable)) {
            return false;
        }
        disposable.mo124a();
        return true;
    }

    /* renamed from: a */
    public void m5603a(List<Disposable> list) {
        if (list != null) {
            ArrayList arrayList = null;
            for (Disposable disposable : list) {
                try {
                    disposable.mo124a();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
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
                throw ExceptionHelper.m4673b((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }
}
