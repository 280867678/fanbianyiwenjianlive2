package io.reactivex.disposables;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.AbstractC17832a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.C18530k;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;

/* renamed from: io.reactivex.disposables.a */
/* loaded from: classes3.dex */
public final class C17788a implements AbstractC17789b, AbstractC17832a {

    /* renamed from: a */
    C18530k<AbstractC17789b> f56401a;

    /* renamed from: b */
    volatile boolean f56402b;

    public C17788a() {
    }

    public C17788a(@AbstractC17758e AbstractC17789b... bVarArr) {
        C17871a.m16931a(bVarArr, "resources is null");
        this.f56401a = new C18530k<>(bVarArr.length + 1);
        for (AbstractC17789b bVar : bVarArr) {
            C17871a.m16931a(bVar, "Disposable item is null");
            this.f56401a.m16543a((C18530k<AbstractC17789b>) bVar);
        }
    }

    public C17788a(@AbstractC17758e Iterable<? extends AbstractC17789b> iterable) {
        C17871a.m16931a(iterable, "resources is null");
        this.f56401a = new C18530k<>();
        for (AbstractC17789b bVar : iterable) {
            C17871a.m16931a(bVar, "Disposable item is null");
            this.f56401a.m16543a((C18530k<AbstractC17789b>) bVar);
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        if (!this.f56402b) {
            synchronized (this) {
                if (!this.f56402b) {
                    this.f56402b = true;
                    C18530k<AbstractC17789b> kVar = this.f56401a;
                    this.f56401a = null;
                    m17131a(kVar);
                }
            }
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.f56402b;
    }

    @Override // io.reactivex.internal.disposables.AbstractC17832a
    /* renamed from: a */
    public boolean mo16997a(@AbstractC17758e AbstractC17789b bVar) {
        C17871a.m16931a(bVar, "d is null");
        if (!this.f56402b) {
            synchronized (this) {
                if (!this.f56402b) {
                    C18530k<AbstractC17789b> kVar = this.f56401a;
                    if (kVar == null) {
                        kVar = new C18530k<>();
                        this.f56401a = kVar;
                    }
                    kVar.m16543a((C18530k<AbstractC17789b>) bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    /* renamed from: a */
    public boolean m17130a(@AbstractC17758e AbstractC17789b... bVarArr) {
        C17871a.m16931a(bVarArr, "ds is null");
        if (!this.f56402b) {
            synchronized (this) {
                if (!this.f56402b) {
                    C18530k<AbstractC17789b> kVar = this.f56401a;
                    if (kVar == null) {
                        kVar = new C18530k<>(bVarArr.length + 1);
                        this.f56401a = kVar;
                    }
                    for (AbstractC17789b bVar : bVarArr) {
                        C17871a.m16931a(bVar, "d is null");
                        kVar.m16543a((C18530k<AbstractC17789b>) bVar);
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
    public boolean mo16994b(@AbstractC17758e AbstractC17789b bVar) {
        if (!mo16993c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // io.reactivex.internal.disposables.AbstractC17832a
    /* renamed from: c */
    public boolean mo16993c(@AbstractC17758e AbstractC17789b bVar) {
        C17871a.m16931a(bVar, "Disposable item is null");
        if (this.f56402b) {
            return false;
        }
        synchronized (this) {
            if (this.f56402b) {
                return false;
            }
            C18530k<AbstractC17789b> kVar = this.f56401a;
            if (kVar != null && kVar.m16541b(bVar)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: a */
    public void m17132a() {
        if (!this.f56402b) {
            synchronized (this) {
                if (!this.f56402b) {
                    C18530k<AbstractC17789b> kVar = this.f56401a;
                    this.f56401a = null;
                    m17131a(kVar);
                }
            }
        }
    }

    /* renamed from: b */
    public int m17129b() {
        int i = 0;
        if (this.f56402b) {
            return 0;
        }
        synchronized (this) {
            if (this.f56402b) {
                return 0;
            }
            C18530k<AbstractC17789b> kVar = this.f56401a;
            if (kVar != null) {
                i = kVar.m16540c();
            }
            return i;
        }
    }

    /* renamed from: a */
    void m17131a(C18530k<AbstractC17789b> kVar) {
        Object[] b;
        if (kVar != null) {
            ArrayList arrayList = null;
            for (Object obj : kVar.m16542b()) {
                if (obj instanceof AbstractC17789b) {
                    try {
                        ((AbstractC17789b) obj).dispose();
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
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
                throw ExceptionHelper.m16589a((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }
}
