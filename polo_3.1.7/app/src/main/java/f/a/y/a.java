package f.a.y;

import f.a.b0.b.b;
import f.a.b0.i.e;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;

/* compiled from: CompositeDisposable.java */
/* loaded from: classes2.dex */
public final class a implements b, f.a.b0.a.a {

    /* renamed from: b  reason: collision with root package name */
    public e<b> f14581b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f14582c;

    @Override // f.a.b0.a.a
    public boolean a(b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // f.a.b0.a.a
    public boolean b(b bVar) {
        b.a(bVar, "disposable is null");
        if (!this.f14582c) {
            synchronized (this) {
                if (!this.f14582c) {
                    e<b> eVar = this.f14581b;
                    if (eVar == null) {
                        eVar = new e<>();
                        this.f14581b = eVar;
                    }
                    eVar.a((e<b>) bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // f.a.b0.a.a
    public boolean c(b bVar) {
        b.a(bVar, "disposables is null");
        if (this.f14582c) {
            return false;
        }
        synchronized (this) {
            if (this.f14582c) {
                return false;
            }
            e<b> eVar = this.f14581b;
            if (eVar != null && eVar.b(bVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // f.a.y.b
    public void dispose() {
        if (!this.f14582c) {
            synchronized (this) {
                if (!this.f14582c) {
                    this.f14582c = true;
                    e<b> eVar = this.f14581b;
                    this.f14581b = null;
                    a(eVar);
                }
            }
        }
    }

    @Override // f.a.y.b
    public boolean isDisposed() {
        return this.f14582c;
    }

    public void a() {
        if (!this.f14582c) {
            synchronized (this) {
                if (!this.f14582c) {
                    e<b> eVar = this.f14581b;
                    this.f14581b = null;
                    a(eVar);
                }
            }
        }
    }

    public void a(e<b> eVar) {
        Object[] a2;
        if (eVar != null) {
            ArrayList arrayList = null;
            for (Object obj : eVar.a()) {
                if (obj instanceof b) {
                    try {
                        ((b) obj).dispose();
                    } catch (Throwable th) {
                        f.a.z.a.b(th);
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
                throw ExceptionHelper.b((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }
}
