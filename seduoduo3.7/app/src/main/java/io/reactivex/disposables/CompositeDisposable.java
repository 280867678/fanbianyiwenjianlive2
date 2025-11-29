package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.OpenHashSet;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class CompositeDisposable implements Disposable, DisposableContainer {

    /* renamed from: a */
    public OpenHashSet<Disposable> f35555a;

    /* renamed from: b */
    public volatile boolean f35556b;

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        if (!this.f35556b) {
            synchronized (this) {
                if (!this.f35556b) {
                    this.f35556b = true;
                    OpenHashSet<Disposable> openHashSet = this.f35555a;
                    this.f35555a = null;
                    m5646a(openHashSet);
                }
            }
        }
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    /* renamed from: b */
    public boolean mo5602b(@NonNull Disposable disposable) {
        ObjectHelper.m5573a(disposable, "disposable is null");
        if (!this.f35556b) {
            synchronized (this) {
                if (!this.f35556b) {
                    OpenHashSet<Disposable> openHashSet = this.f35555a;
                    if (openHashSet == null) {
                        openHashSet = new OpenHashSet<>();
                        this.f35555a = openHashSet;
                    }
                    openHashSet.m4644a((OpenHashSet<Disposable>) disposable);
                    return true;
                }
            }
        }
        disposable.mo124a();
        return false;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    /* renamed from: c */
    public boolean mo5601c(@NonNull Disposable disposable) {
        ObjectHelper.m5573a(disposable, "disposables is null");
        if (this.f35556b) {
            return false;
        }
        synchronized (this) {
            if (this.f35556b) {
                return false;
            }
            OpenHashSet<Disposable> openHashSet = this.f35555a;
            if (openHashSet != null && openHashSet.m4642b(disposable)) {
                return true;
            }
            return false;
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f35556b;
    }

    /* renamed from: a */
    public boolean m5645a(@NonNull Disposable... disposableArr) {
        ObjectHelper.m5573a(disposableArr, "disposables is null");
        if (!this.f35556b) {
            synchronized (this) {
                if (!this.f35556b) {
                    OpenHashSet<Disposable> openHashSet = this.f35555a;
                    if (openHashSet == null) {
                        openHashSet = new OpenHashSet<>(disposableArr.length + 1);
                        this.f35555a = openHashSet;
                    }
                    for (Disposable disposable : disposableArr) {
                        ObjectHelper.m5573a(disposable, "A Disposable in the disposables array is null");
                        openHashSet.m4644a((OpenHashSet<Disposable>) disposable);
                    }
                    return true;
                }
            }
        }
        for (Disposable disposable2 : disposableArr) {
            disposable2.mo124a();
        }
        return false;
    }

    /* renamed from: c */
    public int m5643c() {
        int i = 0;
        if (this.f35556b) {
            return 0;
        }
        synchronized (this) {
            if (this.f35556b) {
                return 0;
            }
            OpenHashSet<Disposable> openHashSet = this.f35555a;
            if (openHashSet != null) {
                i = openHashSet.m4641c();
            }
            return i;
        }
    }

    /* renamed from: b */
    public void m5644b() {
        if (!this.f35556b) {
            synchronized (this) {
                if (!this.f35556b) {
                    OpenHashSet<Disposable> openHashSet = this.f35555a;
                    this.f35555a = null;
                    m5646a(openHashSet);
                }
            }
        }
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    /* renamed from: a */
    public boolean mo5604a(@NonNull Disposable disposable) {
        if (!mo5601c(disposable)) {
            return false;
        }
        disposable.mo124a();
        return true;
    }

    /* renamed from: a */
    public void m5646a(OpenHashSet<Disposable> openHashSet) {
        Object[] a;
        if (openHashSet != null) {
            ArrayList arrayList = null;
            for (Object obj : openHashSet.m4647a()) {
                if (obj instanceof Disposable) {
                    try {
                        ((Disposable) obj).mo124a();
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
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
                throw ExceptionHelper.m4673b((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }
}
